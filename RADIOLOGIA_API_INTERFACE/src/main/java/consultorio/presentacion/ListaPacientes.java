package consultorio.presentacion;

import consultorio.Logica.ApiPacientes;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import consultorio.Datos.Dpacientes;
import consultorio.Diseño.AplicarIcono;
import consultorio.Diseño.BotonRedondo;
import consultorio.Diseño.Estilo_tablas;
import consultorio.controladores.ConfiguradorApi;
import java.awt.Color;
import java.awt.Font;
import java.awt.HeadlessException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.Icon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author JEFE CIBERSEGURIDA
 */
public class ListaPacientes extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Creates new form ListaPacientes
     */
    public ListaPacientes() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("LISTA DE PACINETES");
        AplicarIcono.icono(this, "/consultorio/imagenes/rayos-x.png");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        EstiloTabla();
        mostrarPacintes();
        FiltrarBusqueda();
    }

    private void FiltrarBusqueda() {
        txtbuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtbuscar, tablaPacientes);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtbuscar, tablaPacientes);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtbuscar, tablaPacientes);
            }
        });
    }

    private void filtrarTablaGeneral(JTextField txtBuscar, JTable tabla) {
        // Verificar si el modelo es del tipo correcto
        if (!(tabla.getModel() instanceof DefaultTableModel)) {
            return;
        }

        DefaultTableModel model = (DefaultTableModel) tabla.getModel();

        // Asegurar que la tabla tenga un RowSorter asignado
        if (tabla.getRowSorter() == null || !(tabla.getRowSorter() instanceof TableRowSorter)) {
            TableRowSorter<DefaultTableModel> newSorter = new TableRowSorter<>(model);
            tabla.setRowSorter(newSorter);
        }

        TableRowSorter<?> sorter = (TableRowSorter<?>) tabla.getRowSorter();
        String texto = txtBuscar.getText().trim();

        if (texto.isEmpty()) {
            sorter.setRowFilter(null); // Mostrar todos los registros
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(texto)));
        }
    }

    void ocultar_columnasexamen() {
        int[] columnasOcultas = {0, 3, 5, 6, 7, 8, 9};
        Estilo_tablas.ocultarColumnas(tablaPacientes, columnasOcultas);

    }

    private void mostrarPacintes() {
        try {
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            URL url = new URL(baseUrl + "/api/paciente");

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setRequestProperty("Accept", "application/json");

            if (con.getResponseCode() == 200) {
                StringBuilder response = new StringBuilder();
                try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
                    String inputLine;
                    while ((inputLine = in.readLine()) != null) {
                        response.append(inputLine);
                    }
                }

                // ✅ Convertir JSON a lista de empleados
                Gson gson = new Gson();
                java.lang.reflect.Type listType = new TypeToken<List<Dpacientes>>() {
                }.getType();
                List<Dpacientes> paciente = gson.fromJson(response.toString(), listType);

                // ✅ Si no existe modelo, crearlo; si ya existe, limpiar
                DefaultTableModel model = (DefaultTableModel) tablaPacientes.getModel();
                model.setRowCount(0); // limpiar filas

                // ✅ Si el modelo está vacío (primera vez), definir columnas
                if (model.getColumnCount() == 0) {
                    model.addColumn("ID");
                    model.addColumn("Nombre");
                    model.addColumn("Apellido");
                    model.addColumn("Tipo");
                    model.addColumn("Identificacion");
                    model.addColumn("Edad");
                    model.addColumn("Sexo");
                    model.addColumn("Direccion");
                    model.addColumn("Telefono");
                    model.addColumn("Email");

                }

                // ✅ Agregar filas
                for (Dpacientes e : paciente) {
                    model.addRow(new Object[]{
                        e.getIdPaciente(),
                        e.getNombrePaciente(),
                        e.getApellidoPaciente(),
                        e.getTipoIdentificacion(),
                        e.getIdentificacion(),
                        e.getEdadPaciente(),
                        e.getSexoPaciente(),
                        e.getDireccion(),
                        e.getTelefono(),
                        e.getEmail(),});

                }

                tablaPacientes.setModel(model);
                ocultar_columnasexamen();

            } else {
                JOptionPane.showMessageDialog(this, "Error al obtener empresas: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar datos de empresas: " + e.getMessage());
        }
    }

    private void EstiloTabla() {
        Estilo_tablas.configurarTabla(tablaPacientes);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton6 = new BotonRedondo("Eliminar");
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaPacientes = new javax.swing.JTable();
        lblTotalRegistros = new javax.swing.JLabel();
        txtbuscar = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jButton6.setBackground(new java.awt.Color(204, 204, 204));
        jButton6.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/basura.png"))); // NOI18N
        jButton6.setText("Eliminar");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        tablaPacientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "NOMBRE", "APELLIDO", "DOCUEMNTO", "Title 4", "Title 5", "Title 6", "Title 7", "Title 8", "Title 9", "Title 10"
            }
        ));
        tablaPacientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tablaPacientesMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(tablaPacientes);

        lblTotalRegistros.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblTotalRegistros.setText("Total Registro:");

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel2.setText("BUSCAR :");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel3MouseEntered(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtbuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton6))
                    .addComponent(lblTotalRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(12, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtbuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel2))
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton6, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalRegistros)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tablaPacientesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaPacientesMousePressed
        // TODO add your handling code here:
        if (evt.getClickCount() == 2) {
            int fila = tablaPacientes.getSelectedRow();
            String id;
            String nombre;
            String apellido;
            String tipo_documento;
            String documento;
            String edad;
            String sexo;
            String direccion;
            String telefono;
            String email;

            id = tablaPacientes.getValueAt(fila, 0).toString();
            nombre = tablaPacientes.getValueAt(fila, 1).toString();
            apellido = tablaPacientes.getValueAt(fila, 2).toString();
            tipo_documento = tablaPacientes.getValueAt(fila, 3).toString();
            documento = tablaPacientes.getValueAt(fila, 4).toString();
            edad = tablaPacientes.getValueAt(fila, 5).toString();
            sexo = tablaPacientes.getValueAt(fila, 6).toString();
            direccion = tablaPacientes.getValueAt(fila, 7).toString();
            telefono = tablaPacientes.getValueAt(fila, 8).toString();
            email = tablaPacientes.getValueAt(fila, 9).toString();

            Panel_Principal.txtidpacientes.setText(id);
            Panel_Principal.txtnombre.setText(nombre);
            Panel_Principal.txtapellido.setText(apellido);
            Panel_Principal.cbotipodocumento.setSelectedItem(tipo_documento);
            Panel_Principal.txtdocumento.setText(documento);
            Panel_Principal.txtedad.setText(edad);
            Panel_Principal.cbosexo.setSelectedItem(sexo);
            Panel_Principal.txtdireccion.setText(direccion);
            Panel_Principal.txttelefono.setText(telefono);
            Panel_Principal.txtemail.setText(email);

            this.dispose();

        }
    }//GEN-LAST:event_tablaPacientesMousePressed

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        // TODO add your handling code here:


    }//GEN-LAST:event_jLabel3MouseClicked

    private void jLabel3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseEntered
        // TODO add your handling code here:
        // Crear un JLabel con texto en negrita y fondo blanco
        JLabel label = new JLabel("<html><b>El campo de búsqueda permite localizar al paciente<br> ingresando su número de documento o por nombre.</b></html>");
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setForeground(Color.BLACK);

        // Crear un ícono de información (puedes cambiarlo si deseas otro)
        Icon icono = UIManager.getIcon("OptionPane.informationIcon");

        // Mostrar el JOptionPane personalizado
        JOptionPane.showMessageDialog(
                null,
                label,
                "Ayuda de Búsqueda",
                JOptionPane.INFORMATION_MESSAGE,
                icono
        );
    }//GEN-LAST:event_jLabel3MouseEntered

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = tablaPacientes.getSelectedRow();

        if (filaSeleccionada >= 0) {
            int confirmacion = JOptionPane.showConfirmDialog(rootPane, "¿Estás seguro de eliminar el paciente?", "Confirmar", JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                ApiPacientes func = new ApiPacientes();
                Dpacientes dts = new Dpacientes();

                // Obtener el ID de la columna 0 de la fila seleccionada
                Long idPaciente = Long.parseLong(tablaPacientes.getValueAt(filaSeleccionada, 0).toString());
                dts.setIdPaciente(idPaciente);

                func.eliminar(dts);
                mostrarPacintes(); // Refrescar tabla
            }
        } else {
            JOptionPane.showMessageDialog(null, "Debes seleccionar un paciente de la tabla.");
        }

    }//GEN-LAST:event_jButton6ActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ListaPacientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ListaPacientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ListaPacientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ListaPacientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new ListaPacientes().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTotalRegistros;
    private javax.swing.JTable tablaPacientes;
    private javax.swing.JTextField txtbuscar;
    // End of variables declaration//GEN-END:variables
}
