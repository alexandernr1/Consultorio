package consultorio.Logica;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import consultorio.Datos.Dempresas;
import consultorio.controladores.ConfiguradorApi;
import java.awt.HeadlessException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

public class ApiEmpresas {

    public String guardar(Dempresas empresa) {
        try {
            Gson gson = new Gson();
            String json = gson.toJson(empresa);

            //URL url = new URL(API_URL);
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empresa");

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
                return "Error al guardar empresa: " + responseCode;
            }

        } catch (IOException e) {
            return "Error de conexión o servidor: " + e.getMessage();
        }
    }

    public boolean actualizar(Dempresas empresa) {
        try {

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empresa/" + empresa.getIdEmpresa());

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            Gson gson = new Gson();
            String json = gson.toJson(empresa);

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = json.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                return true;
            } else {
                System.err.println("Error al actualizar empresa. Código: " + responseCode);
                return false;
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al conectar con la API: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(Dempresas empresa) {
        try {

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empresa/" + empresa.getIdEmpresa());

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("DELETE");
            con.setRequestProperty("Accept", "application/json");

            int responseCode = con.getResponseCode();

            switch (responseCode) {
                case HttpURLConnection.HTTP_OK, HttpURLConnection.HTTP_NO_CONTENT -> {
                    return true;
                }
                case HttpURLConnection.HTTP_NOT_FOUND ->
                    JOptionPane.showMessageDialog(null, "Ingreso no encontrado con ID: " + empresa.getIdEmpresa());
                default ->
                    JOptionPane.showMessageDialog(null, "Error al eliminar ingreso. Código: " + responseCode);
            }
        } catch (HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(null, "Error de conexión al eliminar empresa: " + e.getMessage());
        }

        return false;
    }

    public void llenarCboEmpresas(JComboBox<String> combo) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        combo.setModel(model);

        model.addElement("SELECCIONE UNA EMPRESA");

        try {
            // URL de la API
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empresa");

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setRequestProperty("Accept", "application/json");

            if (con.getResponseCode() == HttpURLConnection.HTTP_OK) {
                BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line.trim());
                }

                // Parsear JSON con Gson
                Gson gson = new Gson();
                Type listType = new TypeToken<List<Dempresas>>() {
                }.getType();
                List<Dempresas> empresa = gson.fromJson(response.toString(), listType);

                // Llenar ComboBox
                for (Dempresas emp : empresa) {
                    model.addElement(emp.getNombreEmpresa()); // usa el campo "usuario"
                }

            } else {
                JOptionPane.showMessageDialog(null, "❌ Error al obtener Empresa: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(null, "❌ Error llenando combo: " + e.getMessage());
        }
    }

    public void llenarCboIdEmpresas(JComboBox<String> combo) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        combo.setModel(model);

        model.addElement("0");

        try {
            // URL de la API
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empresa");

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setRequestProperty("Accept", "application/json");

            if (con.getResponseCode() == HttpURLConnection.HTTP_OK) {
                BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line.trim());
                }

                // Parsear JSON con Gson
                Gson gson = new Gson();
                Type listType = new TypeToken<List<Dempresas>>() {
                }.getType();
                List<Dempresas> empresa = gson.fromJson(response.toString(), listType);

                // Llenar ComboBox
                for (Dempresas emp : empresa) {
                    model.addElement(emp.getIdEmpresa().toString()); // usa el campo "usuario"
                }

            } else {
                JOptionPane.showMessageDialog(null, "❌ Error al obtener ID Empresa: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(null, "❌ Error llenando combo: " + e.getMessage());
        }
    }

    public Dempresas buscarPorId(Long id) {
        try {
            if (id == 0) {
                return null; // no consultamos nada
            }
            // 1. Traer configuración desde ConfiguradorApi
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            int connectTimeout = ConfiguradorApi.getInstance().getConnectionTimeout();
            int readTimeout = ConfiguradorApi.getInstance().getReadTimeout();

            // 2. Construir URL con el id
            URL url = new URL(baseUrl + "/api/empresa/id/" + id);

            // 3. Configurar conexión
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(connectTimeout);
            conn.setReadTimeout(readTimeout);
            conn.setRequestProperty("Accept", "application/json");

            // 4. Manejo de errores HTTP
            if (conn.getResponseCode() != HttpURLConnection.HTTP_OK) {
                throw new RuntimeException("❌ Error HTTP: " + conn.getResponseCode());
            }

            // 5. Parsear respuesta con Gson
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                Gson gson = new Gson();
                return gson.fromJson(reader, Dempresas.class);
            }

        } catch (IOException e) {
            throw new RuntimeException("❌ Error al buscar empresa por id: " + e.getMessage(), e);
        }
    }


    public Dempresas buscar(Long id, String nombre) {
        try {
            if ((id == null || id <= 0) && (nombre == null || nombre.isBlank())) {
                return null; // ningún parámetro válido
            }

            // Construir la URL según el parámetro disponible
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            String endpoint;
            if (id != null && id > 0) {
                endpoint = "/api/empresa/buscar?id=" + id;
            } else {
                endpoint = "/api/empresa/buscar?nombre=" + URLEncoder.encode(nombre.trim(), StandardCharsets.UTF_8);
            }

            URL url = new URL(baseUrl + endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(ConfiguradorApi.getInstance().getConnectionTimeout());
            conn.setReadTimeout(ConfiguradorApi.getInstance().getReadTimeout());
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() == HttpURLConnection.HTTP_NOT_FOUND) {
                return null; // no encontrado
            }

            if (conn.getResponseCode() != HttpURLConnection.HTTP_OK) {
                throw new RuntimeException("❌ Error HTTP: " + conn.getResponseCode());
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                Gson gson = new Gson();
                return gson.fromJson(reader, Dempresas.class);
            }

        } catch (IOException e) {
            throw new RuntimeException("❌ Error al buscar empresa: " + e.getMessage(), e);
        }
    }

}
