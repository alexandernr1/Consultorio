package consultorio.Logica;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import consultorio.Datos.Destudios;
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
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

public class ApiEstudios {

   public String guardar(Destudios estudio) {
    try {
        Gson gson = new Gson();
        String json = gson.toJson(estudio);

        String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
        URL url = new URL(baseUrl + "/api/estudio");

        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json; utf-8");
        con.setRequestProperty("Accept", "application/json");
        con.setDoOutput(true);

        try (OutputStream os = con.getOutputStream()) {
            byte[] input = json.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        int responseCode = con.getResponseCode();
        InputStreamReader reader;

        // ✅ Seleccionamos el flujo correcto según el código HTTP
        if (responseCode == HttpURLConnection.HTTP_OK || responseCode == HttpURLConnection.HTTP_CREATED) {
            reader = new InputStreamReader(con.getInputStream(), StandardCharsets.UTF_8);
        } else {
            reader = new InputStreamReader(con.getErrorStream(), StandardCharsets.UTF_8);
        }

        try (BufferedReader br = new BufferedReader(reader)) {
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line.trim());
            }

            // ✅ Detectar error 409 y devolver mensaje claro
            if (responseCode == HttpURLConnection.HTTP_CONFLICT) {
                return "409|" + response.toString(); // Usamos un prefijo para identificar el error
            }

            // Otros errores
            if (responseCode != HttpURLConnection.HTTP_OK && responseCode != HttpURLConnection.HTTP_CREATED) {
                return "ERROR|" + responseCode + "|" + response.toString();
            }

            return response.toString(); // Éxito
        }

    } catch (IOException e) {
        return "EXCEPTION|" + e.getMessage();
    }
}


    public boolean actualizar(Destudios estudio) {
        try {

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/estudio/" + estudio.getIdEstudio());

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            Gson gson = new Gson();
            String json = gson.toJson(estudio);

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = json.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                return true;
            } else {
                System.err.println("Error al actualizar estudio. Código: " + responseCode);
                return false;
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al conectar con la API: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(Destudios estudio) {
        try {

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/estudio/" + estudio.getIdEstudio());

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("DELETE");
            con.setRequestProperty("Accept", "application/json");

            int responseCode = con.getResponseCode();

            switch (responseCode) {
                case HttpURLConnection.HTTP_OK, HttpURLConnection.HTTP_NO_CONTENT -> {
                    return true;
                }
                case HttpURLConnection.HTTP_NOT_FOUND ->
                    JOptionPane.showMessageDialog(null, "Ingreso no encontrado con ID: " + estudio.getIdEstudio());
                default ->
                    JOptionPane.showMessageDialog(null, "Error al eliminar estudio. Código: " + responseCode);
            }
        } catch (HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(null, "Error de conexión al eliminar estudio: " + e.getMessage());
        }

        return false;
    }

  public void llenarCboEstudios(JComboBox<String> combo) {
    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
    combo.setModel(model);

    model.addElement("SELECCIONE UN ESTUDIO");

    try {
        // URL de la API
        String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
        URL url = new URL(baseUrl + "/api/estudio");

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
            Type listType = new TypeToken<List<Destudios>>() {}.getType();
            List<Destudios> estudio = gson.fromJson(response.toString(), listType);

            // Usar un Set para evitar repetidos
            Set<String> tiposUnicos = new LinkedHashSet<>();
            for (Destudios emp : estudio) {
                tiposUnicos.add(emp.getTipoEstudio());
            }

            // Agregar al combo solo los distintos
            for (String tipo : tiposUnicos) {
                model.addElement(tipo);
            }

        } else {
            JOptionPane.showMessageDialog(null, "❌ Error al obtener El tipo de estudio: " + con.getResponseCode());
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "❌ Error llenando combo: " + e.getMessage());
    }
}


   public void llenarCboEstudiosDesc(JComboBox<String> combo) {
    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
    combo.setModel(model);

    // Añadir opción predeterminada
    model.addElement("SELECCIONE UN ESTUDIO");
    
    try {
        String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
        URL url = new URL(baseUrl + "/api/estudio");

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

            Gson gson = new Gson();
            Type listType = new TypeToken<List<Destudios>>(){}.getType();
            List<Destudios> estudios = gson.fromJson(response.toString(), listType);

            // Añadir todos los estudios
            for (Destudios emp : estudios) {
                if (emp.getDescripcion() != null && !emp.getDescripcion().trim().isEmpty()) {
                    model.addElement(emp.getDescripcion().trim());
                }
            }

            // ✅ SELECCIONAR EL PRIMER ELEMENTO ("SELECCIONE UN ESTUDIO")
            combo.setSelectedIndex(0);

            // ✅ FORZAR REFRESH DE LA INTERFAZ
            combo.repaint();
            combo.revalidate();

        } else {
            JOptionPane.showMessageDialog(null, "❌ Error al obtener los estudios: " + con.getResponseCode());
        }

    } catch (JsonSyntaxException | HeadlessException | IOException e) {
        JOptionPane.showMessageDialog(null, "❌ Error llenando combo: " + e.getMessage());
        // 👈 Útil para depurar
    }
}

    public Destudios buscar(Long id, String nombre) {
        try {
            if ((id == null || id <= 0) && (nombre == null || nombre.isBlank())) {
                return null;
            }

            // Construir la URL según el parámetro disponible
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            String endpoint;
            if (id != null && id > 0) {
                endpoint = "/api/estudio/buscar?id=" + id;
            } else {
                endpoint = "/api/estudio/buscar?nombre=" + URLEncoder.encode(nombre.trim(), StandardCharsets.UTF_8);
            }

            URL url = new URL(baseUrl + endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            conn.setConnectTimeout(ConfiguradorApi.getInstance().getConnectionTimeout());
            conn.setReadTimeout(ConfiguradorApi.getInstance().getReadTimeout());

            if (conn.getResponseCode() == HttpURLConnection.HTTP_NOT_FOUND) {
                return null;
            }

            if (conn.getResponseCode() != HttpURLConnection.HTTP_OK) {
                throw new RuntimeException("❌ Error HTTP: " + conn.getResponseCode());
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                Gson gson = new Gson();
                return gson.fromJson(reader, Destudios.class);
            }

        } catch (IOException | RuntimeException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar estudio: " + e.getMessage());
            return null;
        }
    }
    public String obtenerOCrear(Destudios estudio) {
    try {
        Gson gson = new Gson();
        String json = gson.toJson(estudio);

        String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
        URL url = new URL(baseUrl + "/api/estudio/obtener-crear");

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
                return response.toString(); // Devuelve JSON con id, descripcion, etc.
            }
        } else {
            return "Error al obtener/crear el estudio: " + responseCode;
        }

    } catch (IOException e) {
        return "Error de conexión o servidor: " + e.getMessage();
    }
}

}
