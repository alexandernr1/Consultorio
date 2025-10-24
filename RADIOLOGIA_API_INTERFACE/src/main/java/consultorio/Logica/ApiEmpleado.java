
package consultorio.Logica;

import consultorio.Datos.Dempleado;
import consultorio.controladores.ConfiguradorApi;
import java.awt.HeadlessException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;


public class ApiEmpleado {
    
     public String guardarEmpleado(Dempleado empleado) {
        try {
            Gson gson = new Gson();
            String json = gson.toJson(empleado);

            //URL url = new URL(API_URL);
            
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empleados");
            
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
                return "Error al guardar ingreso: " + responseCode;
            }

        } catch (IOException e) {
            return "Error de conexión o servidor: " + e.getMessage();
        }
    }
      public boolean actualizarEmpleado(Dempleado empleado) {
        try {
           
            
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empleados/"+ empleado.getIdEmpleado());
            
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            Gson gson = new Gson();
            String json = gson.toJson(empleado);

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = json.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                return true;
            } else {
                System.err.println("Error al actualizar ingreso. Código: " + responseCode);
                return false;
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al conectar con la API: " + e.getMessage());
            return false;
        }
    }
      
       public boolean eliminarEmpleado(Dempleado empleado) {
        try {
          
            
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empleados/"+ empleado.getIdEmpleado());
            
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("DELETE");
            con.setRequestProperty("Accept", "application/json");

            int responseCode = con.getResponseCode();

            switch (responseCode) {
                case HttpURLConnection.HTTP_OK, HttpURLConnection.HTTP_NO_CONTENT -> {
                    return true;
                }
                case HttpURLConnection.HTTP_NOT_FOUND -> JOptionPane.showMessageDialog(null, "Ingreso no encontrado con ID: " + empleado.getIdEmpleado());
                default -> JOptionPane.showMessageDialog(null, "Error al eliminar ingreso. Código: " + responseCode);
            }
        } catch (HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(null, "Error de conexión al eliminar ingreso: " + e.getMessage());
        }

        return false;
    }
       

  public void llenarCboEmpleado(JComboBox<String> combo) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        combo.setModel(model);

        model.addElement("SELECCIONE UN USUARIO");

        try {
            // URL de la API
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empleados");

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
                Type listType = new TypeToken<List<Dempleado>>(){}.getType();
                List<Dempleado> empleados = gson.fromJson(response.toString(), listType);

                // Llenar ComboBox
                for (Dempleado emp : empleados) {
                    model.addElement(emp.getUsuario()); // usa el campo "usuario"
                }

            } else {
                JOptionPane.showMessageDialog(null, "❌ Error al obtener empleados. Código: " + con.getResponseCode());
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error llenando combo: " + e.getMessage());
        }
    }



}
