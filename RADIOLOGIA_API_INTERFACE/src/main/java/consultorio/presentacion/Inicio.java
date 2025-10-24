package consultorio.presentacion;

import consultorio.Logica.ApiEmpleado;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import consultorio.Datos.Dempleado;
import consultorio.Diseño.AplicarIcono;
import consultorio.controladores.ConfiguradorApi;
import java.awt.HeadlessException;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class Inicio extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    @SuppressWarnings("LeakingThisInConstructor")
    public Inicio() {
        initComponents();
        setLocationRelativeTo(null);
        AplicarIcono.icono(this, "/consultorio/imagenes/rayos-x.png");
        ApiEmpleado Usuario = new ApiEmpleado();
        Usuario.llenarCboEmpleado(cboUsualrio);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton2 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        chkVerPassword = new javax.swing.JCheckBox();
        jButton3 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        txtPassword = new javax.swing.JPasswordField();
        btningresar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        cboUsualrio = new javax.swing.JComboBox<>();
        btningresar1 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        jButton2.setText("jButton2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        chkVerPassword.setText("Ver");
        chkVerPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkVerPasswordActionPerformed(evt);
            }
        });
        jPanel1.add(chkVerPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 140, 40, 30));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/password.png"))); // NOI18N
        jButton3.setFocusable(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, 40, 30));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/usuario.png"))); // NOI18N
        jButton1.setFocusable(false);
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 40, 30));

        txtPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtPasswordMouseClicked(evt);
            }
        });
        txtPassword.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPasswordKeyPressed(evt);
            }
        });
        jPanel1.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 140, 200, 30));

        btningresar.setBackground(new java.awt.Color(0, 153, 255));
        btningresar.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btningresar.setForeground(new java.awt.Color(255, 255, 255));
        btningresar.setText("INGRESAR");
        btningresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btningresarActionPerformed(evt);
            }
        });
        jPanel1.add(btningresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 190, 110, 31));

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("BIENVENIDO");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 60, 200, 31));

        cboUsualrio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cboUsualrio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel1.add(cboUsualrio, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 200, 30));

        btningresar1.setBackground(new java.awt.Color(0, 153, 255));
        btningresar1.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btningresar1.setForeground(new java.awt.Color(255, 255, 255));
        btningresar1.setText("CERRAR");
        btningresar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btningresar1ActionPerformed(evt);
            }
        });
        jPanel1.add(btningresar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 190, 110, 31));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/2.png"))); // NOI18N
        jLabel4.setText("jLabel4");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 300));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btningresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresarActionPerformed

        try {
            String usuario = (String) cboUsualrio.getSelectedItem();
            String clave = new String(txtPassword.getPassword());

            if (usuario == null || usuario.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debes seleccionar un usuario.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (clave.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "La contraseña no puede estar vacía.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/empleados/login");

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(true);

            // Enviar credenciales
            String jsonInput = "{\"usuario\":\"" + usuario + "\",\"contrasena\":\"" + clave + "\"}";
            try (OutputStream os = con.getOutputStream()) {
                byte[] input = jsonInput.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = con.getResponseCode();

            if (responseCode == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) {
                    response.append(line.trim());
                }

                Gson gson = new Gson();
                Dempleado empleado = gson.fromJson(response.toString(), Dempleado.class);

//                    JOptionPane.showMessageDialog(this, "Bienvenido " + empleado.getNombres()
//                            + " (" + empleado.getRol() + ")");
                // Abrir ventana según el rol
                Panel_Principal panel = new Panel_Principal();
                panel.setUsuario(empleado); // ✅ ahora también pasa Admin
                panel.setVisible(true);
                this.dispose();

            } else if (responseCode == 401 || responseCode == 403) {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error de autenticación", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Error de conexión: " + responseCode, "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(this, "Error al iniciar sesión: " + e.getMessage(), "Excepción", JOptionPane.ERROR_MESSAGE);

        }
    }//GEN-LAST:event_btningresarActionPerformed

    private void txtPasswordMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPasswordMouseClicked
        // TODO add your handling code here:

    }//GEN-LAST:event_txtPasswordMouseClicked

    private void txtPasswordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPasswordKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            try {
                String usuario = (String) cboUsualrio.getSelectedItem();
                String clave = new String(txtPassword.getPassword());

                if (usuario == null || usuario.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Debes seleccionar un usuario.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (clave.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "La contraseña no puede estar vacía.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
                URL url = new URL(baseUrl + "/api/empleados/login");

                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod("POST");
                con.setRequestProperty("Content-Type", "application/json");
                con.setDoOutput(true);

                // Enviar credenciales
                String jsonInput = "{\"usuario\":\"" + usuario + "\",\"contrasena\":\"" + clave + "\"}";
                try (OutputStream os = con.getOutputStream()) {
                    byte[] input = jsonInput.getBytes("utf-8");
                    os.write(input, 0, input.length);
                }

                int responseCode = con.getResponseCode();

                if (responseCode == 200) {
                    BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = in.readLine()) != null) {
                        response.append(line.trim());
                    }

                    Gson gson = new Gson();
                    Dempleado empleado = gson.fromJson(response.toString(), Dempleado.class);

//                    JOptionPane.showMessageDialog(this, "Bienvenido " + empleado.getNombres()
//                            + " (" + empleado.getRol() + ")");
                    // Abrir ventana según el rol
                    Panel_Principal panel = new Panel_Principal();
                    panel.setUsuario(empleado); // ✅ ahora también pasa Admin
                    panel.setVisible(true);
                    this.dispose();

                } else if (responseCode == 401 || responseCode == 403) {
                    JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error de autenticación", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Error de conexión: " + responseCode, "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (JsonSyntaxException | HeadlessException | IOException e) {
                JOptionPane.showMessageDialog(this, "Error al iniciar sesión: " + e.getMessage(), "Excepción", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_txtPasswordKeyPressed

    private void chkVerPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkVerPasswordActionPerformed
        // TODO add your handling code here:
        if (chkVerPassword.isSelected()) {
            txtPassword.setEchoChar((char) 0); // Mostrar contraseña
        } else {
            txtPassword.setEchoChar('•'); // Ocultar contraseña
        }

    }//GEN-LAST:event_chkVerPasswordActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void btningresar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresar1ActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btningresar1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Inicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        try {
            UIManager.setLookAndFeel(new FlatIntelliJLaf());
        } catch (UnsupportedLookAndFeelException e) {
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Inicio().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btningresar;
    private javax.swing.JButton btningresar1;
    private javax.swing.JComboBox<String> cboUsualrio;
    private javax.swing.JCheckBox chkVerPassword;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txtPassword;
    // End of variables declaration//GEN-END:variables
}
