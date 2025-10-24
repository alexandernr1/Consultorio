package consultorio.Logica;

import com.google.gson.Gson;
import consultorio.Datos.Dpacientes;
import consultorio.controladores.ConfiguradorApi;
import java.awt.HeadlessException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import javax.swing.JOptionPane;

public class ApiPacientes {

    public String guardar(Dpacientes paciente) {
        try {
            Gson gson = new Gson();
            String json = gson.toJson(paciente);

            //URL url = new URL(API_URL);
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/paciente");

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json; utf-8");
            con.setRequestProperty("Accept", "application/json");
            con.setDoOutput(true);

            try (OutputStream os = con.getOutputStream()) {
                byte[] input = json.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = con.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK || responseCode == HttpURLConnection.HTTP_CREATED) {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"))) {
                    StringBuilder response = new StringBuilder();
                    String responseLine;
                    while ((responseLine = br.readLine()) != null) {
                        response.append(responseLine.trim());
                    }
                    return response.toString(); // Devuelve la respuesta del servidor
                }
            } else {
                return "Error al guardar el paciente: " + responseCode;
            }

        } catch (IOException e) {
            return "Error de conexión o servidor: " + e.getMessage();
        }
    }

    public boolean actualizar(Dpacientes paciente) {
        try {

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/paciente/" + paciente.getIdPaciente());

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            Gson gson = new Gson();
            String json = gson.toJson(paciente);

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = json.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                return true;
            } else {
                System.err.println("Error al actualizar paciente. Código: " + responseCode);
                return false;
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al conectar con la API: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(Dpacientes paciente) {
        try {

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/paciente/" + paciente.getIdPaciente());

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("DELETE");
            con.setRequestProperty("Accept", "application/json");

            int responseCode = con.getResponseCode();

            switch (responseCode) {
                case HttpURLConnection.HTTP_OK, HttpURLConnection.HTTP_NO_CONTENT -> {
                    return true;
                }
                case HttpURLConnection.HTTP_NOT_FOUND ->
                    JOptionPane.showMessageDialog(null, "Ingreso no encontrado con ID: " + paciente.getIdPaciente());
                default ->
                    JOptionPane.showMessageDialog(null, "Error al eliminar paciente. Código: " + responseCode);
            }
        } catch (HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(null, "Error de conexión al eliminar paciente: " + e.getMessage());
        }

        return false;
    }

    public Dpacientes buscarPacientePorNombreCompleto(String nombreCompleto) {
        try {
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            String urlStr = baseUrl + "/api/paciente/buscar?nombreCompleto=" + URLEncoder.encode(nombreCompleto, "UTF-8");

            @SuppressWarnings("deprecation")
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            int responseCode = conn.getResponseCode();

            switch (responseCode) {
                case HttpURLConnection.HTTP_OK -> {
                    StringBuilder response;
                    try (BufferedReader reader = new BufferedReader(
                            new InputStreamReader(conn.getInputStream(), "utf-8"))) {
                        response = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null) {
                            response.append(line);
                        }
                    }

                    Gson gson = new Gson();
                    return gson.fromJson(response.toString(), Dpacientes.class);
                }

                case HttpURLConnection.HTTP_NOT_FOUND -> {
                    return null; // No encontrado
                }
                default -> {
                    JOptionPane.showMessageDialog(null,
                            "Error al buscar paciente. Código: " + responseCode,
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return null;
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error de conexión al buscar paciente: " + e.getMessage(),
                    "Error de Red", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public Dpacientes buscarPorDocumento(String documento) {
        try {
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            String urlStr = baseUrl + "/api/paciente/documento/" + URLEncoder.encode(documento, "UTF-8");

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            int responseCode = conn.getResponseCode();

            switch (responseCode) {
                case HttpURLConnection.HTTP_OK -> {
                    StringBuilder response;
                    try (BufferedReader reader = new BufferedReader(
                            new InputStreamReader(conn.getInputStream(), "utf-8"))) {
                        response = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null) {
                            response.append(line);
                        }
                    }

                    Gson gson = new Gson();
                    return gson.fromJson(response.toString(), Dpacientes.class);
                }

                case HttpURLConnection.HTTP_NOT_FOUND -> {
                    return null; // No encontrado
                }
                default -> {
                    JOptionPane.showMessageDialog(null,
                            "Error al buscar paciente. Código: " + responseCode,
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return null;
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error de conexión al buscar paciente: " + e.getMessage(),
                    "Error de Red", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

}
