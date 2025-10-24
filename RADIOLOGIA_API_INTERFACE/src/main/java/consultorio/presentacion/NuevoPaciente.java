package consultorio.presentacion;

import consultorio.Logica.ApiPacientes;
import consultorio.Datos.Dpacientes;
import consultorio.Diseño.AplicarIcono;
import consultorio.Diseño.BotonRedondo;
import javax.swing.JFrame;
import javax.swing.JOptionPane;


public class NuevoPaciente extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    public NuevoPaciente() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("REGISTAR O EDITAR PACIENTE");
        AplicarIcono.icono(this, "/consultorio/imagenes/rayos-x.png");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        limpiar();
    }

    private String accion = "ingresar";

    private void limpiar() {
        txtid_paciente.setVisible(false);
        txtnombre.setText("0");
        txtapellido.setText("0");
        cbotipodocumento.setSelectedItem("Seleccionar");
        txtdocumento.setText("0");
        txtedad.setText("0");
        cbosexo.setSelectedItem("Seleccionar");
        txtdireccion.setText("0");
        txttelefono.setText("0");
        txtemail.setText("0");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel12 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtnombre = new javax.swing.JTextField();
        txtapellido = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cbotipodocumento = new javax.swing.JComboBox<>();
        txtdocumento = new javax.swing.JTextField();
        txtdireccion = new javax.swing.JTextField();
        txttelefono = new javax.swing.JTextField();
        txtemail = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        cbosexo = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        txtedad = new javax.swing.JTextField();
        txtid_paciente = new javax.swing.JTextField();
        btnregistrar = new BotonRedondo("Registrar");
        btneditar = new BotonRedondo("Editar");
        btnnuevo = new BotonRedondo("Nuevo");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));

        jPanel12.setBackground(new java.awt.Color(204, 204, 204));
        jPanel12.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "NUEVO PACIENTE", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N
        jPanel12.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel3.setText("NOMBRES:");
        jPanel12.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(57, 33, -1, -1));

        txtnombre.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtnombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombreActionPerformed(evt);
            }
        });
        jPanel12.add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(124, 24, 218, 25));

        txtapellido.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtapellido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtapellidoActionPerformed(evt);
            }
        });
        jPanel12.add(txtapellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(124, 55, 218, 25));

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel4.setText("APELLIDOS:");
        jPanel12.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 59, -1, -1));

        cbotipodocumento.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbotipodocumento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Tarjeta de identidad", "Cedula de ciudadania", "Cedula extrangeria ", "Pasaporte", " " }));
        cbotipodocumento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbotipodocumentoActionPerformed(evt);
            }
        });
        jPanel12.add(cbotipodocumento, new org.netbeans.lib.awtextra.AbsoluteConstraints(124, 86, 218, 25));

        txtdocumento.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtdocumento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdocumentoActionPerformed(evt);
            }
        });
        jPanel12.add(txtdocumento, new org.netbeans.lib.awtextra.AbsoluteConstraints(124, 117, 218, 25));

        txtdireccion.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtdireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdireccionActionPerformed(evt);
            }
        });
        jPanel12.add(txtdireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(124, 184, 218, 25));

        txttelefono.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txttelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttelefonoActionPerformed(evt);
            }
        });
        jPanel12.add(txttelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(124, 215, 218, 25));

        txtemail.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtemail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtemailActionPerformed(evt);
            }
        });
        jPanel12.add(txtemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(124, 246, 218, 25));

        jLabel7.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel7.setText("N° DOCUMENTO:");
        jPanel12.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 121, -1, -1));

        jLabel8.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel8.setText("DIRECCIÓN:");
        jPanel12.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 188, -1, -1));

        jLabel6.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel6.setText("TIPO DOCUMENTO:");
        jPanel12.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(11, 90, -1, -1));

        jLabel10.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel10.setText("TELEFONO:");
        jPanel12.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(55, 219, -1, -1));

        jLabel11.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel11.setText("EMAIL:");
        jPanel12.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 250, -1, -1));

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel5.setText("EDAD:");
        jPanel12.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(79, 152, -1, -1));

        cbosexo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbosexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Masculino", "Femenino", "No definido" }));
        jPanel12.add(cbosexo, new org.netbeans.lib.awtextra.AbsoluteConstraints(242, 148, -1, 25));

        jLabel9.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel9.setText("SEXO:");
        jPanel12.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(201, 152, -1, -1));

        txtedad.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtedad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtedadActionPerformed(evt);
            }
        });
        jPanel12.add(txtedad, new org.netbeans.lib.awtextra.AbsoluteConstraints(123, 148, 70, 25));

        txtid_paciente.setText("IDPACIENTE");
        jPanel12.add(txtid_paciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 50, -1));

        btnregistrar.setBackground(new java.awt.Color(204, 204, 204));
        btnregistrar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnregistrar.setText("Registrar");
        btnregistrar.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        btnregistrar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnregistrar.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnregistrar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnregistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregistrarActionPerformed(evt);
            }
        });
        jPanel12.add(btnregistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, 90, 30));

        btneditar.setBackground(new java.awt.Color(204, 204, 204));
        btneditar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btneditar.setText("Editar");
        btneditar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btneditar.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btneditar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btneditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneditarActionPerformed(evt);
            }
        });
        jPanel12.add(btneditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 310, 80, 30));

        btnnuevo.setBackground(new java.awt.Color(204, 204, 204));
        btnnuevo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnnuevo.setText("Nuevo");
        btnnuevo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnnuevo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnnuevo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnnuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnnuevoActionPerformed(evt);
            }
        });
        jPanel12.add(btnnuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 310, 80, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtnombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombreActionPerformed
        // TODO add your handling code here:
        txtnombre.transferFocus();
    }//GEN-LAST:event_txtnombreActionPerformed

    private void txtapellidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtapellidoActionPerformed
        // TODO add your handling code here:
        txtapellido.transferFocus();
    }//GEN-LAST:event_txtapellidoActionPerformed

    private void txtedadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtedadActionPerformed
        // TODO add your handling code here:
        txtedad.transferFocus();
    }//GEN-LAST:event_txtedadActionPerformed

    private void cbotipodocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbotipodocumentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbotipodocumentoActionPerformed

    private void txtdocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdocumentoActionPerformed
        // TODO add your handling code here:
        txtdocumento.transferFocus();
    }//GEN-LAST:event_txtdocumentoActionPerformed

    private void txtdireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdireccionActionPerformed
        // TODO add your handling code here:
        txtdireccion.transferFocus();
    }//GEN-LAST:event_txtdireccionActionPerformed

    private void txttelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttelefonoActionPerformed
        // TODO add your handling code here:
        txttelefono.transferFocus();
    }//GEN-LAST:event_txttelefonoActionPerformed

    private void txtemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtemailActionPerformed
        // TODO add your handling code here:
        txtemail.transferFocus();
    }//GEN-LAST:event_txtemailActionPerformed

    private void btneditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneditarActionPerformed
        // TODO add your handling code here:
        btnregistrar.setText("Guardar");
        limpiar();
        accion = "guardar";

        ListaPacientes paceintes = new ListaPacientes();
        paceintes.setExtendedState(JFrame.NORMAL);
        paceintes.requestFocus();
        paceintes.toFront();
        paceintes.setVisible(true);
    }//GEN-LAST:event_btneditarActionPerformed

    private void btnnuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnuevoActionPerformed
        // TODO add your handling code here:
        limpiar();
        btnregistrar.setText("Guardar");
        accion = "ingresar  ";
    }//GEN-LAST:event_btnnuevoActionPerformed

    private void btnregistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistrarActionPerformed
        // TODO add your handling code here:
        if (txtnombre.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar un Nombre para el paciente", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtnombre.requestFocus();
            return;
        }
        if (txtapellido.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar un apellido para el paciente", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtapellido.requestFocus();
            return;
        }

        if (txtdocumento.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar una identificacion.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtdocumento.requestFocus();
            return;
        }

        if (txtdireccion.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar un login para el paciente", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtdireccion.requestFocus();
            return;
        }
        if (txttelefono.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar un password para el paciente", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txttelefono.requestFocus();
            return;
        }
        Dpacientes dts = new Dpacientes();
        ApiPacientes func = new ApiPacientes();

        dts.setNombrePaciente(txtnombre.getText().trim());
        dts.setApellidoPaciente(txtapellido.getText().trim());
        int tipo = cbotipodocumento.getSelectedIndex();
        dts.setTipoIdentificacion(cbotipodocumento.getItemAt(tipo).trim());

        dts.setIdentificacion(txtdocumento.getText().trim());
        dts.setEdadPaciente(txtedad.getText().trim());
        int Sexo = cbosexo.getSelectedIndex();
        dts.setSexoPaciente(cbosexo.getItemAt(Sexo).trim());
        dts.setDireccion(txtdireccion.getText().trim());
        dts.setTelefono(txttelefono.getText().trim());
        dts.setEmail(txtemail.getText().trim());

        if (accion.equals("ingresar")) {
            String respuesta = func.guardar(dts);
            if (respuesta.startsWith("{")) {
                JOptionPane.showMessageDialog(null, "Registrado satisfactoriamente");
//                String id_paciente = txtid_paciente.getText();
//                String nombre = txtnombre.getText() + " " + txtapellido.getText();
//                String tipo_identificacion = cbotipodocumento.getItemAt(tipo);
//                String identificacion = txtdocumento.getText();
//                String edad = txtedad.getText();
//                String sexo = cbosexo.getItemAt(Sexo);
//                String direccion = txtdireccion.getText();
//                String telefono = txttelefono.getText();
//                String email = txtemail.getText();
//                principal.recibirDatosPaciente(id_paciente, nombre, tipo_identificacion, identificacion, edad, sexo, direccion, telefono, email);
                limpiar();
                dispose();
            }
        } else if (accion.equals("guardar")) {
            dts.setIdPaciente(Long.parseLong(txtid_paciente.getText()));

            if (func.actualizar(dts)) {
                JOptionPane.showMessageDialog(rootPane, "El paciente fue Editado satisfactoriamente");
//                String id_paciente = txtid_paciente.getText();
//                String nombre = txtnombre.getText() + " " + txtapellido.getText();
//                String tipo_identificacion = cbotipodocumento.getItemAt(tipo);
//                String identificacion = txtdocumento.getText();
//                String edad = txtedad.getText();
//                String sexo = cbosexo.getItemAt(Sexo);
//                String direccion = txtdireccion.getText();
//                String telefono = txttelefono.getText();
//                String email = txtemail.getText();
//                principal.recibirDatosPaciente(id_paciente, nombre, tipo_identificacion, identificacion, edad, sexo, direccion, telefono, email);
                limpiar();
                dispose();
            }
        }
    }//GEN-LAST:event_btnregistrarActionPerformed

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
            java.util.logging.Logger.getLogger(NuevoPaciente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new NuevoPaciente().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btneditar;
    private javax.swing.JButton btnnuevo;
    private javax.swing.JButton btnregistrar;
    public static javax.swing.JComboBox<String> cbosexo;
    public static javax.swing.JComboBox<String> cbotipodocumento;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel12;
    public static javax.swing.JTextField txtapellido;
    public static javax.swing.JTextField txtdireccion;
    public static javax.swing.JTextField txtdocumento;
    public static javax.swing.JTextField txtedad;
    public static javax.swing.JTextField txtemail;
    public static javax.swing.JTextField txtid_paciente;
    public static javax.swing.JTextField txtnombre;
    public static javax.swing.JTextField txttelefono;
    // End of variables declaration//GEN-END:variables

    void setDefaultCloseOperation(int DISPOSE_ON_CLOSE, Panel_Principal panel_Principal) {
       
    }

    void requestFocus(Panel_Principal aThis) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void toFront(Panel_Principal aThis) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
