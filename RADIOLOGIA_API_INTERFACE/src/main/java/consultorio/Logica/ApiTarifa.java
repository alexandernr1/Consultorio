
package consultorio.Logica;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import consultorio.Datos.Dtarifas;
import consultorio.controladores.ConfiguradorApi;
import java.awt.HeadlessException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;


public class ApiTarifa {
      public String guardar(Dtarifas tarifas) {
        try {
            Gson gson = new Gson();
            String json = gson.toJson(tarifas);

            //URL url = new URL(API_URL);
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/tarifa");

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
                return "Error al guardar el estudio: " + responseCode;
            }

        } catch (IOException e) {
            return "Error de conexión o servidor: " + e.getMessage();
        }
    }

    public boolean actualizar(Dtarifas tarifas) {
        try {

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/tarifa/" + tarifas.getIdTarifa());

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            Gson gson = new Gson();
            String json = gson.toJson(tarifas);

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

    public boolean eliminar(Dtarifas tarifas) {
        try {

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/tarifa/" + tarifas.getIdTarifa());

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("DELETE");
            con.setRequestProperty("Accept", "application/json");

            int responseCode = con.getResponseCode();

            switch (responseCode) {
                case HttpURLConnection.HTTP_OK, HttpURLConnection.HTTP_NO_CONTENT -> {
                    return true;
                }
                case HttpURLConnection.HTTP_NOT_FOUND ->
                    JOptionPane.showMessageDialog(null, "Ingreso no encontrado con ID: " + tarifas.getIdTarifa());
                default ->
                    JOptionPane.showMessageDialog(null, "Error al eliminar estudio. Código: " + responseCode);
            }
        } catch (HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(null, "Error de conexión al eliminar estudio: " + e.getMessage());
        }

        return false;
    }

    public void llenarCboTarifas(JComboBox<String> combo) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        combo.setModel(model);

        model.addElement("SELECCIONAR");

        try {
            // URL de la API
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/tarifa");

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
                Type listType = new TypeToken<List<Dtarifas>>() {
                }.getType();
                List<Dtarifas> estudio = gson.fromJson(response.toString(), listType);

                // Llenar ComboBox
                for (Dtarifas emp : estudio) {
                    model.addElement(emp.getTipoTarifa()); // usa el campo "usuario"
                }

            } else {
                JOptionPane.showMessageDialog(null, "❌ Error al obtener El tipo de estudio: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(null, "❌ Error llenando combo: " + e.getMessage());
        }
    }
}
