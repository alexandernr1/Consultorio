package consultorio.presentacion;

import consultorio.Logica.ApiEmpleado;
import consultorio.Logica.ApiEmpresas;
import consultorio.Logica.ApiEstudios;
import consultorio.Logica.ApiExamen;
import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.intellijthemes.FlatArcDarkIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatArcIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatCobalt2IJTheme;
import com.formdev.flatlaf.intellijthemes.FlatGradiantoDeepOceanIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatHighContrastIJTheme;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import consultorio.Datos.Dempleado;
import consultorio.Datos.Dempresas;
import consultorio.Datos.Destudios;
import consultorio.Datos.Dexamen;
import consultorio.Datos.Dpacientes;
import consultorio.Datos.DtarifaEstudio;
import consultorio.Datos.Dtarifas;
import consultorio.Diseño.AplicarIcono;
import consultorio.Diseño.BotonRedondo;
import consultorio.Diseño.Estilo_tablas;
import consultorio.Diseño.CampoFecha;
import consultorio.Diseño.EstadoTablaExamen;
import consultorio.Diseño.MayusculasFilter;
import consultorio.Logica.ApiPacientes;
import consultorio.Logica.ApiTarifa;
import consultorio.Logica.ApiTarifaEstudio;
import consultorio.controladores.ConfiguradorApi;
import consultorio.controladores.GsonProvider;
import reportes.Consulta_Por_Empresa;
import reportes.Consultas;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JWindow;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.text.AbstractDocument;
import javax.swing.text.JTextComponent;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

public class Panel_Principal extends javax.swing.JFrame {

    private static final long serialVersionUID = 1L;

    NumberFormat formatoMiles = NumberFormat.getNumberInstance(Locale.US);

    public static Boolean SesionIniciada = false;

    private JWindow ayudaWindow;

    @SuppressWarnings("LeakingThisInConstructor")
    public Panel_Principal() {
        initComponents();
        initUI();
        setLocationRelativeTo(null);
        setTitle("A.M.H-RADIOLOGIA");
        AplicarIcono.icono(this, "/consultorio/imagenes/rayos-x.png");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setBounds(0, 0, screenSize.width, screenSize.height);
        setVisible(true);
        ActualizarSistema();

    }

    private String accion = "guardar";
    private String accion1 = "editar";

    private void ActualizarSistema() {
        mostrar();
        mostrarExamenes();
        mostrarEmpresas();
        mostrarEstudio();
        mostrarTarifa();
        mostrarTarifa_estudio();
        mostrarConsultas();
        configurarTabla();
        limpiar();
        llenarCombobox();
        inicializarCombo();
        fecha();
        AplicarMayusculas();
        AutoCompleteDecoreitor();
        AutoCompleteDecoreitorCBO();
        FiltrarBusqueda();

        tablaconsultasEmpresa.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

    }

    private void AplicarMayusculas() {
        ((AbstractDocument) txtnombre.getDocument()).setDocumentFilter(new MayusculasFilter());
        ((AbstractDocument) txtConsecutivo_pa.getDocument()).setDocumentFilter(new MayusculasFilter());
        ((AbstractDocument) txtapellido.getDocument()).setDocumentFilter(new MayusculasFilter());
        ((AbstractDocument) txtDIA.getDocument()).setDocumentFilter(new MayusculasFilter());

    }

    private void inicializarCombo() {
        cbo_nombre_estudio.setEditable(true);
        AutoCompleteDecorator.decorate(cbo_nombre_estudio);

        cbo_nombre_estudio.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String seleccionado = (String) cbo_nombre_estudio.getSelectedItem();

                // 🚨 Validar que el texto coincida con un item real en el combo
                boolean existe = false;
                for (int i = 0; i < cbo_nombre_estudio.getItemCount(); i++) {
                    if (seleccionado.equals(cbo_nombre_estudio.getItemAt(i))) {
                        existe = true;
                        break;
                    }
                }

                if (!existe) {
                    // 🧼 Borra el texto visible del combo sin eliminar los ítems
                    ((JTextComponent) cbo_nombre_estudio.getEditor().getEditorComponent()).setText("");

                    // Limpia campos relacionados
                    txtid_estudio.setText("");
                    //                TXTDIAGNOSTICOS.setText("");
                    return;
                }

                // ✅ Validar que NO sea null, vacío ni el placeholder
                if (seleccionado == null
                        || seleccionado.trim().isEmpty()
                        || seleccionado.equalsIgnoreCase("SELECCIONE UN ESTUDIO")) {
                    return;
                }

                try {
                    ApiEstudios api = new ApiEstudios();
                    Destudios estudio = api.buscar(null, seleccionado);

                    if (estudio != null && estudio.getIdEstudio() != null) {
                        // ✅ Sí existe → cargamos los datos
                        txtid_estudio.setText(estudio.getIdEstudio().toString());
                        cbo_tipo_estudio.setSelectedItem(estudio.getTipoEstudio());
                        if (!accion.equals("editar")) {
                            txtDIA.setText(estudio.getTextoNormal());
                        }

//                    } else {
//                        // ❌ No existe → limpiar campos y preguntar al usuario
//                        ((JTextComponent) cbo_nombre_estudio.getEditor().getEditorComponent()).setText("");
//                        txtid_estudio.setText("");
                    
                 ////                    TXTDIAGNOSTICOS.setText("");
//
//                        int opcion = JOptionPane.showConfirmDialog(
//                                null,
//                                "El estudio '" + seleccionado + "' no está registrado.\n¿Desea registrarlo ahora?",
//                                "Estudio no encontrado",
//                                JOptionPane.YES_NO_OPTION,
//                                JOptionPane.QUESTION_MESSAGE
//                        );
//
//                        if (opcion == JOptionPane.YES_OPTION) {
//                            int index = estilo_Pestañas.indexOfComponent(PanelEstudio);
//                            if (index != -1) {
//                                estilo_Pestañas.setSelectedIndex(index);
//                            } else {
//                                JOptionPane.showMessageDialog(rootPane,
//                                        "No se encontró el panel de estudios en las pestañas.",
//                                        "Error", JOptionPane.ERROR_MESSAGE);
//                            }
//                        }
                    }

                } catch (HeadlessException ex) {
                    JOptionPane.showMessageDialog(null, "Error al buscar estudio: " + ex.getMessage());
                }
            }
        });
    }

    private void initUI() {
        setTitle("Demo FlatLaf Temas");

        // --- Menú ---
        JMenuBar menuBar = new JMenuBar();
        JMenu menuTema = new JMenu("Temas");

        // 🔹 Lista de temas disponibles
        String[][] temas = {
            {"Flat Light", "FlatLightLaf"},
            {"Flat Dark", "FlatDarkLaf"},
            {"Flat IntelliJ", "FlatIntelliJLaf"},
            {"Flat Darcula", "FlatDarculaLaf"},
            {"Arc", "FlatArcIJTheme"},
            {"Arc Dark", "FlatArcDarkIJTheme"},
            {"Carbon", "FlatCarbonIJTheme"},
            {"Cobalt2", "FlatCobalt2IJTheme"},
            {"Gradianto Deep Ocean", "FlatGradiantoDeepOceanIJTheme"},
            {"High Contrast", "FlatHighContrastIJTheme"}
        };

        for (String[] tema : temas) {
            JMenuItem item = new JMenuItem(tema[0]);
            item.addActionListener(e -> aplicarTema(tema[1]));
            menuTema.add(item);
        }

        menuBar.add(menuTema);
        setJMenuBar(menuBar);

        // --- Contenido ---
        add(new JLabel("Selecciona un tema desde el menú", SwingConstants.CENTER), BorderLayout.CENTER);
    }

    private void aplicarTema(String nombreTema) {
        try {
            switch (nombreTema) {
                case "FlatLightLaf" ->
                    UIManager.setLookAndFeel(new FlatLightLaf());
                case "FlatDarkLaf" ->
                    UIManager.setLookAndFeel(new FlatDarkLaf());
                case "FlatIntelliJLaf" ->
                    UIManager.setLookAndFeel(new FlatIntelliJLaf());
                case "FlatDarculaLaf" ->
                    UIManager.setLookAndFeel(new FlatDarculaLaf());
                case "FlatArcIJTheme" ->
                    UIManager.setLookAndFeel(new FlatArcIJTheme());
                case "FlatArcDarkIJTheme" ->
                    UIManager.setLookAndFeel(new FlatArcDarkIJTheme());
                case "FlatCarbonIJTheme" ->
                    UIManager.setLookAndFeel(new FlatCarbonIJTheme());
                case "FlatCobalt2IJTheme" ->
                    UIManager.setLookAndFeel(new FlatCobalt2IJTheme());
                case "FlatGradiantoDeepOceanIJTheme" ->
                    UIManager.setLookAndFeel(new FlatGradiantoDeepOceanIJTheme());
                case "FlatHighContrastIJTheme" ->
                    UIManager.setLookAndFeel(new FlatHighContrastIJTheme());
            }

            // 🔹 Refrescar todas las ventanas abiertas
            for (Window window : Window.getWindows()) {
                SwingUtilities.updateComponentTreeUI(window);
            }
        } catch (UnsupportedLookAndFeelException ex) {
        }
    }

//    @SuppressWarnings("static-access")
//    public void recibirDatosPaciente(String id_paciente, String nombre, String tipo_identificacion, String identificacion, String edad, String sexo,
//            String direccion, String telefono, String email) {
//
//        txtidpacientes.setText(id_paciente);
//        cajaBuscar.setText(nombre);
//        cbotipodocumento.setSelectedItem(tipo_identificacion);
//        txtdocumento.setText(identificacion);
//        txtedad.setText(edad);
//        cbosexo.setSelectedItem(sexo);
//        txtdireccion.setText(direccion);
//        txttelefono.setText(telefono);
//        txtemail.setText(email);
//    }
    public void setUsuario(Dempleado usuario) {
        lblnombre.setText(usuario.getNombres() + " " + usuario.getApellidos());
        lblestado.setText(usuario.getEstado());
        lblid_empleado.setText(String.valueOf(usuario.getIdEmpleado()));
        lblAcceso.setText(usuario.getRol());

        String acceso = usuario.getRol();

        if (!"Administrador".equalsIgnoreCase(acceso)) {
            // Ocultar la pestaña llamada pestañaAvanzado del JTabbedPane
            int index = estilo_Pestañas.indexOfComponent(PanelAvanzado);
            if (index != -1) {
                estilo_Pestañas.remove(index);
            }

            //        JOptionPane.showMessageDialog(null, 
//            "Este usuario no tiene permisos para acceder a funciones avanzadas.", 
//            "Acceso limitado", 
//            JOptionPane.WARNING_MESSAGE);
        } else {
            // Asegurarse de que la pestaña esté presente si el usuario sí es administrador
            int index = estilo_Pestañas.indexOfComponent(PanelAvanzado);
            if (index == -1) {
                estilo_Pestañas.addTab("Avanzado", PanelAvanzado);
            }
        }
    }

    public void llenarCombobox() {

        //llenamos los cbos de empresas
        ApiEmpresas cliente = new ApiEmpresas();
        cliente.llenarCboIdEmpresas(cbocodigo_empresa);
        cliente.llenarCboEmpresas(cboNombre_Empresas);
        cliente.llenarCboEmpresas(cbo_nombre_Empresa_Consulta);

        ApiEstudios estudio = new ApiEstudios();
        estudio.llenarCboEstudios(cbo_tipo_estudio);//examen
        estudio.llenarCboEstudios(cboTipo_Tarifa_Estudio);//tarifa estudio
        estudio.llenarCboEstudios(cbo_Tipo_Estudio_Consula);

        //combobox de tafifa estudio y de examen
        estudio.llenarCboEstudiosDesc(cbo_nombre_estudio);// examen
        estudio.llenarCboEstudiosDesc(cbo_nombre_estudio1);// tarifa estudio

        ApiTarifa tarifa = new ApiTarifa();
        tarifa.llenarCboTarifas(cbocod_tarifa);
        tarifa.llenarCboTarifas(cboTipo_Tarifa);

    }

    private void AutoCompleteDecoreitorCBO() {
//        AutoCompleteDecorator.decorate(cbo_nombre_estudio);
        AutoCompleteDecorator.decorate(cbo_nombre_estudio1);
        AutoCompleteDecorator.decorate(cbo_nombre_Empresa_Consulta);

    }

    private void fecha() {

        LocalDateTime fechaHoraActual = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a", Locale.ENGLISH);
        String fechaHoraActualFormateada = fechaHoraActual.format(formatter);

        txtfecha.setText(fechaHoraActualFormateada);

    }

    private void FiltrarBusqueda() {
        txtbuscarPacientes.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtbuscarPacientes, tablaExamen);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtbuscarPacientes, tablaExamen);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtbuscarPacientes, tablaExamen);
            }
        });
        txtBuscarEmpresa.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarEmpresa, tablaEmpresas);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarEmpresa, tablaEmpresas);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarEmpresa, tablaEmpresas);
            }
        });
        txtBuscarTarifa_estdio.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarTarifa_estdio, tablatarifas_estudio);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarTarifa_estdio, tablatarifas_estudio);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarTarifa_estdio, tablatarifas_estudio);
            }
        });
        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscar, tablalistadoEmpleado);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscar, tablalistadoEmpleado);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscar, tablalistadoEmpleado);
            }
        });
        txtBuscarTarifa.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarTarifa, tablatarifas);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarTarifa, tablatarifas);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarTarifa, tablatarifas);
            }
        });
        txtBuscarEstudio.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarEstudio, tablaestudio);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarEstudio, tablaestudio);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTablaGeneral(txtBuscarEstudio, tablaestudio);
            }
        });

        DocumentListener filtroListener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                aplicarFiltro();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                aplicarFiltro();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                aplicarFiltro();
            }
        };

        // Aplicar a los campos de texto
        txt1parametro.getDocument().addDocumentListener(filtroListener);
        txt2parametro.getDocument().addDocumentListener(filtroListener);

// Filtro dinámico cuando se cambia una opción en los ComboBox
        ActionListener comboFiltroListener = e -> aplicarFiltro();

        cbo_Tipo_Estudio_Consula.addActionListener(comboFiltroListener);
        cbo_nombre_Empresa_Consulta.addActionListener(comboFiltroListener);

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

    private void aplicarFiltro() {
        @SuppressWarnings("unchecked")
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) tablaconsultas.getRowSorter();

        if (sorter != null) {
            String texto1 = txt1parametro.getText().trim();
            String texto2 = txt2parametro.getText().trim();
//            String texto3 = txtBuscar3.getText().trim();

            // Crear filtro para combinar las tres búsquedas
            RowFilter<DefaultTableModel, Object> filtro1 = RowFilter.regexFilter("(?i)" + texto1);
            RowFilter<DefaultTableModel, Object> filtro2 = RowFilter.regexFilter("(?i)" + texto2);
//            RowFilter<DefaultTableModel, Object> filtro3 = RowFilter.regexFilter("(?i)" + texto3);

            // Aplicar los filtros combinados (coincide con cualquiera de los tres)
            List<RowFilter<DefaultTableModel, Object>> filtros = Arrays.asList(filtro1, filtro2 /*, filtro3*/);
            sorter.setRowFilter(RowFilter.andFilter(filtros));
        }
    }

    private void limpiar() {
        //LIMPIAR EXAMEN
        fecha();
        txtConsecutivo_pa.setText("");
        txt_valor_estudio.setText("0.0");
        txtporcentage.setText("0");
        txtdescuento.setText("0.0");
        txtotro_concepto.setText("NO APLICA");
        txtvalor_concepto.setText("0.0");
        txtvalor_total.setText("0.0");
        txtDIA.setText("NO HAY DIAGNOSTICO");
        txtcuota_moderada.setText("0");
        cboNombre_Empresas.setSelectedItem("SELECCIONE UNA EMPRESA");
        txttipo_empresa_pa.setText("");
        txttarifa_empresa_pa.setText("");
        cboestado.setSelectedItem("SELECCIONE");
        cbo_nombre_estudio.setSelectedItem("SELECCIONE UN ESTUDIO");
        cbo_tipo_estudio.setSelectedItem("SELECCIONE UN ESTUDIO");
        TxtvalorEStudio.setText("0");
        TxtvalorEStudio.setVisible(false);

        //LIMPIAR EMPLEADO
        txtnombres.setText("");
        txtapellidos.setText("");
        txt_documento.setText("");
        cbotipo_documento.setSelectedItem("Seleccionar");
        txtdireccion_empleado.setText("");
        txtemail_empleado.setText("");
        txttelefono_empleado.setText("");
        txtlogin_empleado.setText("");
        txtpassword_empleado.setText("");
        cboacceso_empleado.setSelectedItem("seleccionar");
        cboestado_empleado.setSelectedItem("Activo");

        txtidestudio.setVisible(false);
        txtid_examen.setVisible(false);
//        txtid_estudio.setVisible(false);
        txtidpacientes.setVisible(false);
        lblid_empleado.setVisible(false);
        txtid_empleado.setText("");
        txtidestudio.setText("");
        txtid_examen.setText("");
        txtid_estudio.setText("");
        txtidpacientes.setText("");

        txtvalor_total.setText("0.0");
        txtvalor_concepto.setText("0.0");
        txtdescuento.setText("0");
//        txtDiagnostico.setVisible(false);

        //limpiar datos de empresas
        txtid_empresas.setVisible(false);
        txtnombre_empresas.setText("");
        cbotipo_empresas.setSelectedItem("SELECCIONAR");
        cbocod_tarifa.setSelectedItem("SELECCIONAR");

        //Limpiar estudio
        txtidestudio.setVisible(false);
        txtValor_Estudio.setText("0");
        cbotipo_estudio.setSelectedItem("SELECCIONAR");
        txtDescripcion.setText("NO HAY DISCRIPCION");
        txtObservacion.setText("NO HAY DISAGNOSTICO");

        //limpiar datos de pacientes
        txtidpacientes.setText("");
        cajaBuscar.setText("");
        txtnombre.setText("0");
        txtapellido.setText("0");
        txtdocumento.setText("0");
        txtedad.setText("0");
        cbotipo_documento.setSelectedItem("Seleccionar");
        cbosexo.setSelectedItem("Seleccionar");
        txtdireccion.setText("N/A");
        txttelefono.setText("N/A");
        txtemail.setText("N/A");

        //limpiar tarifa
        txtid_tarifas.setVisible(false);
        txtTipo_Tarifa.setText("");
        txtDescripcion_Tarifa.setText("");

        //limpiar tarifa estudio
        cbo_nombre_estudio1.setSelectedItem("SELECCIONAR");
        cboTipo_Tarifa.setSelectedItem("SELECCIONAR");
        txtValor.setText("0");
        txtid_tarifas_estudio.setText("");
        txtid_tarifas_estudio.setVisible(false);
        btnGuardarExamen.setEnabled(true);

    }

    private void mostrar() {
        try {
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            @SuppressWarnings("deprecation")
            URL url = new URL(baseUrl + "/api/empleados");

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
                java.lang.reflect.Type listType = new TypeToken<List<Dempleado>>() {
                }.getType();
                List<Dempleado> empleados = gson.fromJson(response.toString(), listType);

                // ✅ Si no existe modelo, crearlo; si ya existe, limpiar
                DefaultTableModel model = (DefaultTableModel) tablalistadoEmpleado.getModel();
                model.setRowCount(0); // limpiar filas

                // ✅ Si el modelo está vacío (primera vez), definir columnas
                if (model.getColumnCount() == 0) {
                    model.addColumn("ID");
                    model.addColumn("Nombre");
                    model.addColumn("Apellidos");
                    model.addColumn("Tipo documento");
                    model.addColumn("Documento");
                    model.addColumn("Teléfono");
                    model.addColumn("Dirección");
                    model.addColumn("Email");
                    model.addColumn("Usuario");
                    model.addColumn("Contrasena");
                    model.addColumn("Rol");
                    model.addColumn("Estado");
                }

                // ✅ Agregar filas
                for (Dempleado d : empleados) {
                    model.addRow(new Object[]{
                        d.getIdEmpleado(),
                        d.getNombres(),
                        d.getApellidos(),
                        d.getTipodocumento(),
                        d.getDocumento(),
                        d.getTelefono(),
                        d.getDireccion(),
                        d.getEmail(),
                        d.getUsuario(),
                        d.getContrasena(),
                        d.getRol(),
                        d.getEstado()
                    });
                }

                tablalistadoEmpleado.setModel(model);
                ocultar_columnas();

            } else {
                JOptionPane.showMessageDialog(this, "Error al obtener empleados: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar datos de empleados: " + e.getMessage());
        }
    }

    private void mostrarExamenes() {
        try {

            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            @SuppressWarnings("deprecation")
            URL url = new URL(baseUrl + "/api/examen/detallados");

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
                // ✅ Usar GsonProvider
                Gson gson = GsonProvider.getGson();

                java.lang.reflect.Type listType = new TypeToken<List<Dexamen>>() {
                }.getType();
                List<Dexamen> examen = gson.fromJson(response.toString(), listType);

                // ✅ Si no existe modelo, crearlo; si ya existe, limpiar
                DefaultTableModel model = (DefaultTableModel) tablaExamen.getModel();
                model.setRowCount(0); // limpiar filas

                // ✅ Si el modelo está vacío (primera vez), definir columnas
                if (model.getColumnCount() == 0) {
                    model.addColumn("ID Examen");
                    model.addColumn("ID Empleado");
                    model.addColumn("ID Estudio");
                    model.addColumn("ID Paciente");
                    model.addColumn("Id_Empresa");
                    model.addColumn("Consecutivo");
                    model.addColumn("Fecha");
                    model.addColumn("tipo estudio");
                    model.addColumn("Des Estudio");
                    model.addColumn("Diagnostico");
                    model.addColumn("Valor Estudio");
                    model.addColumn("Porcentaje");
                    model.addColumn("Descuento");
                    model.addColumn("Cuota Moderada");
                    model.addColumn("Otros Conceptos");
                    model.addColumn("Valor Concepto");
                    model.addColumn("Valor Total");
                    model.addColumn("Estado");
                    model.addColumn("Nombre Paciente");
                    model.addColumn("Apellido Paciente");
                    model.addColumn("Tipo Identificacion");
                    model.addColumn("Identificacion");
                    model.addColumn("Edad");
                    model.addColumn("Sexo");
                    model.addColumn("Direccion");
                    model.addColumn("Telefono");
                    model.addColumn("Email");
                    model.addColumn("Tipo Estudio");
                    model.addColumn("Descripcion");
                    model.addColumn("Texto Normal");
                    model.addColumn("Nomre Empresa");
                    model.addColumn("Tipo Empresa");
                    model.addColumn("Codigo Tarifa");

                }

                // ✅ Agregar filas
                for (Dexamen e : examen) {
                    model.addRow(new Object[]{
                        e.getIdExamen(),
                        e.getIdEmpleado(),
                        e.getIdEstudio(),
                        e.getIdPaciente(),
                        e.getIdEmpresa(),
                        e.getConsecutivo(),
                        e.getFecha(),
                        e.getTipoEstudioEx(),
                        e.getDesEstudio(),
                        e.getDiagnostico(),
                        e.getValorEstudio(),
                        e.getPorcentaje(),
                        e.getDescuento(),
                        e.getCuotaModerada(),
                        e.getOtroConcepto(),
                        e.getValorConcepto(),
                        e.getValorTotal(),
                        e.getEstado(),
                        e.getNombrePaciente(),
                        e.getApellidoPaciente(),
                        e.getTipoIdentificacion(),
                        e.getIdentificacion(),
                        e.getEdad(),
                        e.getSexo(),
                        e.getDireccion(),
                        e.getTelefono(),
                        e.getEmail(),
                        e.getTipoEstudio(),
                        e.getDescripcion(),
                        e.getTextoNormal(),
                        e.getNombreEmpresa(),
                        e.getTipoEmpresa(),
                        e.getCodTarifa(),});
                }

                tablaExamen.setModel(model);
                // Mostrar total en un JLabel
                int totalRegistros = model.getRowCount();
                lblTotalRegistros.setText("Total registros: " + totalRegistros);

                ocultar_columnasexamen();
                EstadoTablaExamen.aplicarRenderizador(tablaExamen, 17);

            } else {
                JOptionPane.showMessageDialog(this, "Error al obtener examen: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar datos de examen: " + e.getMessage());
        }
    }

    private void mostrarConsultas() {
//        try {
//            DefaultTableModel modelo;
//            Consultas func = new Consultas();
//            modelo = func.Exportar(tablaconsultas);
//
//            tablaconsultas.setModel(modelo);
//            ocultar_columnaConsulta();
//            lblTotalRegistroConsultas.setText("Total Registros " + Integer.toString(func.totalregistros));
//        } catch (Exception e) {
//            JOptionPane.showConfirmDialog(rootPane, e);
//        }
    }

    private void mostrarEmpresas() {
        try {
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            @SuppressWarnings("deprecation")
            URL url = new URL(baseUrl + "/api/empresa");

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
                java.lang.reflect.Type listType = new TypeToken<List<Dempresas>>() {
                }.getType();
                List<Dempresas> empresas = gson.fromJson(response.toString(), listType);

                // ✅ Si no existe modelo, crearlo; si ya existe, limpiar
                DefaultTableModel model = (DefaultTableModel) tablaEmpresas.getModel();
                model.setRowCount(0); // limpiar filas

                // ✅ Si el modelo está vacío (primera vez), definir columnas
                if (model.getColumnCount() == 0) {
                    model.addColumn("ID");
                    model.addColumn("Nombre");
                    model.addColumn("Tipo");
                    model.addColumn("Tarifa");

                }

                // ✅ Agregar filas
                for (Dempresas e : empresas) {
                    model.addRow(new Object[]{
                        e.getIdEmpresa(),
                        e.getNombreEmpresa(),
                        e.getTipoEmpresa(),
                        e.getCodTarifa(),});
                }

                tablaEmpresas.setModel(model);
//                ocultarColumnasEmpresa();

            } else {
                JOptionPane.showMessageDialog(this, "Error al obtener empresas: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar datos de empresas: " + e.getMessage());
        }
    }

    private void mostrarEstudio() {
        try {
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            @SuppressWarnings("deprecation")
            URL url = new URL(baseUrl + "/api/estudio");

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
                java.lang.reflect.Type listType = new TypeToken<List<Destudios>>() {
                }.getType();
                List<Destudios> estudio = gson.fromJson(response.toString(), listType);

                // ✅ Si no existe modelo, crearlo; si ya existe, limpiar
                DefaultTableModel model = (DefaultTableModel) tablaestudio.getModel();
                model.setRowCount(0); // limpiar filas

                // ✅ Si el modelo está vacío (primera vez), definir columnas
                if (model.getColumnCount() == 0) {
                    model.addColumn("ID");
                    model.addColumn("Tipo");
                    model.addColumn("Descripcion");
                    model.addColumn("Texto");
                    model.addColumn("valor");

                }

                // ✅ Agregar filas
                for (Destudios e : estudio) {
                    model.addRow(new Object[]{
                        e.getIdEstudio(),
                        e.getTipoEstudio(),
                        e.getDescripcion(),
                        e.getTextoNormal(),
                        e.getValor(),});
                }

                tablaestudio.setModel(model);
                ocultarColumnasEstudio();

            } else {
                JOptionPane.showMessageDialog(this, "Error al obtener empresas: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar datos de empresas: " + e.getMessage());
        }
    }

    private void mostrarTarifa() {
        try {
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            @SuppressWarnings("deprecation")
            URL url = new URL(baseUrl + "/api/tarifa");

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
                java.lang.reflect.Type listType = new TypeToken<List<Dtarifas>>() {
                }.getType();
                List<Dtarifas> tarifas = gson.fromJson(response.toString(), listType);

                // ✅ Si no existe modelo, crearlo; si ya existe, limpiar
                DefaultTableModel model = (DefaultTableModel) tablatarifas.getModel();
                model.setRowCount(0); // limpiar filas

                // ✅ Si el modelo está vacío (primera vez), definir columnas
                if (model.getColumnCount() == 0) {
                    model.addColumn("ID");
                    model.addColumn("Tipo");
                    model.addColumn("Descripcion");

                }

                // ✅ Agregar filas
                for (Dtarifas e : tarifas) {
                    model.addRow(new Object[]{
                        e.getIdTarifa(),
                        e.getTipoTarifa(),
                        e.getDescripcion(),});
                }

                tablatarifas.setModel(model);

            } else {
                JOptionPane.showMessageDialog(this, "Error al obtener tarifas: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar datos de tarifas: " + e.getMessage());
        }
    }

    private void mostrarTarifa_estudio() {
        try {
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            @SuppressWarnings("deprecation")
            URL url = new URL(baseUrl + "/api/tarifa_estudio");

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
                java.lang.reflect.Type listType = new TypeToken<List<DtarifaEstudio>>() {
                }.getType();
                List<DtarifaEstudio> estudio = gson.fromJson(response.toString(), listType);

                // ✅ Si no existe modelo, crearlo; si ya existe, limpiar
                DefaultTableModel model = (DefaultTableModel) tablatarifas_estudio.getModel();
                model.setRowCount(0); // limpiar filas

                // ✅ Si el modelo está vacío (primera vez), definir columnas
                if (model.getColumnCount() == 0) {
                    model.addColumn("ID");
                    model.addColumn("Tipo Estudio");
                    model.addColumn("Descripcion");
                    model.addColumn("Tipo Tarifa");
                    model.addColumn("valor");

                }

                // ✅ Agregar filas
                for (DtarifaEstudio e : estudio) {
                    model.addRow(new Object[]{
                        e.getIdTarifaEstudio(),
                        e.getTipoEstudio(),
                        e.getDesEstudio(),
                        e.getTipoTarifa(),
                        e.getValor(),});
                }

                tablatarifas_estudio.setModel(model);

            } else {
                JOptionPane.showMessageDialog(this, "Error al obtener tarifa estudio: " + con.getResponseCode());
            }

        } catch (JsonSyntaxException | HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar datos de empresas: " + e.getMessage());
        }
    }

    private void configurarTabla() {
        Estilo_tablas.configurarTabla(tablalistadoEmpleado);
        Estilo_tablas.configurarTabla(tablaExamen);
        Estilo_tablas.configurarTabla(tablaestudio);
        Estilo_tablas.configurarTabla(tablaEmpresas);
        Estilo_tablas.configurarTabla(tablatarifas);
        Estilo_tablas.configurarTabla(tablaconsultas);
        Estilo_tablas.configurarTabla(tablatarifas_estudio);
        Estilo_tablas.configurarTabla(tablaconsultasEmpresa);

    }

    void ocultar_columnas() {
        int[] columnasOcultas = {0};
        Estilo_tablas.ocultarColumnas(tablalistadoEmpleado, columnasOcultas);

    }

    void ocultarColumnasEmpresa() {
        int[] columnasOcultas = {0};
        Estilo_tablas.ocultarColumnas(tablaEmpresas, columnasOcultas);

    }

    void ocultarColumnasEstudio() {
        int[] columnasOcultas = {0};
        Estilo_tablas.ocultarColumnas(tablaestudio, columnasOcultas);

    }

    void ocultar_columnasexamen() {
        int[] columnasOcultas = {0, 1, 2, 3, 4, 10, 11, 12, 13, 14, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32};
        Estilo_tablas.ocultarColumnas(tablaExamen, columnasOcultas);

    }

    void ocultar_columnaConsulta() {
        int[] columnasOcultas = {1, 3, 4};
        Estilo_tablas.ocultarColumnas(tablaconsultas, columnasOcultas);

        tablaconsultas.getColumnModel().getColumn(11).setPreferredWidth(80);  // ID
        tablaconsultas.getColumnModel().getColumn(12).setPreferredWidth(80); // Nombre
        tablaconsultas.getColumnModel().getColumn(13).setPreferredWidth(80); // Dirección
        tablaconsultas.getColumnModel().getColumn(14).setPreferredWidth(80); // Dirección
        tablaconsultas.getColumnModel().getColumn(16).setPreferredWidth(80); // Dirección
        tablaconsultas.getColumnModel().getColumn(17).setPreferredWidth(80); // Dirección

    }

    private void AutoCompleteDecoreitor() {
        if (cajaBuscar != null) {
            // Lista de autocompletado para `txtcliente`
            List<String> paceiente = obtenerListaPaciente(); // Método que obtiene los nombres y apellidos
            AutoCompleteDecorator.decorate(cajaBuscar, paceiente, false);
        }
    }

    public List<String> obtenerListaPaciente() {
        try {
            String baseUrl = ConfiguradorApi.getInstance().getApiBaseUrl();
            @SuppressWarnings("deprecation")
            URL url = new URL(baseUrl + "/api/paciente/nombres"); // ← ¡Asegúrate que este endpoint exista!

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            int responseCode = conn.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                StringBuilder response;
                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream(), "utf-8"))) {
                    response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                }

                // 👇 Usa GSON para parsear directamente una List<String>
                Gson gson = new Gson();
                java.lang.reflect.Type type = new TypeToken<List<String>>() {
                }.getType();
                List<String> pacientes = gson.fromJson(response.toString(), type);

                // Si es null, devolvemos lista vacía
                return pacientes != null ? pacientes : List.of();

            } else {
                JOptionPane.showMessageDialog(null,
                        "Error al conectar con la API. Código: " + responseCode,
                        "Error de Conexión", JOptionPane.ERROR_MESSAGE);
                return List.of(); // Devuelve lista vacía
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    """
                    No se pudo conectar con el servidor.
                    Aseg\u00farate de que Spring Boot est\u00e9 corriendo.
                    
                    Error: """ + e.getMessage(),
                    "Error de Red", JOptionPane.ERROR_MESSAGE);
            return List.of(); // Devuelve lista vacía
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel17 = new javax.swing.JPanel();
        estilo_Pestañas = new consultorio.Diseño.Estilo_Pestañas();
        Examenes = new javax.swing.JPanel();
        Panel_Estudio = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        cbo_tipo_estudio = new javax.swing.JComboBox<>();
        cbo_nombre_estudio = new javax.swing.JComboBox<>();
        ayuda = new javax.swing.JLabel();
        TxtvalorEStudio = new javax.swing.JTextField();
        txtid_estudio = new javax.swing.JTextField();
        jLabel73 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        cajaBuscar = new javax.swing.JTextField();
        txtedad = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cbosexo = new javax.swing.JComboBox<>();
        cbotipodocumento = new javax.swing.JComboBox<>();
        txtdocumento = new javax.swing.JTextField();
        txtdireccion = new javax.swing.JTextField();
        txttelefono = new javax.swing.JTextField();
        txtemail = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        txtapellido = new javax.swing.JTextField();
        jLabel70 = new javax.swing.JLabel();
        btneditar = new javax.swing.JButton();
        txtnombre = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        cboTiempo = new javax.swing.JComboBox<>();
        jPanel13 = new javax.swing.JPanel();
        txt_valor_estudio = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        txtdescuento = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        txtcuota_moderada = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txtvalor_concepto = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        txtotro_concepto = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        txtporcentage = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        txtvalor_total = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        lblestado = new javax.swing.JLabel();
        lblAcceso = new javax.swing.JLabel();
        lblnombre = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        txtConsecutivo_pa = new javax.swing.JTextField();
        txtfecha = new javax.swing.JTextField();
        jPanel10 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txttipo_empresa_pa = new javax.swing.JTextField();
        txttarifa_empresa_pa = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        cbocodigo_empresa = new javax.swing.JComboBox<>();
        cboNombre_Empresas = new javax.swing.JComboBox<>();
        jLabel37 = new javax.swing.JLabel();
        txtid_examen = new javax.swing.JTextField();
        txtidpacientes = new javax.swing.JTextField();
        lblid_empleado = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        cboestado = new javax.swing.JComboBox<>();
        btnActualizar = new javax.swing.JButton();
        btnGuardarExamen = new BotonRedondo("Guardar");
        btnEditar = new BotonRedondo("Editar");
        btnCorreo = new BotonRedondo("Enviar");
        btnexportarPDF = new BotonRedondo("PDF");
        jPanel4 = new javax.swing.JPanel();
        jScrollPane9 = new javax.swing.JScrollPane();
        txtDIA = new javax.swing.JTextArea();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaExamen = new javax.swing.JTable();
        jLabel26 = new javax.swing.JLabel();
        txtbuscarPacientes = new javax.swing.JTextField();
        jLabel43 = new javax.swing.JLabel();
        lblTotalRegistros = new javax.swing.JLabel();
        btnEliminarEstudio2 = new javax.swing.JButton();
        btnActualizar1 = new javax.swing.JButton();
        PanelEstudio = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        txtidestudio = new javax.swing.JTextField();
        cbotipo_estudio = new javax.swing.JComboBox<>();
        jLabel30 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        txtObservacion = new javax.swing.JTextArea();
        jLabel34 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        txtValor_Estudio = new javax.swing.JTextField();
        jScrollPane7 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        jScrollPane5 = new javax.swing.JScrollPane();
        tablaestudio = new javax.swing.JTable();
        btnguardarEstudio = new BotonRedondo("Guardar");
        jButton7 = new BotonRedondo("Editar");
        btnEliminarEstudio = new BotonRedondo("Eliminar");
        jLabel39 = new javax.swing.JLabel();
        txtBuscarEstudio = new javax.swing.JTextField();
        btnEliminarEstudio1 = new BotonRedondo("Eliminar");
        jLabel51 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        txtid_empresas = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        txtnombre_empresas = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        cbotipo_empresas = new javax.swing.JComboBox<>();
        cbocod_tarifa = new javax.swing.JComboBox<>();
        jPanel23 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tablaEmpresas = new javax.swing.JTable();
        btnGuardarEmp = new BotonRedondo("Guardar");
        btnEditarEmp = new BotonRedondo("Editar");
        btnEliminarEmepresa =  new BotonRedondo("Eliminar");
        jButton6 =  new BotonRedondo("Nuevo");
        jLabel4 = new javax.swing.JLabel();
        txtBuscarEmpresa = new javax.swing.JTextField();
        lblTotalRegistroEmpresas = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel26 = new javax.swing.JPanel();
        jScrollPane13 = new javax.swing.JScrollPane();
        tablaconsultasEmpresa = new javax.swing.JTable();
        jLabel64 = new javax.swing.JLabel();
        txtFechaInicial =  new CampoFecha();
        jLabel65 = new javax.swing.JLabel();
        txtFechaFinal = new CampoFecha();
        ;
        btnExporteExcel2 = new BotonRedondo("Exportar");
        lblTotalRegistroConsultas1 = new javax.swing.JLabel();
        jLabel71 = new javax.swing.JLabel();
        jLabel72 = new javax.swing.JLabel();
        cbo_nombre_Empresa_Consulta = new javax.swing.JComboBox<>();
        cbo_Tipo_Estudio_Consula = new javax.swing.JComboBox<>();
        jButton1 = new BotonRedondo("Consultar");
        jPanel19 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jScrollPane10 = new javax.swing.JScrollPane();
        tablaconsultas = new javax.swing.JTable();
        jLabel41 = new javax.swing.JLabel();
        txt1parametro = new javax.swing.JTextField();
        jLabel40 = new javax.swing.JLabel();
        txt2parametro = new javax.swing.JTextField();
        btnexportarPDF1 = new BotonRedondo("Exportar");
        btnExporteExcel1 = new BotonRedondo("Exportar");
        jLabel63 = new javax.swing.JLabel();
        lblTotalRegistroConsultas = new javax.swing.JLabel();
        PanelAvanzado = new javax.swing.JPanel();
        estilo_Pestañas2 = new consultorio.Diseño.Estilo_Pestañas();
        jPanel2 = new javax.swing.JPanel();
        btnGuardar = new BotonRedondo("Guardar");
        jScrollPane2 = new javax.swing.JScrollPane();
        tablalistadoEmpleado = new javax.swing.JTable();
        btnNuevo = new BotonRedondo("Nuevo");
        jLabel54 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnEliminar = new BotonRedondo("Eliminar");
        lbltotalregistro = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel55 = new javax.swing.JLabel();
        txtnombres = new javax.swing.JTextField();
        txtapellidos = new javax.swing.JTextField();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        cbotipo_documento = new javax.swing.JComboBox<>();
        txt_documento = new javax.swing.JTextField();
        jLabel58 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        txtdireccion_empleado = new javax.swing.JTextField();
        txttelefono_empleado = new javax.swing.JTextField();
        jLabel60 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        txtemail_empleado = new javax.swing.JTextField();
        cboestado_empleado = new javax.swing.JComboBox();
        jLabel69 = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        txtid_empleado = new javax.swing.JTextField();
        txtlogin_empleado = new javax.swing.JTextField();
        txtpassword_empleado = new javax.swing.JPasswordField();
        jLabel67 = new javax.swing.JLabel();
        jLabel66 = new javax.swing.JLabel();
        cboacceso_empleado = new javax.swing.JComboBox();
        jLabel52 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        txtDescripcion_Tarifa = new javax.swing.JTextField();
        jLabel42 = new javax.swing.JLabel();
        txtTipo_Tarifa = new javax.swing.JTextField();
        txtid_tarifas = new javax.swing.JTextField();
        btnguardarTarifa = new BotonRedondo("Guardar");
        jButton9 = new BotonRedondo("Editar");
        btnEliminarTarifa = new BotonRedondo("Eliminar");
        btnEliminarEstudio5 = new BotonRedondo("Eliminar");
        jPanel22 = new javax.swing.JPanel();
        jScrollPane11 = new javax.swing.JScrollPane();
        tablatarifas = new javax.swing.JTable();
        lblTotalRegistroTarifa = new javax.swing.JLabel();
        txtBuscarTarifa = new javax.swing.JTextField();
        jLabel49 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jPanel24 = new javax.swing.JPanel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        txtid_tarifas_estudio = new javax.swing.JTextField();
        jLabel47 = new javax.swing.JLabel();
        cboTipo_Tarifa_Estudio = new javax.swing.JComboBox<>();
        cboTipo_Tarifa = new javax.swing.JComboBox<>();
        jLabel48 = new javax.swing.JLabel();
        txtValor = new javax.swing.JTextField();
        btnguardarTarifa_estudio = new BotonRedondo("Guardar");
        jButton10 = new BotonRedondo("Editar");
        btnEliminarTarifa_estudio = new BotonRedondo("Eliminar");
        Nuevo = new BotonRedondo("Eliminar");
        cbo_nombre_estudio1 = new javax.swing.JComboBox<>();
        jPanel25 = new javax.swing.JPanel();
        jScrollPane12 = new javax.swing.JScrollPane();
        tablatarifas_estudio = new javax.swing.JTable();
        lblTotalRegistroTarifa_Estudio = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        txtBuscarTarifa_estdio = new javax.swing.JTextField();
        jLabel62 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        estilo_Pestañas.setBackground(new java.awt.Color(50, 153, 255));

        Examenes.setBackground(new java.awt.Color(204, 204, 204));
        Examenes.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 204, 255), 3, true));
        Examenes.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N

        Panel_Estudio.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "ESTUDIO", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N
        Panel_Estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N

        jLabel16.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel16.setText("NOMBRE:");

        jLabel17.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel17.setText("TIPO:");

        cbo_tipo_estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbo_tipo_estudio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbo_nombre_estudio.setEditable(true);
        cbo_nombre_estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbo_nombre_estudio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbo_nombre_estudio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_nombre_estudioActionPerformed(evt);
            }
        });
        cbo_nombre_estudio.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cbo_nombre_estudioKeyPressed(evt);
            }
        });

        ayuda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        ayuda.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ayudaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ayudaMouseExited(evt);
            }
        });

        TxtvalorEStudio.setText("jTextField1");

        jLabel73.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel73.setText("ID ESTUDIO");

        javax.swing.GroupLayout Panel_EstudioLayout = new javax.swing.GroupLayout(Panel_Estudio);
        Panel_Estudio.setLayout(Panel_EstudioLayout);
        Panel_EstudioLayout.setHorizontalGroup(
            Panel_EstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_EstudioLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Panel_EstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel17)
                    .addComponent(jLabel16))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Panel_EstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(Panel_EstudioLayout.createSequentialGroup()
                        .addComponent(cbo_nombre_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ayuda))
                    .addComponent(TxtvalorEStudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(Panel_EstudioLayout.createSequentialGroup()
                        .addComponent(cbo_tipo_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel73)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtid_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        Panel_EstudioLayout.setVerticalGroup(
            Panel_EstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_EstudioLayout.createSequentialGroup()
                .addGroup(Panel_EstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(Panel_EstudioLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(Panel_EstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel17)
                            .addComponent(cbo_tipo_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel73)
                            .addComponent(txtid_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(Panel_EstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel16)
                            .addComponent(cbo_nombre_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Panel_EstudioLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(ayuda)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TxtvalorEStudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel12.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "PACIENTE", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N
        jPanel12.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel3.setText("NOMBRE:");

        cajaBuscar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cajaBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cajaBuscarActionPerformed(evt);
            }
        });
        cajaBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cajaBuscarKeyPressed(evt);
            }
        });

        txtedad.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtedad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtedadActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel9.setText("SEXO:");

        cbosexo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbosexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Masculino", "Femenino", "No definido" }));

        cbotipodocumento.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbotipodocumento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Tarjeta de identidad", "Cedula de ciudadania", "Cedula extrangeria ", "Pasaporte", " " }));
        cbotipodocumento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbotipodocumentoActionPerformed(evt);
            }
        });

        txtdocumento.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtdocumento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdocumentoActionPerformed(evt);
            }
        });

        txtdireccion.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtdireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdireccionActionPerformed(evt);
            }
        });

        txttelefono.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txttelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttelefonoActionPerformed(evt);
            }
        });

        txtemail.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtemail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtemailActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel5.setText("EDAD:");

        jLabel7.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel7.setText("N° DOCU");

        jLabel8.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel8.setText("DIRECCIÓN");

        jLabel6.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel6.setText("TIPO DOCU:");

        jLabel10.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel10.setText("TELEFONO:");

        jLabel11.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel11.setText("EMAIL:");

        jLabel35.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel35.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel35MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel35MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel35MouseExited(evt);
            }
        });

        jLabel36.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel36.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel36MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel36MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel36MouseExited(evt);
            }
        });

        txtapellido.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtapellido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtapellidoActionPerformed(evt);
            }
        });

        jLabel70.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel70.setText("APELLIDOS:");

        btneditar.setBackground(new java.awt.Color(153, 204, 255));
        btneditar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btneditar.setText("Ver Lista");
        btneditar.setFocusable(false);
        btneditar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btneditar.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btneditar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btneditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneditarActionPerformed(evt);
            }
        });

        txtnombre.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtnombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombreActionPerformed(evt);
            }
        });
        txtnombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtnombreKeyPressed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel12.setText("BUSCAR:");

        cboTiempo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cboTiempo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "AÑOS", "MESES", "DIAS" }));

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addComponent(txtnombre)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel70)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtapellido, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addComponent(txttelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btneditar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addComponent(txtedad, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cboTiempo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbosexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtdireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel12Layout.createSequentialGroup()
                                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtdocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbotipodocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel35))
                            .addGroup(jPanel12Layout.createSequentialGroup()
                                .addComponent(cajaBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel36))
                            .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel36)
                    .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cajaBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel12)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtapellido, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel70)
                    .addComponent(jLabel3)
                    .addComponent(txtnombre, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtedad, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(cbosexo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTiempo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbotipodocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtdocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel35))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtdireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txttelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel10))
                    .addComponent(btneditar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel13.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "VALORES", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        txt_valor_estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txt_valor_estudio.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        txt_valor_estudio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_valor_estudioActionPerformed(evt);
            }
        });

        jLabel19.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel19.setText("VALOR ESTUDIO:");

        txtdescuento.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtdescuento.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        txtdescuento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdescuentoActionPerformed(evt);
            }
        });
        txtdescuento.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtdescuentoKeyPressed(evt);
            }
        });

        jLabel20.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel20.setText("DESCUENTO:");

        txtcuota_moderada.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtcuota_moderada.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        txtcuota_moderada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcuota_moderadaActionPerformed(evt);
            }
        });
        txtcuota_moderada.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtcuota_moderadaKeyPressed(evt);
            }
        });

        jLabel21.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel21.setText("%:");

        txtvalor_concepto.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtvalor_concepto.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        txtvalor_concepto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtvalor_conceptoActionPerformed(evt);
            }
        });

        jLabel22.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel22.setText("CUOTA MODERADA:");

        txtotro_concepto.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtotro_concepto.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        txtotro_concepto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtotro_conceptoActionPerformed(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel23.setText("VALOR CONCEPTO:");

        txtporcentage.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtporcentage.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        txtporcentage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtporcentageActionPerformed(evt);
            }
        });
        txtporcentage.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtporcentageKeyPressed(evt);
            }
        });

        jLabel24.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel24.setText("OTRO CONCEPTO:");

        jLabel25.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel25.setText("VALOR TOTAL:");

        txtvalor_total.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtvalor_total.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        txtvalor_total.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtvalor_totalActionPerformed(evt);
            }
        });
        txtvalor_total.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtvalor_totalKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel19)
                                .addComponent(jLabel20))
                            .addComponent(jLabel22, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel25, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel24, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel23, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(txtvalor_total, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtcuota_moderada)
                            .addComponent(txt_valor_estudio)
                            .addGroup(jPanel13Layout.createSequentialGroup()
                                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtotro_concepto, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtvalor_concepto, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel13Layout.createSequentialGroup()
                                        .addComponent(txtporcentage, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel21)))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(txtdescuento, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(298, 298, 298))))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_valor_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel19))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtdescuento, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20)
                    .addComponent(jLabel21)
                    .addComponent(txtporcentage, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtcuota_moderada, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtvalor_concepto, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtotro_concepto, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtvalor_total, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel25)))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "DATOS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        lblestado.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblestado.setText("estado:");

        lblAcceso.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblAcceso.setText("Acceso:");

        lblnombre.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblnombre.setText("nombre:");

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel1.setText("FECHA:");

        jLabel18.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel18.setText("CONSECUTIVO:");

        txtConsecutivo_pa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtConsecutivo_pa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtConsecutivo_paActionPerformed(evt);
            }
        });

        txtfecha.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtfecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtfechaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblnombre, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblAcceso, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblestado, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtfecha, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtConsecutivo_pa, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblnombre)
                    .addComponent(lblAcceso)
                    .addComponent(lblestado))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtfecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(txtConsecutivo_pa, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "EMPRESA", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel2.setText("NOMBRE:");

        jLabel13.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel13.setText("CODIGO:");

        jLabel14.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel14.setText("TIPO:");

        txttipo_empresa_pa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txttipo_empresa_pa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttipo_empresa_paActionPerformed(evt);
            }
        });

        txttarifa_empresa_pa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txttarifa_empresa_pa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttarifa_empresa_paActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel15.setText("TARIFA:");

        cbocodigo_empresa.setEditable(true);
        cbocodigo_empresa.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        cbocodigo_empresa.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        cbocodigo_empresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbocodigo_empresaActionPerformed(evt);
            }
        });

        cboNombre_Empresas.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cboNombre_Empresas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboNombre_Empresas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cboNombre_EmpresasMouseClicked(evt);
            }
        });
        cboNombre_Empresas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboNombre_EmpresasActionPerformed(evt);
            }
        });

        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel37.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel37MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel37MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel37MouseExited(evt);
            }
        });

        lblid_empleado.setText("lblIdempleado");

        jLabel27.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel27.setText("ESTADO:");

        cboestado.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cboestado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECCIONE", "DIAGNOSTICADO", "PENDIENTE", "PROCESADO" }));

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel27, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel14, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(cboNombre_Empresas, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel37))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(cbocodigo_empresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtid_examen, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46)
                        .addComponent(txtidpacientes, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txttipo_empresa_pa, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE)
                            .addComponent(txttarifa_empresa_pa, javax.swing.GroupLayout.Alignment.LEADING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblid_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(cboestado, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(cbocodigo_empresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtid_examen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtidpacientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cboNombre_Empresas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel2))
                    .addComponent(jLabel37))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(txttipo_empresa_pa, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttarifa_empresa_pa, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(lblid_empleado))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboestado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel27))
                .addGap(124, 124, 124))
        );

        btnActualizar.setBackground(new java.awt.Color(102, 255, 153));
        btnActualizar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnActualizar.setFocusable(false);
        btnActualizar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnActualizar.setLabel("Actualizar");
        btnActualizar.setOpaque(true);
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnGuardarExamen.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnGuardarExamen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/guardar-datos.png"))); // NOI18N
        btnGuardarExamen.setText("Guardar");
        btnGuardarExamen.setFocusable(false);
        btnGuardarExamen.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnGuardarExamen.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnGuardarExamen.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnGuardarExamen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarExamenActionPerformed(evt);
            }
        });

        btnEditar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/usuario (1).png"))); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setFocusable(false);
        btnEditar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnEditar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnCorreo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnCorreo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/enviar-datos.png"))); // NOI18N
        btnCorreo.setText("Enviar");
        btnCorreo.setFocusable(false);
        btnCorreo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnCorreo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnCorreo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);

        btnexportarPDF.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnexportarPDF.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pdf.png"))); // NOI18N
        btnexportarPDF.setText("Exportar");
        btnexportarPDF.setToolTipText("Exportar");
        btnexportarPDF.setFocusable(false);
        btnexportarPDF.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnexportarPDF.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnexportarPDF.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnexportarPDF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnexportarPDFActionPerformed(evt);
            }
        });

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "DIAGNOSTICO", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        txtDIA.setColumns(20);
        txtDIA.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtDIA.setRows(5);
        jScrollPane9.setViewportView(txtDIA);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane9)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane9)
        );

        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "TABLA DE REGISTROS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N
        jPanel8.setFocusable(false);

        tablaExamen.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 255), 3));
        tablaExamen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID EXAMEN", "ID EMPLEADO", "ID ESTUDIO", "ID PACIENTE", "ID EMPRESA", "CONSECUTIVO", "FECHA", "TIPO ESTUDIO", "NOMBRE ESTUDIO", "DIAGNOSTICO", "VALOR ESTUDIO", "PORCENTAJE", "DESCUENTO", "CUOTA MODERADA", "OTRO CONCEPTO", "VALOR CONCEPTO", "VALOR TOTAL", "ESTADO", "NOMBRE ", "APELLIDO", "TiPO IDENTIFICACION", "IDENTIFICACION", "EDAD", "SEXO", "DIRECCION", "TELEFONO", "EMAIL", "TiPO ESTUDIO", "DESCRIPCION", "TEXTO NORMAL", "NOMBRE EMPRESA", "TIPO EMPRESA", "COD TARIFA"
            }
        ));
        tablaExamen.setFocusable(false);
        tablaExamen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaExamenMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tablaExamenMouseReleased(evt);
            }
        });
        jScrollPane3.setViewportView(tablaExamen);

        jLabel26.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel26.setText("Buscar ");

        txtbuscarPacientes.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtbuscarPacientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtbuscarPacientesActionPerformed(evt);
            }
        });
        txtbuscarPacientes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtbuscarPacientesKeyPressed(evt);
            }
        });

        jLabel43.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel43.setFocusable(false);
        jLabel43.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel43MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel43MouseExited(evt);
            }
        });

        lblTotalRegistros.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblTotalRegistros.setText("Total Registos");

        btnEliminarEstudio2.setBackground(new java.awt.Color(153, 204, 255));
        btnEliminarEstudio2.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEliminarEstudio2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/basura.png"))); // NOI18N
        btnEliminarEstudio2.setText("Eliminar");
        btnEliminarEstudio2.setFocusable(false);
        btnEliminarEstudio2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnEliminarEstudio2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEstudio2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel26)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtbuscarPacientes, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel43)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEliminarEstudio2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addComponent(lblTotalRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel26)
                            .addComponent(txtbuscarPacientes, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel43)))
                    .addComponent(btnEliminarEstudio2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalRegistros))
        );

        btnActualizar1.setBackground(new java.awt.Color(102, 255, 153));
        btnActualizar1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnActualizar1.setText("Limpiar");
        btnActualizar1.setFocusable(false);
        btnActualizar1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnActualizar1.setOpaque(true);
        btnActualizar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizar1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout ExamenesLayout = new javax.swing.GroupLayout(Examenes);
        Examenes.setLayout(ExamenesLayout);
        ExamenesLayout.setHorizontalGroup(
            ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ExamenesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, 413, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 413, Short.MAX_VALUE)
                    .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ExamenesLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(Panel_Estudio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(6, 6, 6))
                    .addGroup(ExamenesLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ExamenesLayout.createSequentialGroup()
                        .addComponent(btnGuardarExamen)
                        .addGap(6, 6, 6)
                        .addComponent(btnEditar)
                        .addGap(6, 6, 6)
                        .addComponent(btnCorreo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnexportarPDF)
                        .addGap(18, 18, 18)
                        .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnActualizar1, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, 0))
        );
        ExamenesLayout.setVerticalGroup(
            ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ExamenesLayout.createSequentialGroup()
                .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ExamenesLayout.createSequentialGroup()
                        .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Panel_Estudio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(ExamenesLayout.createSequentialGroup()
                        .addGroup(ExamenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnGuardarExamen)
                            .addComponent(btnEditar)
                            .addComponent(btnCorreo)
                            .addComponent(btnexportarPDF)
                            .addGroup(ExamenesLayout.createSequentialGroup()
                                .addComponent(btnActualizar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnActualizar1)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );

        estilo_Pestañas.addTab("EXAMENES", Examenes);

        PanelEstudio.setBackground(new java.awt.Color(204, 204, 204));

        jPanel16.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "CREAR ESTUDIO", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        txtidestudio.setText("IDStudio");

        cbotipo_estudio.setEditable(true);
        cbotipo_estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbotipo_estudio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECCIONAR", "RADIOGRAFIA", "MAMOGRAFIA", "RESONANCIA MAGNETICA", "TOMOGRAFIA", "ULTRASONIDO", "ESTUDIOS CONTRATADOS", "INTERVENCIONISMO RADIOLOGICO" }));

        jLabel30.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel30.setText("TIPO ESTUDIO:");

        jLabel33.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel33.setText("DESCRIPCION:");

        txtObservacion.setColumns(20);
        txtObservacion.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtObservacion.setRows(5);
        jScrollPane6.setViewportView(txtObservacion);

        jLabel34.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel34.setText("DIAGNOSTICO");

        jLabel38.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel38.setText("VALOR:");

        txtValor_Estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N

        txtDescripcion.setColumns(20);
        txtDescripcion.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtDescripcion.setRows(5);
        jScrollPane7.setViewportView(txtDescripcion);

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtidestudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel16Layout.createSequentialGroup()
                                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel33)
                                            .addComponent(jLabel30))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbotipo_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel38)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtValor_Estudio, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel34))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jScrollPane7)))
                        .addGap(0, 37, Short.MAX_VALUE))
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(txtidestudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel30)
                    .addComponent(cbotipo_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel38)
                    .addComponent(txtValor_Estudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addComponent(jLabel33)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel34)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane6)
                .addContainerGap())
        );

        tablaestudio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 255), 3));
        tablaestudio.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Title 1", "TIPO ESTUDIO", "DESCRIPCION", "TEXTO", "VALOR"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tablaestudio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaestudioMouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(tablaestudio);

        btnguardarEstudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnguardarEstudio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/guardar-datos.png"))); // NOI18N
        btnguardarEstudio.setText("Guardar");
        btnguardarEstudio.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnguardarEstudio.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnguardarEstudio.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnguardarEstudio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnguardarEstudioActionPerformed(evt);
            }
        });

        jButton7.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/usuario (1).png"))); // NOI18N
        jButton7.setText("Editar");
        jButton7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton7.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jButton7.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        btnEliminarEstudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEliminarEstudio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/basura.png"))); // NOI18N
        btnEliminarEstudio.setText("Eliminar");
        btnEliminarEstudio.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEliminarEstudio.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnEliminarEstudio.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEliminarEstudio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEstudioActionPerformed(evt);
            }
        });

        jLabel39.setText("Buscar:");

        btnEliminarEstudio1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEliminarEstudio1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/nuevo.png"))); // NOI18N
        btnEliminarEstudio1.setText("Nuevo");
        btnEliminarEstudio1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEliminarEstudio1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnEliminarEstudio1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEliminarEstudio1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEstudio1ActionPerformed(evt);
            }
        });

        jLabel51.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel51.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel51MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel51MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel51MouseExited(evt);
            }
        });

        javax.swing.GroupLayout PanelEstudioLayout = new javax.swing.GroupLayout(PanelEstudio);
        PanelEstudio.setLayout(PanelEstudioLayout);
        PanelEstudioLayout.setHorizontalGroup(
            PanelEstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelEstudioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelEstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelEstudioLayout.createSequentialGroup()
                        .addComponent(btnguardarEstudio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminarEstudio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminarEstudio1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel39)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtBuscarEstudio, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel51)
                        .addGap(0, 133, Short.MAX_VALUE))
                    .addComponent(jScrollPane5)))
        );
        PanelEstudioLayout.setVerticalGroup(
            PanelEstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelEstudioLayout.createSequentialGroup()
                .addGroup(PanelEstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelEstudioLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(PanelEstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnguardarEstudio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnEliminarEstudio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelEstudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel39)
                                .addComponent(txtBuscarEstudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnEliminarEstudio1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel51, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 561, Short.MAX_VALUE))
                    .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        estilo_Pestañas.addTab("TIPOS DE ESTUDIO", PanelEstudio);

        jPanel6.setBackground(new java.awt.Color(204, 204, 204));
        jPanel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 204, 255), 3));

        jPanel15.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "CREAR  EMPRESAS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        txtid_empresas.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtid_empresas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtid_empresasActionPerformed(evt);
            }
        });

        jLabel28.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel28.setText("NOMBRE:");

        txtnombre_empresas.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtnombre_empresas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombre_empresasActionPerformed(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel29.setText("TIPO:");

        jLabel32.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel32.setText(" TARIFA:");

        cbotipo_empresas.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbotipo_empresas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECCIONAR", "E.P.S", "I.P.S", "OTRA ENTIDAD" }));
        cbotipo_empresas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbotipo_empresasActionPerformed(evt);
            }
        });

        cbocod_tarifa.setEditable(true);
        cbocod_tarifa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbocod_tarifa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap(95, Short.MAX_VALUE)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtnombre_empresas, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtid_empresas, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel32)
                            .addComponent(jLabel29))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cbotipo_empresas, 0, 216, Short.MAX_VALUE)
                            .addComponent(cbocod_tarifa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(76, 76, 76)))
                .addContainerGap(96, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(txtid_empresas, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtnombre_empresas, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel28))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel29)
                    .addComponent(cbotipo_empresas, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel32)
                    .addComponent(cbocod_tarifa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel23.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "LISTA EMPRESAS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        tablaEmpresas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 153, 255), 3));
        tablaEmpresas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "NOMBRE", "TIPO EMPRESA", "TARIFA"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tablaEmpresas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaEmpresasMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tablaEmpresas);

        btnGuardarEmp.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnGuardarEmp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/guardar-datos.png"))); // NOI18N
        btnGuardarEmp.setText("Guardar");
        btnGuardarEmp.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnGuardarEmp.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnGuardarEmp.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnGuardarEmp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarEmpActionPerformed(evt);
            }
        });

        btnEditarEmp.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEditarEmp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/usuario (1).png"))); // NOI18N
        btnEditarEmp.setText("Editar");
        btnEditarEmp.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditarEmp.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnEditarEmp.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEditarEmp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarEmpActionPerformed(evt);
            }
        });

        btnEliminarEmepresa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEliminarEmepresa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/basura.png"))); // NOI18N
        btnEliminarEmepresa.setText("Eliminar");
        btnEliminarEmepresa.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEliminarEmepresa.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnEliminarEmepresa.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEliminarEmepresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEmepresaActionPerformed(evt);
            }
        });

        jButton6.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/nuevo.png"))); // NOI18N
        jButton6.setText("Nuevo");
        jButton6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton6.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jButton6.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel4.setText("Buscar:");

        lblTotalRegistroEmpresas.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblTotalRegistroEmpresas.setText("Total registroas:");

        jLabel44.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel44.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel44MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel44MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel44MouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel23Layout = new javax.swing.GroupLayout(jPanel23);
        jPanel23.setLayout(jPanel23Layout);
        jPanel23Layout.setHorizontalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel23Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel23Layout.createSequentialGroup()
                        .addComponent(jScrollPane4)
                        .addGap(16, 16, 16))
                    .addGroup(jPanel23Layout.createSequentialGroup()
                        .addGroup(jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel23Layout.createSequentialGroup()
                                .addComponent(btnGuardarEmp)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEditarEmp)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEliminarEmepresa)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtBuscarEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel44))
                            .addComponent(lblTotalRegistroEmpresas, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(94, Short.MAX_VALUE))))
        );
        jPanel23Layout.setVerticalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel23Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEliminarEmepresa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEditarEmp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGuardarEmp))
                    .addGroup(jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel4)
                        .addComponent(txtBuscarEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel44))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 515, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(lblTotalRegistroEmpresas))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        estilo_Pestañas.addTab("EMPRESAS", jPanel6);

        jPanel26.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "CONSULTAS * EMPRESA", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        tablaconsultasEmpresa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 255), 3));
        tablaconsultasEmpresa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "FECHA", "NOMBRE", "DSCRIPCION", "EMPRESA", "TIPO ESTUDIO", "VALOR ESTUDIO", "PORCENTAJE", "DESCUENTO", "CUOTA MODERADA", "OTROS CONCEPTO", "VALOR CONCEPTO", "VALOR TOTAL"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane13.setViewportView(tablaconsultasEmpresa);

        jLabel64.setText("FECHA INICAL:");

        txtFechaInicial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFechaInicialActionPerformed(evt);
            }
        });

        jLabel65.setText("FECHA FINAL:");

        btnExporteExcel2.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnExporteExcel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/Excel.png"))); // NOI18N
        btnExporteExcel2.setText("Exportar");
        btnExporteExcel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnExporteExcel2.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnExporteExcel2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnExporteExcel2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExporteExcel2ActionPerformed(evt);
            }
        });

        lblTotalRegistroConsultas1.setText("TOTAL REGISTROS:");

        jLabel71.setText("NOMBRE EMPRESA:");

        jLabel72.setText("TIPO ESTUDIO:");

        cbo_nombre_Empresa_Consulta.setEditable(true);
        cbo_nombre_Empresa_Consulta.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbo_nombre_Empresa_Consulta.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbo_nombre_Empresa_Consulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_nombre_Empresa_ConsultaActionPerformed(evt);
            }
        });
        cbo_nombre_Empresa_Consulta.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cbo_nombre_Empresa_ConsultaKeyPressed(evt);
            }
        });

        cbo_Tipo_Estudio_Consula.setEditable(true);
        cbo_Tipo_Estudio_Consula.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbo_Tipo_Estudio_Consula.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbo_Tipo_Estudio_Consula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Tipo_Estudio_ConsulaActionPerformed(evt);
            }
        });
        cbo_Tipo_Estudio_Consula.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cbo_Tipo_Estudio_ConsulaKeyPressed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/consulta.png"))); // NOI18N
        jButton1.setText("Consultar");
        jButton1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton1.setVerifyInputWhenFocusTarget(false);
        jButton1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jButton1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel26Layout = new javax.swing.GroupLayout(jPanel26);
        jPanel26.setLayout(jPanel26Layout);
        jPanel26Layout.setHorizontalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel26Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel26Layout.createSequentialGroup()
                        .addComponent(jLabel65)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtFechaFinal, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel72))
                    .addGroup(jPanel26Layout.createSequentialGroup()
                        .addComponent(jLabel64)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtFechaInicial, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel71)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbo_nombre_Empresa_Consulta, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_Tipo_Estudio_Consula, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnExporteExcel2)
                .addContainerGap(366, Short.MAX_VALUE))
            .addComponent(jScrollPane13)
            .addGroup(jPanel26Layout.createSequentialGroup()
                .addComponent(lblTotalRegistroConsultas1, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel26Layout.setVerticalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel26Layout.createSequentialGroup()
                .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnExporteExcel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel26Layout.createSequentialGroup()
                        .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel64)
                            .addComponent(txtFechaInicial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel71)
                            .addComponent(cbo_nombre_Empresa_Consulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel65)
                                .addComponent(txtFechaFinal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel72)
                                .addComponent(cbo_Tipo_Estudio_Consula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jButton1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane13, javax.swing.GroupLayout.DEFAULT_SIZE, 525, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalRegistroConsultas1)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        estilo_Pestañas.addTab("CONSULTA * EMPRESA", jPanel7);

        jPanel20.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "CONSULTAS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        tablaconsultas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 255), 3));
        tablaconsultas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane10.setViewportView(tablaconsultas);

        jLabel41.setText("1 PARAMETRO:");

        jLabel40.setText("2 PARAMETRO:");

        btnexportarPDF1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnexportarPDF1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pdf.png"))); // NOI18N
        btnexportarPDF1.setText("Exportar");
        btnexportarPDF1.setToolTipText("Exportar");
        btnexportarPDF1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnexportarPDF1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnexportarPDF1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnexportarPDF1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnexportarPDF1ActionPerformed(evt);
            }
        });

        btnExporteExcel1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnExporteExcel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/Excel.png"))); // NOI18N
        btnExporteExcel1.setText("Exportar");
        btnExporteExcel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnExporteExcel1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnExporteExcel1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnExporteExcel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExporteExcel1ActionPerformed(evt);
            }
        });

        jLabel63.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel63.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel63MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel63MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel63MouseExited(evt);
            }
        });

        lblTotalRegistroConsultas.setText("TOTAL REGISTROS:");

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel41)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt1parametro, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel40)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt2parametro, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel63)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 451, Short.MAX_VALUE)
                .addComponent(btnexportarPDF1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnExporteExcel1)
                .addContainerGap())
            .addComponent(jScrollPane10)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addComponent(lblTotalRegistroConsultas, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnexportarPDF1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnExporteExcel1, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel41)
                            .addComponent(txt1parametro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel40)
                            .addComponent(txt2parametro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jLabel63)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane10, javax.swing.GroupLayout.DEFAULT_SIZE, 529, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalRegistroConsultas)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel20, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        estilo_Pestañas.addTab("CONSULTA GENERAL", jPanel19);

        estilo_Pestañas2.setBackground(new java.awt.Color(153, 204, 255));
        estilo_Pestañas2.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        estilo_Pestañas2.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        estilo_Pestañas2.setMinimumSize(new java.awt.Dimension(144, 60));

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        btnGuardar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/guardar-datos.png"))); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.setBorder(null);
        btnGuardar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnGuardar.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnGuardar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        tablalistadoEmpleado.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 255), 3));
        tablalistadoEmpleado.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "NOMRES", "APELLIDOS", "TIPO DOCUMENTO", "DOCUMENTO", "TELEFONO", "DIRECCION", "EMAIL", "USUARIO", "CONTRASEÑA", "ROL", "ESTADO"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tablalistadoEmpleado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablalistadoEmpleadoMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tablalistadoEmpleado);

        btnNuevo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/nuevo.png"))); // NOI18N
        btnNuevo.setText("Nuevo");
        btnNuevo.setBorder(null);
        btnNuevo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNuevo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnNuevo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        jLabel54.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel54.setText("Buscar:");

        txtBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarActionPerformed(evt);
            }
        });
        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtBuscarKeyPressed(evt);
            }
        });

        btnEliminar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/basura.png"))); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorder(null);
        btnEliminar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEliminar.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnEliminar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        lbltotalregistro.setText("TOTAL REGISTROS:");

        jPanel14.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "CREAR EMPLEADOS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        jLabel55.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel55.setText("NOMBRES:");

        txtnombres.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtnombres.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombresActionPerformed(evt);
            }
        });

        txtapellidos.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtapellidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtapellidosActionPerformed(evt);
            }
        });

        jLabel56.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel56.setText("APELLIDOS:");

        jLabel57.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel57.setText("TIPO DOCUMENTO:");

        cbotipo_documento.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbotipo_documento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Tarjeta de identidad", "Cedula de ciudadania", "Cedula extrangeria ", "Pasaporte", " " }));
        cbotipo_documento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbotipo_documentoActionPerformed(evt);
            }
        });

        txt_documento.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txt_documento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_documentoActionPerformed(evt);
            }
        });

        jLabel58.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel58.setText("N° DOCUMENTO:");

        jLabel59.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel59.setText("DIRECCION:");

        txtdireccion_empleado.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtdireccion_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdireccion_empleadoActionPerformed(evt);
            }
        });

        txttelefono_empleado.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txttelefono_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttelefono_empleadoActionPerformed(evt);
            }
        });

        jLabel60.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel60.setText("TELEFONO:");

        jLabel61.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel61.setText("EMAIL:");

        txtemail_empleado.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtemail_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtemail_empleadoActionPerformed(evt);
            }
        });

        cboestado_empleado.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        cboestado_empleado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activo", "Inactivo" }));
        cboestado_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboestado_empleadoActionPerformed(evt);
            }
        });

        jLabel69.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel69.setText("ESTADO:");

        jLabel68.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel68.setText("USUARIO:");

        txtid_empleado.setText("IDP");
        txtid_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtid_empleadoActionPerformed(evt);
            }
        });

        txtlogin_empleado.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtlogin_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtlogin_empleadoActionPerformed(evt);
            }
        });

        txtpassword_empleado.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtpassword_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpassword_empleadoActionPerformed(evt);
            }
        });

        jLabel67.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel67.setText("CONTRASEÑA:");

        jLabel66.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel66.setText("ACCESO:");

        cboacceso_empleado.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cboacceso_empleado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Seleccionar", "Empleado", "Administrador", "Medico" }));

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel66, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel67, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel68, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel69, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel61, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel60, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel59, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel58, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel57, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel56, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel55, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtdireccion_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbotipo_documento, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtapellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txt_documento, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txttelefono_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtemail_empleado)
                        .addGroup(jPanel14Layout.createSequentialGroup()
                            .addComponent(cboestado_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(txtid_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(txtlogin_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtpassword_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cboacceso_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtnombres, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 26, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel55)
                    .addComponent(txtnombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel56)
                    .addComponent(txtapellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel57)
                    .addComponent(cbotipo_documento, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel58)
                    .addComponent(txt_documento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel59)
                    .addComponent(txtdireccion_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel60)
                    .addComponent(txttelefono_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel61)
                    .addComponent(txtemail_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboestado_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel69)
                    .addComponent(txtid_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtlogin_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel68))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtpassword_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel67))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboacceso_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel66))
                .addContainerGap(268, Short.MAX_VALUE))
        );

        txtnombres.getAccessibleContext().setAccessibleName("");

        jLabel52.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel52.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel52MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel52MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel52MouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 727, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbltotalregistro, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel54)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel52)))
                        .addGap(0, 244, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel54)
                                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel52, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbltotalregistro))
                    .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        estilo_Pestañas2.addTab("EMPLEADOS", jPanel2);

        jPanel21.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "REGISTRAR TARIFAS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        jLabel31.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel31.setText("DESCRIPCION:");

        txtDescripcion_Tarifa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtDescripcion_Tarifa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDescripcion_TarifaActionPerformed(evt);
            }
        });

        jLabel42.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel42.setText("TIPO TARIFAS:");

        txtTipo_Tarifa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtTipo_Tarifa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTipo_TarifaActionPerformed(evt);
            }
        });

        txtid_tarifas.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtid_tarifas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtid_tarifasActionPerformed(evt);
            }
        });

        btnguardarTarifa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnguardarTarifa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/guardar-datos.png"))); // NOI18N
        btnguardarTarifa.setText("Guardar");
        btnguardarTarifa.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnguardarTarifa.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnguardarTarifa.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnguardarTarifa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnguardarTarifaActionPerformed(evt);
            }
        });

        jButton9.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/usuario (1).png"))); // NOI18N
        jButton9.setText("Editar");
        jButton9.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton9.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jButton9.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        btnEliminarTarifa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEliminarTarifa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/basura.png"))); // NOI18N
        btnEliminarTarifa.setText("Eliminar");
        btnEliminarTarifa.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEliminarTarifa.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnEliminarTarifa.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEliminarTarifa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarTarifaActionPerformed(evt);
            }
        });

        btnEliminarEstudio5.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEliminarEstudio5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/nuevo.png"))); // NOI18N
        btnEliminarEstudio5.setText("Nuevo");
        btnEliminarEstudio5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEliminarEstudio5.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnEliminarEstudio5.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEliminarEstudio5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEstudio5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel21Layout.createSequentialGroup()
                        .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel42)
                            .addComponent(jLabel31))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtDescripcion_Tarifa, javax.swing.GroupLayout.DEFAULT_SIZE, 248, Short.MAX_VALUE)
                                .addComponent(txtTipo_Tarifa))
                            .addComponent(txtid_tarifas, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel21Layout.createSequentialGroup()
                        .addComponent(btnguardarTarifa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminarTarifa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminarEstudio5)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel21Layout.setVerticalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(txtid_tarifas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTipo_Tarifa, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel42))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel31)
                    .addComponent(txtDescripcion_Tarifa, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 113, Short.MAX_VALUE)
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnguardarTarifa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEliminarTarifa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEliminarEstudio5))
                .addContainerGap())
        );

        jPanel22.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "LISTA TARIFAS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        tablatarifas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 255), 3));
        tablatarifas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", "TIPO", "DESCRIPCION"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tablatarifas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablatarifasMouseClicked(evt);
            }
        });
        jScrollPane11.setViewportView(tablatarifas);

        lblTotalRegistroTarifa.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblTotalRegistroTarifa.setText("Total registroas:");

        jLabel49.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel49.setText("Buscar:");

        jLabel53.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel53.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel53MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel53MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel53MouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel22Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane11)
                    .addComponent(lblTotalRegistroTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel22Layout.createSequentialGroup()
                        .addComponent(jLabel49)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBuscarTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel53)))
                .addGap(255, 255, 255))
        );
        jPanel22Layout.setVerticalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel22Layout.createSequentialGroup()
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel22Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel49)
                            .addComponent(txtBuscarTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel53))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalRegistroTarifa)
                .addGap(4, 4, 4))
        );

        jPanel24.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "TARIFAS ESTUDIO", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        jLabel45.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel45.setText("DESCRIPCION:");

        jLabel46.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel46.setText("TIPO ESTUDIO:");

        txtid_tarifas_estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtid_tarifas_estudio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtid_tarifas_estudioActionPerformed(evt);
            }
        });

        jLabel47.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel47.setText("TIPO TARIFAS:");

        cboTipo_Tarifa_Estudio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cboTipo_Tarifa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel48.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel48.setText("VALOR:");

        btnguardarTarifa_estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnguardarTarifa_estudio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/guardar-datos.png"))); // NOI18N
        btnguardarTarifa_estudio.setText("Guardar");
        btnguardarTarifa_estudio.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnguardarTarifa_estudio.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnguardarTarifa_estudio.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnguardarTarifa_estudio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnguardarTarifa_estudioActionPerformed(evt);
            }
        });

        jButton10.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/usuario (1).png"))); // NOI18N
        jButton10.setText("Editar");
        jButton10.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton10.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jButton10.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        btnEliminarTarifa_estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEliminarTarifa_estudio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/basura.png"))); // NOI18N
        btnEliminarTarifa_estudio.setText("Eliminar");
        btnEliminarTarifa_estudio.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEliminarTarifa_estudio.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        btnEliminarTarifa_estudio.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEliminarTarifa_estudio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarTarifa_estudioActionPerformed(evt);
            }
        });

        Nuevo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        Nuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/nuevo.png"))); // NOI18N
        Nuevo.setText("Nuevo");
        Nuevo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        Nuevo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        Nuevo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        Nuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NuevoActionPerformed(evt);
            }
        });

        cbo_nombre_estudio1.setEditable(true);
        cbo_nombre_estudio1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        cbo_nombre_estudio1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbo_nombre_estudio1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_nombre_estudio1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel24Layout = new javax.swing.GroupLayout(jPanel24);
        jPanel24.setLayout(jPanel24Layout);
        jPanel24Layout.setHorizontalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel24Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel24Layout.createSequentialGroup()
                        .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel48)
                            .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel45)
                                .addComponent(jLabel47)
                                .addComponent(jLabel46, javax.swing.GroupLayout.Alignment.LEADING)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel24Layout.createSequentialGroup()
                                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cboTipo_Tarifa_Estudio, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtValor, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtid_tarifas_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel24Layout.createSequentialGroup()
                                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbo_nombre_estudio1, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cboTipo_Tarifa, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel24Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(btnguardarTarifa_estudio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminarTarifa_estudio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Nuevo)
                        .addContainerGap())))
        );
        jPanel24Layout.setVerticalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel24Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(txtid_tarifas_estudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel46)
                    .addComponent(cboTipo_Tarifa_Estudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel45)
                    .addComponent(cbo_nombre_estudio1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboTipo_Tarifa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel48)
                    .addComponent(txtValor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnguardarTarifa_estudio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEliminarTarifa_estudio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Nuevo))
                .addContainerGap(87, Short.MAX_VALUE))
        );

        jPanel25.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "LISTA TARIFAS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 1, 12))); // NOI18N

        tablatarifas_estudio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 255), 3));
        tablatarifas_estudio.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Tipo Estudio", "Descripcion", "Tipo Tarifa", "Valor"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tablatarifas_estudio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablatarifas_estudioMouseClicked(evt);
            }
        });
        jScrollPane12.setViewportView(tablatarifas_estudio);

        lblTotalRegistroTarifa_Estudio.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblTotalRegistroTarifa_Estudio.setText("Total registroas:");

        jLabel50.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel50.setText("Buscar:");

        jLabel62.setIcon(new javax.swing.ImageIcon(getClass().getResource("/consultorio/imagenes/pregunta (2).png"))); // NOI18N
        jLabel62.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel62MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel62MouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane12)
                    .addComponent(lblTotalRegistroTarifa_Estudio, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(jLabel50)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBuscarTarifa_estdio, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel62)))
                .addGap(255, 255, 255))
        );
        jPanel25Layout.setVerticalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel25Layout.createSequentialGroup()
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel50)
                            .addComponent(txtBuscarTarifa_estdio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel62))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalRegistroTarifa_Estudio)
                .addGap(7, 7, 7))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addComponent(jPanel25, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        estilo_Pestañas2.addTab("TARIFAS", jPanel1);

        javax.swing.GroupLayout PanelAvanzadoLayout = new javax.swing.GroupLayout(PanelAvanzado);
        PanelAvanzado.setLayout(PanelAvanzadoLayout);
        PanelAvanzadoLayout.setHorizontalGroup(
            PanelAvanzadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(estilo_Pestañas2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        PanelAvanzadoLayout.setVerticalGroup(
            PanelAvanzadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(estilo_Pestañas2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        estilo_Pestañas.addTab("AVANZADO", PanelAvanzado);

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addComponent(estilo_Pestañas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(estilo_Pestañas, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtnombresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombresActionPerformed
        // TODO add your handling code here:
        txtnombres.transferFocus();
    }//GEN-LAST:event_txtnombresActionPerformed

    private void txtapellidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtapellidosActionPerformed
        // TODO add your handling code here:
        txtapellidos.transferFocus();
    }//GEN-LAST:event_txtapellidosActionPerformed

    private void cbotipo_documentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbotipo_documentoActionPerformed
        // TODO add your handling code here:
        cbotipo_documento.transferFocus();
    }//GEN-LAST:event_cbotipo_documentoActionPerformed

    private void txt_documentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_documentoActionPerformed
        // TODO add your handling code here:
        txt_documento.transferFocus();
    }//GEN-LAST:event_txt_documentoActionPerformed

    private void txtdireccion_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdireccion_empleadoActionPerformed
        // TODO add your handling code here:
        txtdireccion_empleado.transferFocus();
    }//GEN-LAST:event_txtdireccion_empleadoActionPerformed

    private void txttelefono_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttelefono_empleadoActionPerformed
        // TODO add your handling code here:
        txttelefono_empleado.transferFocus();
    }//GEN-LAST:event_txttelefono_empleadoActionPerformed

    private void txtemail_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtemail_empleadoActionPerformed
        // TODO add your handling code here:
        txtemail_empleado.transferFocus();
    }//GEN-LAST:event_txtemail_empleadoActionPerformed

    private void txtid_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtid_empleadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtid_empleadoActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // TODO add your handling code here:
        limpiar();
        btnGuardar.setText("Guardar");
        accion = "guardar";
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed

        if (txtnombres.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar un Nombre para el empleado");
            txtnombres.requestFocus();
            return;
        }
        if (txtapellidos.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar un apellido para el empleado");
            txtapellidos.requestFocus();
            return;
        }

        if (txt_documento.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar un Número de Doc para el empleado");
            txt_documento.requestFocus();
            return;
        }

        if (txtlogin_empleado.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar un login para el empleado");
            txtlogin_empleado.requestFocus();
            return;
        }
        if (txtpassword_empleado.getText().length() == 0) {
            JOptionPane.showConfirmDialog(rootPane, "Debes ingresar un password para el empleado");
            txtpassword_empleado.requestFocus();
            return;
        }

        Dempleado dts = new Dempleado();
        ApiEmpleado func = new ApiEmpleado();

        dts.setNombres(txtnombres.getText());
        dts.setApellidos(txtapellidos.getText());

        int seleccionado = cbotipo_documento.getSelectedIndex();
        dts.setTipodocumento(cbotipo_documento.getItemAt(seleccionado));
        dts.setDocumento(txt_documento.getText());
        dts.setDireccion(txtdireccion_empleado.getText());
        dts.setTelefono(txttelefono_empleado.getText());
        dts.setEmail(txtemail_empleado.getText());
        seleccionado = cboacceso_empleado.getSelectedIndex();
        dts.setRol((String) cboacceso_empleado.getItemAt(seleccionado));
        dts.setUsuario(txtlogin_empleado.getText());
        dts.setContraseña(txtpassword_empleado.getText());

        seleccionado = cboestado_empleado.getSelectedIndex();
        dts.setEstado((String) cboestado_empleado.getItemAt(seleccionado));

        ApiEmpleado API = new ApiEmpleado();

        if (accion.equals("guardar")) {

            String respuesta = API.guardarEmpleado(dts);
            if (respuesta.startsWith("{")) {
                // Asumimos que si devuelve un JSON, fue exitoso
                JOptionPane.showMessageDialog(rootPane, "Ingreso registrado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                mostrar();
                limpiar();

            } else {
                // Si hay un mensaje de error (código 500, 409, etc.)
                JOptionPane.showMessageDialog(rootPane, respuesta, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (accion.equals("editar")) {
            dts.setIdEmpleado(Long.valueOf(txtid_empleado.getText().trim()));
            Boolean resultado = API.actualizarEmpleado(dts);
            if (resultado) {
                JOptionPane.showMessageDialog(rootPane, "Registro actualizado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                mostrar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(rootPane, "Error al actualizar el ingreso.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void tablalistadoEmpleadoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablalistadoEmpleadoMouseClicked
        // TODO add your handling code here:
        btnGuardar.setText("Editar");
        limpiar();
        btnEliminar.setEnabled(true);
        accion = "editar";

        int fila = tablalistadoEmpleado.rowAtPoint(evt.getPoint());

        txtid_empleado.setText(tablalistadoEmpleado.getValueAt(fila, 0).toString());
        txtnombres.setText(tablalistadoEmpleado.getValueAt(fila, 1).toString());
        txtapellidos.setText(tablalistadoEmpleado.getValueAt(fila, 2).toString());
        cbotipo_documento.setSelectedItem(tablalistadoEmpleado.getValueAt(fila, 3).toString());
        txt_documento.setText(tablalistadoEmpleado.getValueAt(fila, 4).toString());
        txttelefono_empleado.setText(tablalistadoEmpleado.getValueAt(fila, 5).toString());
        txtdireccion_empleado.setText(tablalistadoEmpleado.getValueAt(fila, 6).toString());
        txtemail_empleado.setText(tablalistadoEmpleado.getValueAt(fila, 7).toString());
        txtlogin_empleado.setText(tablalistadoEmpleado.getValueAt(fila, 8).toString());
        txtpassword_empleado.setText(tablalistadoEmpleado.getValueAt(fila, 9).toString());
        cboacceso_empleado.setSelectedItem(tablalistadoEmpleado.getValueAt(fila, 10).toString());
        cboestado_empleado.setSelectedItem(tablalistadoEmpleado.getValueAt(fila, 11).toString());

    }//GEN-LAST:event_tablalistadoEmpleadoMouseClicked

    private void txtBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
//        // TODO add your handling code here:
        int filaSeleccionada = tablalistadoEmpleado.getSelectedRow(); // cambia "tablaEmpresas" por el nombre real de tu JTable
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debes seleccionar un registro en la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!txtid_empleado.getText().equals("")) {
            int confirmacion = JOptionPane.showConfirmDialog(rootPane, "Estás seguro de Eliminar el empleado?", "Confirmar", 2);

            if (confirmacion == 0) {
                ApiEmpleado func = new ApiEmpleado();
                Dempleado dts = new Dempleado();

                dts.setIdEmpleado(Long.valueOf(txtid_empleado.getText()));
                func.eliminarEmpleado(dts);
                mostrar();
                limpiar();

            }

        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void cboestado_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboestado_empleadoActionPerformed
        // TODO add your handling code here:
        cboestado_empleado.transferFocus();
    }//GEN-LAST:event_cboestado_empleadoActionPerformed

    private void txtlogin_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtlogin_empleadoActionPerformed
        // TODO add your handling code here:
        txtlogin_empleado.transferFocus();
    }//GEN-LAST:event_txtlogin_empleadoActionPerformed

    private void txtpassword_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpassword_empleadoActionPerformed
        // TODO add your handling code here:
        txtpassword_empleado.transferFocus();
    }//GEN-LAST:event_txtpassword_empleadoActionPerformed

    private void txtBuscarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarKeyPressed
        // TODO add your handling code here:


    }//GEN-LAST:event_txtBuscarKeyPressed

    private void btnGuardarEmpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarEmpActionPerformed
        // TODO add your handling code here:

        if (txtnombre_empresas.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar nombre de la empresa", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtnombre_empresas.requestFocus();
            return;
        }
        if (cbotipo_empresas.getSelectedItem().toString().equals("Seleccionar")) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar tipo de la empresa", "Advertencia", JOptionPane.WARNING_MESSAGE);
            cbotipo_empresas.requestFocus();
            return;
        }
        Dempresas dts = new Dempresas();
        ApiEmpresas func = new ApiEmpresas();

        dts.setNombreEmpresa(txtnombre_empresas.getText().trim());
        int tipo = cbotipo_empresas.getSelectedIndex();
        dts.setTipoEmpresa(cbotipo_empresas.getItemAt(tipo).trim());
        int cod = cbocod_tarifa.getSelectedIndex();
        dts.setCodTarifa(cbocod_tarifa.getItemAt(cod).trim());

        if (accion.equals("guardar")) {
            try {
                String respuesta = func.guardar(dts);
                if (respuesta.startsWith("{")) {
                    JOptionPane.showMessageDialog(null, "Registrado satisfactoriamente");
                    mostrarEmpresas();
                    limpiar();
                }
            } catch (HeadlessException e) {
                JOptionPane.showMessageDialog(rootPane, "ERROR AL guardar empresa" + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnGuardarEmpActionPerformed

    private void btnEditarEmpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarEmpActionPerformed
        // TODO add your handling code here:
        Dempresas dts = new Dempresas();
        ApiEmpresas func = new ApiEmpresas();

        dts.setNombreEmpresa(txtnombre_empresas.getText().trim());
        int tipo = cbotipo_empresas.getSelectedIndex();
        dts.setTipoEmpresa(cbotipo_empresas.getItemAt(tipo).trim());
        int cod = cbocod_tarifa.getSelectedIndex();
        dts.setCodTarifa(cbocod_tarifa.getItemAt(cod).trim());

        if (accion1.equals("editar")) {
            dts.setIdEmpresa(Long.valueOf(txtid_empresas.getText()));
            if (func.actualizar(dts)) {
                JOptionPane.showMessageDialog(null, "Editado satisfactoriamente");
                mostrarEmpresas();
                limpiar();
                btnGuardarEmp.setEnabled(true);
            }
        }
    }//GEN-LAST:event_btnEditarEmpActionPerformed

    private void txtid_empresasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtid_empresasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtid_empresasActionPerformed

    private void txtnombre_empresasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombre_empresasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnombre_empresasActionPerformed

    private void btnEliminarEmepresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEmepresaActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = tablaEmpresas.getSelectedRow(); // cambia "tablaEmpresas" por el nombre real de tu JTable
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debes seleccionar un registro en la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!txtid_empresas.getText().equals("")) {
            int confirmacion = JOptionPane.showConfirmDialog(rootPane, "Estás seguro de Eliminar el registro?",
                    "Confirmar", 2);

            if (confirmacion == 0) {
                ApiEmpresas func = new ApiEmpresas();
                Dempresas dts = new Dempresas();

                dts.setIdEmpresa(Long.valueOf(txtid_empresas.getText()));
                func.eliminar(dts);
                mostrarEmpresas();
                limpiar();

            }

        }
    }//GEN-LAST:event_btnEliminarEmepresaActionPerformed

    private void tablaEmpresasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaEmpresasMouseClicked
        // TODO add your handling code here:
        btnGuardarEmp.setEnabled(false);
        btnEliminarEmepresa.setEnabled(true);
        accion1 = "editar";

        int fila = tablaEmpresas.rowAtPoint(evt.getPoint());

        txtid_empresas.setText(tablaEmpresas.getValueAt(fila, 0).toString());
        txtnombre_empresas.setText(tablaEmpresas.getValueAt(fila, 1).toString());
        cbotipo_empresas.setSelectedItem(tablaEmpresas.getValueAt(fila, 2).toString());
        cbocod_tarifa.setSelectedItem(tablaEmpresas.getValueAt(fila, 3).toString());


    }//GEN-LAST:event_tablaEmpresasMouseClicked

    private void cbotipo_empresasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbotipo_empresasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbotipo_empresasActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        limpiar();
        btnGuardarEmp.setEnabled(true);
    }//GEN-LAST:event_jButton6ActionPerformed

    private void txtbuscarPacientesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtbuscarPacientesKeyPressed
        // TODO add your handling code here:

    }//GEN-LAST:event_txtbuscarPacientesKeyPressed

    private void txtbuscarPacientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtbuscarPacientesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtbuscarPacientesActionPerformed

    private void txtvalor_totalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtvalor_totalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtvalor_totalActionPerformed

    private void txtporcentageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtporcentageActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_txtporcentageActionPerformed

    private void txtotro_conceptoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtotro_conceptoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtotro_conceptoActionPerformed

    private void txtvalor_conceptoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtvalor_conceptoActionPerformed
        // TODO add your handling code here:
        txtvalor_concepto.transferFocus();
    }//GEN-LAST:event_txtvalor_conceptoActionPerformed

    private void txtcuota_moderadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcuota_moderadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcuota_moderadaActionPerformed

    private void txtdescuentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdescuentoActionPerformed
        // TODO add your handling code here:
        txtdescuento.transferFocus();
    }//GEN-LAST:event_txtdescuentoActionPerformed

    private void txt_valor_estudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_valor_estudioActionPerformed
        // TODO add your handling code here:
        txt_valor_estudio.transferFocus();
    }//GEN-LAST:event_txt_valor_estudioActionPerformed

    private void txtemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtemailActionPerformed
        // TODO add your handling code here:
        txtemail.transferFocus();
    }//GEN-LAST:event_txtemailActionPerformed

    private void txttelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttelefonoActionPerformed
        // TODO add your handling code here:
        txttelefono.transferFocus();
    }//GEN-LAST:event_txttelefonoActionPerformed

    private void txtdireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdireccionActionPerformed
        // TODO add your handling code here:
        txtdireccion.transferFocus();
    }//GEN-LAST:event_txtdireccionActionPerformed

    private void txtdocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdocumentoActionPerformed
        // TODO add your handling code here:
        txtdocumento.transferFocus();
    }//GEN-LAST:event_txtdocumentoActionPerformed

    private void cbotipodocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbotipodocumentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbotipodocumentoActionPerformed

    private void txtedadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtedadActionPerformed
        // TODO add your handling code here:
        txtedad.transferFocus();
    }//GEN-LAST:event_txtedadActionPerformed

    private void cajaBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cajaBuscarActionPerformed
        // TODO add your handling code here:
        cajaBuscar.transferFocus();
    }//GEN-LAST:event_cajaBuscarActionPerformed

    private void txtConsecutivo_paActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtConsecutivo_paActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtConsecutivo_paActionPerformed

    private void txttarifa_empresa_paActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttarifa_empresa_paActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttarifa_empresa_paActionPerformed

    private void txttipo_empresa_paActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttipo_empresa_paActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttipo_empresa_paActionPerformed
    private String getValorCelda(JTable tabla, int fila, int columna) {
        Object valor = tabla.getValueAt(fila, columna);
        return (valor != null) ? valor.toString() : "";
    }
    private void tablaExamenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaExamenMouseClicked
        limpiar();
        btnGuardarExamen.setEnabled(false);
        btnEliminar.setEnabled(true);
        accion = "editar";

        int fila = tablaExamen.rowAtPoint(evt.getPoint());

// Mostrar los valores de la fila en consola para depuración
        for (int col = 0; col < tablaExamen.getColumnCount(); col++) {
            System.out.println("Columna " + col + ": " + tablaExamen.getValueAt(fila, col));
        }

        txtid_examen.setText(getValorCelda(tablaExamen, fila, 0));
        lblid_empleado.setText(getValorCelda(tablaExamen, fila, 1));
        txtid_estudio.setText(getValorCelda(tablaExamen, fila, 2));
        txtidpacientes.setText(getValorCelda(tablaExamen, fila, 3));
        cbocodigo_empresa.setSelectedItem(getValorCelda(tablaExamen, fila, 4));
        txtConsecutivo_pa.setText(getValorCelda(tablaExamen, fila, 5));
        txtfecha.setText(getValorCelda(tablaExamen, fila, 6));

// Determinar tipo de estudio (col 7 o 27)
        String tipoEstudioExamen = getValorCelda(tablaExamen, fila, 7);
        String tipoEstudioCatalogo = getValorCelda(tablaExamen, fila, 27);
//Determinar diagnstico (9, 26)
        String Diagnosticoexamen = getValorCelda(tablaExamen, fila, 9);
        String DiagnosticoCatalogo = getValorCelda(tablaExamen, fila, 29);

// Determinar nombre de estudio (col 8 o 28)
        String idEstudio = getValorCelda(tablaExamen, fila, 2);
        String nombreEstudioExamen = getValorCelda(tablaExamen, fila, 8);
        String nombreEstudioCatalogo = getValorCelda(tablaExamen, fila, 28);

// Si no hay id_estudio, usar los valores propios del examen
        if (idEstudio.isEmpty() || idEstudio.equals("0")) {
            cbo_tipo_estudio.setSelectedItem(tipoEstudioExamen);
            cbo_nombre_estudio.setSelectedItem(nombreEstudioExamen);
            txtDIA.setText(Diagnosticoexamen);
        } else {
            cbo_tipo_estudio.setSelectedItem(tipoEstudioCatalogo);
            cbo_nombre_estudio.setSelectedItem(nombreEstudioCatalogo);
            txtDIA.setText(Diagnosticoexamen);
        }

        txt_valor_estudio.setText(getValorCelda(tablaExamen, fila, 10));
        txtporcentage.setText(getValorCelda(tablaExamen, fila, 11));
        txtdescuento.setText(getValorCelda(tablaExamen, fila, 12));
        txtcuota_moderada.setText(getValorCelda(tablaExamen, fila, 13));
        txtotro_concepto.setText(getValorCelda(tablaExamen, fila, 14));
        txtvalor_concepto.setText(getValorCelda(tablaExamen, fila, 15));
        txtvalor_total.setText(getValorCelda(tablaExamen, fila, 16));
        cboestado.setSelectedItem(getValorCelda(tablaExamen, fila, 17));

        txtnombre.setText(getValorCelda(tablaExamen, fila, 18));
        txtapellido.setText(getValorCelda(tablaExamen, fila, 19));
        cbotipodocumento.setSelectedItem(getValorCelda(tablaExamen, fila, 20));
        txtdocumento.setText(getValorCelda(tablaExamen, fila, 21));

// Procesar edad
        String edadCompleta = getValorCelda(tablaExamen, fila, 22);
        if (!edadCompleta.isEmpty()) {
            String[] partes = edadCompleta.split(" ", 2);
            if (partes.length == 2) {
                txtedad.setText(partes[0]);
                cboTiempo.setSelectedItem(partes[1]);
            } else {
                txtedad.setText(edadCompleta);
            }
        }

        cbosexo.setSelectedItem(getValorCelda(tablaExamen, fila, 23));
        txtdireccion.setText(getValorCelda(tablaExamen, fila, 24));
        txttelefono.setText(getValorCelda(tablaExamen, fila, 25));
        txtemail.setText(getValorCelda(tablaExamen, fila, 26));

        cboNombre_Empresas.setSelectedItem(getValorCelda(tablaExamen, fila, 30));
        txttipo_empresa_pa.setText(getValorCelda(tablaExamen, fila, 31));
        txttarifa_empresa_pa.setText(getValorCelda(tablaExamen, fila, 32));


    }//GEN-LAST:event_tablaExamenMouseClicked

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed

        int filaSeleccionada = tablaExamen.getSelectedRow(); // cambia "tablaEmpresas" por el nombre real de tu JTable
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debes seleccionar un registro en la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Dexamen dts = new Dexamen();
        ApiExamen func = new ApiExamen();

        dts.setIdEmpleado(Long.valueOf(lblid_empleado.getText().trim()));
        dts.setIdPaciente(Long.valueOf(txtidpacientes.getText().trim()));
        int idempresa = cbocodigo_empresa.getSelectedIndex();
        String valorSeleccionado = cbocodigo_empresa.getItemAt(idempresa);

        if (valorSeleccionado == null || valorSeleccionado.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un ID de empresa válido.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            dts.setIdEmpresa(Long.valueOf(valorSeleccionado.trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID de empresa no es un número válido: " + valorSeleccionado, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        //validar datos del paciente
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
// 4. Validar ID del estudio (debe estar lleno tras la búsqueda)
//        if (txtid_estudio.getText().trim().isEmpty()) {
//            int opcion = JOptionPane.showConfirmDialog(
//                    rootPane,
//                    "El estudio no está registrado en la base de datos.\n¿Desea registrarlo ahora?",
//                    "Confirmación",
//                    JOptionPane.YES_NO_OPTION,
//                    JOptionPane.QUESTION_MESSAGE
//            );
//
//            if (opcion == JOptionPane.YES_OPTION) {
//                Destudios dtsE = new Destudios();
//                ApiEstudios funcE = new ApiEstudios();
//
//                // ✅ Descripción (si el combo es editable, se toma el texto escrito; 
//                // si no, se toma el ítem seleccionado)
//                String descripcion = cbo_nombre_estudio.isEditable()
//                        ? cbo_nombre_estudio.getEditor().getItem().toString().trim()
//                        : (String) cbo_nombre_estudio.getSelectedItem();
//                dtsE.setDescripcion(descripcion);
//
//                // ✅ Tipo de estudio
//                String tipoEstudio = (String) cbo_tipo_estudio.getSelectedItem();
//                dtsE.setTipoEstudio(tipoEstudio);
//
//                // ✅ Texto normal
//                dtsE.setTextoNormal(txtDIA.getText().trim());
//
//                // ✅ Valor (con validación)
//                try {
//                    BigDecimal valor = new BigDecimal(TxtvalorEStudio.getText().trim());
//                    dtsE.setValor(valor);
//                } catch (NumberFormatException e) {
//                    dtsE.setValor(BigDecimal.ZERO); // o null si la BD lo permite
//                }
//
//                // ✅ Guardar el estudio
//                if (accion.equals("editar")) {
//                    String respuesta = funcE.guardar(dtsE);
//
//                    if (respuesta.startsWith("{")) {
//                        // Éxito: la respuesta es JSON con el estudio registrado
//                        Gson gson = new Gson();
//                        Destudios dto = gson.fromJson(respuesta, Destudios.class);
//
//                        // Guardamos el ID en txtid_estudio para continuar con el flujo
//                        txtid_estudio.setText(dto.getIdEstudio().toString());
//
//                        JOptionPane.showMessageDialog(null,
//                                "Estudio registrado satisfactoriamente con ID: " + dto.getIdEstudio());
//
//                        mostrarEstudio();
//
//                    } else if (respuesta.startsWith("409|")) {
//                        // Error 409: Conflicto, estudio ya existe
//                        SwingUtilities.invokeLater(() -> {
//                            JOptionPane.showMessageDialog(null,
//                                    "El estudio ya existe en la base de datos.\n "
//                                    + "Por favor verifica que no hayan espacion de mas en el nombre del estudio y preciona enter:\n" + respuesta.substring(4),
//                                    "Error 409",
//                                    JOptionPane.WARNING_MESSAGE);
//                        });
//
//                    } else if (respuesta.startsWith("ERROR|")) {
//                        // Otros errores HTTP
//                        SwingUtilities.invokeLater(() -> {
//                            String mensaje = respuesta.substring(respuesta.indexOf('|', 6) + 1);
//                            JOptionPane.showMessageDialog(null,
//                                    "Error al registrar el estudio:\n" + mensaje,
//                                    "Error",
//                                    JOptionPane.ERROR_MESSAGE);
//                        });
//
//                    } else if (respuesta.startsWith("EXCEPTION|")) {
//                        // Error de conexión o IOException
//                        SwingUtilities.invokeLater(() -> {
//                            JOptionPane.showMessageDialog(null,
//                                    "Error de conexión:\n" + respuesta.substring(10),
//                                    "Error",
//                                    JOptionPane.ERROR_MESSAGE);
//                        });
//
//                    } else {
//                        // Cualquier otro mensaje inesperado
//                        SwingUtilities.invokeLater(() -> {
//                            JOptionPane.showMessageDialog(null,
//                                    "Error inesperado:\n" + respuesta,
//                                    "Error",
//                                    JOptionPane.ERROR_MESSAGE);
//                        });
//                    }
//
//                }
//            } else {
//                return; // 👈 salir si el usuario NO quiere registrar estudio
//            }
//        }
        //Ingresamos datos de examen

        String idEstudioTexto = txtid_estudio.getText().trim();
        dts.setIdEstudio(idEstudioTexto.isEmpty() ? null : Long.valueOf(idEstudioTexto));

        dts.setConsecutivo(txtConsecutivo_pa.getText().trim());

        LocalDateTime fechaHoraActual = LocalDateTime.now();
        dts.setFecha(fechaHoraActual);
        String tipoes = (String) cbo_tipo_estudio.getSelectedItem();
        dts.setTipoEstudioEx(tipoes);
        String desestudio = (String) cbo_nombre_estudio.getSelectedItem();
        dts.setDesEstudio(desestudio);
        dts.setDiagnostico(txtDIA.getText().trim());
        System.out.print("diagnostico" + dts.getDiagnostico());
        BigDecimal valor = new BigDecimal(txt_valor_estudio.getText().trim());
        dts.setValorEstudio(valor);
        BigDecimal porcentaje = new BigDecimal(txtporcentage.getText().trim());
        dts.setPorcentaje(porcentaje);
        BigDecimal descuento = new BigDecimal(txtdescuento.getText().trim());
        dts.setDescuento(descuento);
        BigDecimal Cuotamoderada = new BigDecimal(txtcuota_moderada.getText().trim());
        dts.setCuotaModerada(Cuotamoderada);
        dts.setOtroConcepto(txtotro_concepto.getText().trim());
        BigDecimal valorconcepto = new BigDecimal(txtvalor_concepto.getText().trim());
        dts.setValorConcepto(valorconcepto);
        BigDecimal valortotal = new BigDecimal(txtvalor_total.getText().trim());
        dts.setValorTotal(valortotal);
        int estado = cboestado.getSelectedIndex();
        dts.setEstado(cboestado.getItemAt(estado));

        //ingresamos datos del paciente
        Dpacientes dtsP = new Dpacientes();
        ApiPacientes funcP = new ApiPacientes();

        dtsP.setNombrePaciente(txtnombre.getText().trim());
        dtsP.setApellidoPaciente(txtapellido.getText().trim());
        int tipo = cbotipodocumento.getSelectedIndex();
        dtsP.setTipoIdentificacion(cbotipodocumento.getItemAt(tipo).trim());

        dtsP.setIdentificacion(txtdocumento.getText().trim());
        dtsP.setEdadPaciente(txtedad.getText().trim());
        int Sexo = cbosexo.getSelectedIndex();
        dtsP.setSexoPaciente(cbosexo.getItemAt(Sexo).trim());
        dtsP.setDireccion(txtdireccion.getText().trim());
        dtsP.setTelefono(txttelefono.getText().trim());
        dtsP.setEmail(txtemail.getText().trim());

        //edicion de examen.
        if (accion1.equals("editar")) {
            dts.setIdExamen(Long.valueOf(txtid_examen.getText()));
            if (func.actualizar(dts)) {
                JOptionPane.showMessageDialog(null, "Editado satisfactoriamente");
                mostrarExamenes();
                btnGuardarExamen.setEnabled(true);
                accion = "guardar";
                // Quitar selección de la tabla
                tablaExamen.clearSelection();

            }
            //edicion de paciente 
            dtsP.setIdPaciente(Long.valueOf(txtidpacientes.getText()));
            if (funcP.actualizar(dtsP)) {
                JOptionPane.showMessageDialog(rootPane, "El paciente fue Editado satisfactoriamente");
                limpiar();

            }
        }


    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnGuardarExamenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarExamenActionPerformed
        //REGISTRAR LOS DATOS DEL PACIENTE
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

        if (lblid_empleado.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane,
                    "Por favor, inicie sesión para continuar con el registro.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return; // No hay nada que hacer si no hay usuario
        }

        // 3. Validar estudio (nombre seleccionado)
        String estudioSeleccionado = (String) cbo_nombre_estudio.getSelectedItem();
        if (estudioSeleccionado == null || estudioSeleccionado.equalsIgnoreCase("SELECCIONE UN ESTUDIO")) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debe seleccionar un estudio válido.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            cbo_nombre_estudio.requestFocus();
            return;
        }

        // 4. Validar ID del estudio (debe estar lleno tras la búsqueda)
//        if (txtid_estudio.getText().trim().isEmpty()) {
//            int opcion = JOptionPane.showConfirmDialog(
//                    rootPane,
//                    "El estudio no está registrado en la base de datos.\n¿Desea registrarlo ahora?",
//                    "Confirmación",
//                    JOptionPane.YES_NO_OPTION,
//                    JOptionPane.QUESTION_MESSAGE
//            );
//
//            if (opcion == JOptionPane.YES_OPTION) {
//                Destudios dts = new Destudios();
//                ApiEstudios func = new ApiEstudios();
//
//                // ✅ Descripción (si el combo es editable, se toma el texto escrito; 
//                // si no, se toma el ítem seleccionado)
//                String descripcion = cbo_nombre_estudio.isEditable()
//                        ? cbo_nombre_estudio.getEditor().getItem().toString().trim()
//                        : (String) cbo_nombre_estudio.getSelectedItem();
//                dts.setDescripcion(descripcion);
//
//                // ✅ Tipo de estudio
//                String tipoEstudio = (String) cbo_tipo_estudio.getSelectedItem();
//                dts.setTipoEstudio(tipoEstudio);
//
//                // ✅ Texto normal
//                dts.setTextoNormal(txtDIA.getText().trim());
//
//                // ✅ Valor (con validación)
//                try {
//                    BigDecimal valor = new BigDecimal(TxtvalorEStudio.getText().trim());
//                    dts.setValor(valor);
//                } catch (NumberFormatException e) {
//                    dts.setValor(BigDecimal.ZERO); // o null si la BD lo permite
//                }
//
//                // ✅ Guardar el estudio
//                if (accion.equals("guardar")) {
//                    String respuesta = func.guardar(dts);
//
//                    if (respuesta.startsWith("{")) {
//                        // Éxito: la respuesta es JSON con el estudio registrado
//                        Gson gson = new Gson();
//                        Destudios dto = gson.fromJson(respuesta, Destudios.class);
//
//                        // Guardamos el ID en txtid_estudio para continuar con el flujo
//                        txtid_estudio.setText(dto.getIdEstudio().toString());
//
//                        JOptionPane.showMessageDialog(null,
//                                "Estudio registrado satisfactoriamente con ID: " + dto.getIdEstudio());
//
//                        mostrarEstudio();
//
//                    } else if (respuesta.startsWith("409|")) {
//                        // Error 409: Conflicto, estudio ya existe
//                        SwingUtilities.invokeLater(() -> {
//                            JOptionPane.showMessageDialog(null,
//                                    "El estudio ya existe en la base de datos.\n "
//                                    + "Por favor verifica que no hayan espacion de mas en el nombre del estudio y preciona enter:\n" + respuesta.substring(4),
//                                    "Error 409",
//                                    JOptionPane.WARNING_MESSAGE);
//                        });
//
//                    } else if (respuesta.startsWith("ERROR|")) {
//                        // Otros errores HTTP
//                        SwingUtilities.invokeLater(() -> {
//                            String mensaje = respuesta.substring(respuesta.indexOf('|', 6) + 1);
//                            JOptionPane.showMessageDialog(null,
//                                    "Error al registrar el estudio:\n" + mensaje,
//                                    "Error",
//                                    JOptionPane.ERROR_MESSAGE);
//                        });
//
//                    } else if (respuesta.startsWith("EXCEPTION|")) {
//                        // Error de conexión o IOException
//                        SwingUtilities.invokeLater(() -> {
//                            JOptionPane.showMessageDialog(null,
//                                    "Error de conexión:\n" + respuesta.substring(10),
//                                    "Error",
//                                    JOptionPane.ERROR_MESSAGE);
//                        });
//
//                    } else {
//                        // Cualquier otro mensaje inesperado
//                        SwingUtilities.invokeLater(() -> {
//                            JOptionPane.showMessageDialog(null,
//                                    "Error inesperado:\n" + respuesta,
//                                    "Error",
//                                    JOptionPane.ERROR_MESSAGE);
//                        });
//                    }
//
//                }
//            } else {
//                return; // 👈 salir si el usuario NO quiere registrar estudio
//            }
//        }
// 👌 Aquí el flujo sigue hacia validación de paciente y registro de examen
        // 5. Validar tipo de estudio
        String tipoEstudio = (String) cbo_tipo_estudio.getSelectedItem();
        if (tipoEstudio == null || tipoEstudio.equalsIgnoreCase("SELECCIONE UN ESTUDIO")) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debe seleccionar un tipo de estudio válido.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            cbo_tipo_estudio.requestFocus();
            return;
        }

        // 6. Validar consecutivo
        if (txtConsecutivo_pa.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debe ingresar un número de consecutivo.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtConsecutivo_pa.requestFocus();
            return;
        }

        // 7. Validar empresa
        Object itemEmpresa = cbocodigo_empresa.getSelectedItem();
        if (itemEmpresa == null || itemEmpresa.toString().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar una empresa válida.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            cbocodigo_empresa.requestFocus();
            return;
        }

        try {
            Long idEmpresa = Long.valueOf(itemEmpresa.toString().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El ID de empresa no es un número válido: " + itemEmpresa,
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 8. Validar estado
        String estadoSeleccionado = (String) cboestado.getSelectedItem();
        if (estadoSeleccionado == null || estadoSeleccionado.equalsIgnoreCase("SELECCIONE")) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debe seleccionar un estado para el examen.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            cboestado.requestFocus();
            return;
        }

        Dpacientes dtsP = new Dpacientes();
        ApiPacientes funcP = new ApiPacientes();

        dtsP.setNombrePaciente(txtnombre.getText().trim());
        dtsP.setApellidoPaciente(txtapellido.getText().trim());
        int tipo = cbotipodocumento.getSelectedIndex();
        dtsP.setTipoIdentificacion(cbotipodocumento.getItemAt(tipo).trim());
        dtsP.setIdentificacion(txtdocumento.getText().trim());

        String cantidad = txtedad.getText();
        String unidad = (String) cboTiempo.getSelectedItem();
        dtsP.setEdadPaciente(cantidad + " " + unidad);

        int Sexo = cbosexo.getSelectedIndex();
        dtsP.setSexoPaciente(cbosexo.getItemAt(Sexo).trim());
        dtsP.setDireccion(txtdireccion.getText().trim());
        dtsP.setTelefono(txttelefono.getText().trim());
        dtsP.setEmail(txtemail.getText().trim());

        Long idPacienteGenerado = null;

        // 👉 No existe: guardar normalmente
        if ("guardar".equals(accion)) {
            String respuesta = funcP.guardar(dtsP);
            System.out.println("Respuesta API: " + respuesta); // 👈 Ver qué llega realmente

            if (respuesta != null && respuesta.startsWith("{")) {
                try {
                    JsonObject json = JsonParser.parseString(respuesta).getAsJsonObject();
                    if (json.has("idPaciente")) {
                        idPacienteGenerado = json.get("idPaciente").getAsLong();
                        txtidpacientes.setText(String.valueOf(idPacienteGenerado));
                        JOptionPane.showMessageDialog(null, "Registrado satisfactoriamente");
                    } else {
                        JOptionPane.showMessageDialog(null, "JSON no contiene idPaciente: " + respuesta);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error parseando JSON: " + e.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(null, "Respuesta inválida del servidor: " + respuesta);
            }
        }

        // VALIDACIÓN PRINCIPAL PARA REGISTRO DE EXAMEN
        // 1. Validar paciente (ID obligatorio)
        if (txtidpacientes.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debe buscar y seleccionar un paciente para continuar.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtidpacientes.requestFocus();
            return;
        }

        // ✅ ¡TODAS LAS VALIDACIONES PASARON! Ahora creamos el objeto Dexamen
        Dexamen dts = new Dexamen();
        ApiExamen func = new ApiExamen();

        dts.setIdEmpleado(Long.valueOf(lblid_empleado.getText().trim()));
        dts.setIdPaciente(Long.valueOf(txtidpacientes.getText().trim()));
        dts.setIdEmpresa(Long.valueOf(cbocodigo_empresa.getSelectedItem().toString().trim()));
        String idEstudioTexto = txtid_estudio.getText().trim();
        dts.setIdEstudio(idEstudioTexto.isEmpty() ? null : Long.valueOf(idEstudioTexto));
        dts.setConsecutivo(txtConsecutivo_pa.getText().trim());
        // Fecha actual
        dts.setFecha(LocalDateTime.now());
        String tipoes = (String) cbo_tipo_estudio.getSelectedItem();
        dts.setTipoEstudioEx(tipoes);
        String desestudio = (String) cbo_nombre_estudio.getSelectedItem();
        dts.setDesEstudio(desestudio);
        // Diagnóstico (opcional, pero lo dejamos vacío si está vacío)
        dts.setDiagnostico(txtDIA.getText().trim());

        // Valores monetarios (si vienen vacíos, los ponemos a 0 o null según tu lógica)
        try {
            dts.setValorEstudio(new BigDecimal(txtValor_Estudio.getText().trim()));
        } catch (NumberFormatException | NullPointerException e) {
            dts.setValorEstudio(null); // O puedes poner BigDecimal.ZERO si prefieres
        }

        try {
            dts.setPorcentaje(new BigDecimal(txtporcentage.getText().trim()));
        } catch (NumberFormatException | NullPointerException e) {
            dts.setPorcentaje(null);
        }

        try {
            dts.setDescuento(new BigDecimal(txtdescuento.getText().trim()));
        } catch (NumberFormatException | NullPointerException e) {
            dts.setDescuento(null);
        }

        try {
            dts.setCuotaModerada(new BigDecimal(txtcuota_moderada.getText().trim()));
        } catch (NumberFormatException | NullPointerException e) {
            dts.setCuotaModerada(null);
        }

        dts.setOtroConcepto(txtotro_concepto.getText().trim());

        try {
            dts.setValorConcepto(new BigDecimal(txtvalor_concepto.getText().trim()));
        } catch (NumberFormatException | NullPointerException e) {
            dts.setValorConcepto(null);
        }

        try {
            dts.setValorTotal(new BigDecimal(txtvalor_total.getText().trim()));
        } catch (NumberFormatException | NullPointerException e) {
            dts.setValorTotal(null);
        }

        // Estado (asumiendo que es String, como "ACTIVO", "PENDIENTE", etc.)
        dts.setEstado(estadoSeleccionado);

        // Guardar
        if ("guardar".equals(accion)) {
            String Respuesta = func.guardar(dts);
            if (Respuesta != null && Respuesta.startsWith("{") && Respuesta.endsWith("}")) {
                JOptionPane.showMessageDialog(null, "Registro guardado satisfactoriamente.");
                mostrarExamenes();
                ApiEstudios estudio = new ApiEstudios();
                estudio.llenarCboEstudiosDesc(cbo_nombre_estudio);// examen
                limpiar();

            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar: " + Respuesta, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }


    }//GEN-LAST:event_btnGuardarExamenActionPerformed

    private void txtfechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtfechaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtfechaActionPerformed

    private void cajaBuscarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cajaBuscarKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            String nombreCompleto = cajaBuscar.getText().trim();

            if (nombreCompleto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresa un nombre de paciente.");
                return;
            }

            ApiPacientes api = new ApiPacientes(); // Tu clase ya existente
            Dpacientes paciente = api.buscarPacientePorNombreCompleto(nombreCompleto);

            if (paciente != null) {
                // Llenar todos los campos
                txtidpacientes.setText(String.valueOf(paciente.getIdPaciente()));
                txtnombre.setText(paciente.getNombrePaciente());
                txtapellido.setText(paciente.getApellidoPaciente());
                txttelefono.setText(paciente.getTelefono());
                txtdocumento.setText(paciente.getIdentificacion());
                cbotipodocumento.setSelectedItem(paciente.getTipoIdentificacion());
                txtedad.setText(paciente.getEdadPaciente());
                cbosexo.setSelectedItem(paciente.getSexoPaciente());
                txtdireccion.setText(paciente.getDireccion());
                txtemail.setText(paciente.getEmail());

            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el paciente solicitado.");
            }
        }
    }//GEN-LAST:event_cajaBuscarKeyPressed

    private void jLabel35MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel35MouseClicked
        // TODO add your handling code here:

    }//GEN-LAST:event_jLabel35MouseClicked

    private void jLabel35MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel35MouseEntered
        // TODO add your handling code here:
        // Crear un JLabel con texto en negrita y fondo blanco
        JLabel mensaje = new JLabel("<html><b>El campo de búsqueda permite localizar al paciente<br> ingresando su número de documento.</b></html>");

        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_jLabel35MouseEntered

    private void jLabel36MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel36MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel36MouseClicked

    private void jLabel36MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel36MouseEntered
        // TODO add your handling code here:
        // Crear un JLabel con texto en negrita y fondo blanco
        JLabel mensaje = new JLabel("<html><b>El campo de búsqueda permite localizar al paciente<br> ingresando su nombre.</b></html>");

        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_jLabel36MouseEntered

    private void cboNombre_EmpresasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cboNombre_EmpresasMouseClicked
        // TODO add your handling code here:

    }//GEN-LAST:event_cboNombre_EmpresasMouseClicked

    private void cboNombre_EmpresasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboNombre_EmpresasActionPerformed

        ApiEmpresas api = new ApiEmpresas();

        String seleccionado = (String) cboNombre_Empresas.getSelectedItem();
        if (seleccionado != null && !seleccionado.equalsIgnoreCase("SELECCIONE UNA EMPRESA")) {
            try {
                // Buscar empresa pasando null como ID y el nombre seleccionado
                Dempresas empresa = api.buscar(null, seleccionado);

                if (empresa != null) {
                    cbocodigo_empresa.setSelectedItem(empresa.getIdEmpresa().toString());
                    cboNombre_Empresas.setSelectedItem(empresa.getNombreEmpresa());
                    txttipo_empresa_pa.setText(empresa.getTipoEmpresa());
                    txttarifa_empresa_pa.setText(empresa.getCodTarifa());
                } else {
                    JOptionPane.showMessageDialog(null, "Empresa no encontrada");
                }

            } catch (HeadlessException ex) {
                JOptionPane.showMessageDialog(null, "Error al buscar empresa: " + ex.getMessage());
            }
        }


    }//GEN-LAST:event_cboNombre_EmpresasActionPerformed

    private void jLabel37MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel37MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel37MouseClicked

    private void jLabel37MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel37MouseEntered
        JLabel mensaje = new JLabel("<html><b>Selecciona de la lista una de las empresa</b></html>");
        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);

    }//GEN-LAST:event_jLabel37MouseEntered

    private void btnguardarEstudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarEstudioActionPerformed
        // TODO add your handling code here:

        if (cbotipo_estudio.getSelectedItem().toString().equals("SELECCIONAR")) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar tipo de la estudio", "Advertencia", JOptionPane.WARNING_MESSAGE);
            cbotipo_empresas.requestFocus();
            return;
        }
        if (txtDescripcion.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar una descripcion", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtDescripcion.requestFocus();
            return;
        }
        Destudios dts = new Destudios();
        ApiEstudios func = new ApiEstudios();

        int tipo = cbotipo_estudio.getSelectedIndex();
        dts.setTipoEstudio(cbotipo_estudio.getItemAt(tipo));

        dts.setDescripcion(txtDescripcion.getText().trim());
        dts.setTextoNormal(txtObservacion.getText().trim());
        BigDecimal valor = new BigDecimal(txtValor_Estudio.getText().trim());
        dts.setValor(valor);

        if (accion.equals("guardar")) {

            String respuesta = func.guardar(dts);
            if (respuesta.startsWith("{")) {
                JOptionPane.showMessageDialog(null, "Registrado satisfactoriamente");
                mostrarEstudio();
                limpiar();
                llenarCombobox();
            }
        }
    }//GEN-LAST:event_btnguardarEstudioActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        if (cbotipo_estudio.getSelectedItem().toString().equals("Seleccionar")) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar tipo de la estudio", "Advertencia", JOptionPane.WARNING_MESSAGE);
            cbotipo_empresas.requestFocus();
            return;
        }
        if (txtDescripcion.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar una descripcion", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtDescripcion.requestFocus();
            return;
        }
        Destudios dts = new Destudios();
        ApiEstudios func = new ApiEstudios();

        int tipo = cbotipo_estudio.getSelectedIndex();
        dts.setTipoEstudio(cbotipo_estudio.getItemAt(tipo));

        dts.setDescripcion(txtDescripcion.getText().trim());
        dts.setTextoNormal(txtObservacion.getText().trim());
        BigDecimal valor = new BigDecimal(txtValor_Estudio.getText().trim());
        dts.setValor(valor);

        if (accion1.equals("editar")) {
            dts.setIdEstudio(Long.valueOf(txtidestudio.getText()));
            if (func.actualizar(dts)) {
                JOptionPane.showMessageDialog(null, "Editado satisfactoriamente");
                mostrarEstudio();
                limpiar();
                btnguardarEstudio.setEnabled(true);
            }
        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void tablaestudioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaestudioMouseClicked
        // TODO add your handling code here:
        btnguardarEstudio.setEnabled(false);
        btnEliminarEstudio.setEnabled(true);
        accion1 = "editar";

        int fila = tablaestudio.rowAtPoint(evt.getPoint());

        txtidestudio.setText(tablaestudio.getValueAt(fila, 0).toString());
        cbotipo_estudio.setSelectedItem(tablaestudio.getValueAt(fila, 1).toString());
        txtDescripcion.setText(tablaestudio.getValueAt(fila, 2).toString());
        txtObservacion.setText(tablaestudio.getValueAt(fila, 3).toString());
        txtValor_Estudio.setText(tablaestudio.getValueAt(fila, 4).toString());
    }//GEN-LAST:event_tablaestudioMouseClicked

    private void btnEliminarEstudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEstudioActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = tablaestudio.getSelectedRow(); // cambia "tablaEmpresas" por el nombre real de tu JTable
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debes seleccionar un registro en la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!txtidestudio.getText().equals("")) {
            int confirmacion = JOptionPane.showConfirmDialog(rootPane, "Estás seguro de Eliminar el registro?", "Confirmar", 2);

            if (confirmacion == 0) {
                ApiEstudios func = new ApiEstudios();
                Destudios dts = new Destudios();

                dts.setIdEstudio(Long.valueOf(txtidestudio.getText()));
                func.eliminar(dts);
                mostrarEstudio();

            }

        }
    }//GEN-LAST:event_btnEliminarEstudioActionPerformed

    private void btnEliminarEstudio1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEstudio1ActionPerformed
        // TODO add your handling code here:
        limpiar();
        btnguardarEstudio.setEnabled(true);
    }//GEN-LAST:event_btnEliminarEstudio1ActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed

        // Crear diálogo de carga
        JDialog dialog = new JDialog();
        dialog.setUndecorated(true);
        dialog.setSize(300, 140); // Un poco más alto para el texto
        dialog.setLocationRelativeTo(null);
        dialog.setLayout(new BorderLayout());

        // Imagen: GIF animado
        ImageIcon icon = new ImageIcon(getClass().getResource("/consultorio/imagenes/Gesnnova.gif"));
        JLabel label = new JLabel(icon, JLabel.CENTER);

        // 🟢 Texto del porcentaje (solo texto, sin barra)
        JLabel progressLabel = new JLabel("0% completado");
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        progressLabel.setForeground(new Color(60, 60, 80));
        progressLabel.setHorizontalAlignment(JLabel.CENTER);

        // Texto de estado
        JLabel statusLabel = new JLabel("Iniciando actualización...");
        statusLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        statusLabel.setForeground(new Color(90, 90, 90));
        statusLabel.setHorizontalAlignment(JLabel.CENTER);

        // Agregar al diálogo
        dialog.add(label, BorderLayout.CENTER);
        dialog.add(progressLabel, BorderLayout.SOUTH);     // ← Solo texto del %
        dialog.add(statusLabel, BorderLayout.PAGE_END);    // ← Texto de acción

        dialog.setVisible(true);

        // Tarea con progreso
        SwingWorker<Void, String> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                int totalSteps = 12;
                int step = 0;

                // 👇 Cada paso actualiza el porcentaje y el estado
                step++;
                publish(step + "% completado | " + "Cargando datos principales...");
                mostrar();
                step++;
                publish(step + "% completado | " + "Actualizando exámenes...");
                mostrarExamenes();
                step++;
                publish(step + "% completado | " + "Actualizando empresas...");
                mostrarEmpresas();
                step++;
                publish(step + "% completado | " + "Actualizando estudios...");
                mostrarEstudio();
                step++;
                publish(step + "% completado | " + "Cargando tarifas...");
                mostrarTarifa();
                step++;
                publish(step + "% completado | " + "Cargando tarifas de estudio...");
                mostrarTarifa_estudio();
                step++;
                publish(step + "% completado | " + "Actualizando consultas...");
                mostrarConsultas();
                step++;
                publish(step + "% completado | " + "Configurando tablas...");
                configurarTabla();
                step++;
                publish(step + "% completado | " + "Limpiando formularios...");
                limpiar();
                step++;
                publish(step + "% completado | " + "Llenando combos...");
                llenarCombobox();
                step++;
                publish(step + "% completado | " + "Actualizando fechas...");
                fecha();
                step++;
                publish(step + "% completado | " + "Finalizando...");
                AutoCompleteDecoreitor();
                AutoCompleteDecoreitorCBO();
                FiltrarBusqueda();
                tablaconsultasEmpresa.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                // Recibe el último mensaje: "75% completado | Actualizando exámenes..."
                String last = chunks.get(chunks.size() - 1);
                String[] parts = last.split(" \\| ", 2); // Divide en: [porcentaje] | [estado]

                if (parts.length >= 2) {
                    progressLabel.setText(parts[0]);     // Ej: "75% completado"
                    statusLabel.setText(parts[1]);       // Ej: "Actualizando exámenes..."
                }
            }

            @Override
            protected void done() {
                dialog.dispose();
            }
        };

        worker.execute();


    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnguardarTarifaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarTarifaActionPerformed
        // TODO add your handling code here:
        if (txtTipo_Tarifa.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar nombre de la empresa", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtTipo_Tarifa.requestFocus();
            return;
        }
        if (txtDescripcion_Tarifa.getText().length() == 0) {
            JOptionPane.showMessageDialog(rootPane, "Debes ingresar nombre de la empresa", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txtDescripcion_Tarifa.requestFocus();
            return;
        }
        Dtarifas dts = new Dtarifas();
        ApiTarifa func = new ApiTarifa();

        dts.setTipoTarifa(txtTipo_Tarifa.getText().trim());
        dts.setDescripcion(txtDescripcion_Tarifa.getText().trim());

        if (accion.equals("guardar")) {
            String Respuesta = func.guardar(dts);
            try {
                if (Respuesta.startsWith("{")) {
                    JOptionPane.showMessageDialog(null, "Registrado satisfactoriamente");
                    mostrarTarifa();
                    limpiar();
                }
            } catch (HeadlessException ex) {
                Logger.getLogger(Panel_Principal.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_btnguardarTarifaActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
        Dtarifas dts = new Dtarifas();
        ApiTarifa func = new ApiTarifa();

        dts.setTipoTarifa(txtTipo_Tarifa.getText().trim());
        dts.setDescripcion(txtDescripcion_Tarifa.getText().trim());

        if (accion1.equals("editar")) {
            dts.setIdTarifa(Long.valueOf(txtid_tarifas.getText()));
            if (func.actualizar(dts)) {
                JOptionPane.showMessageDialog(null, "Editado satisfactoriamente");
                mostrarTarifa();
                limpiar();
                btnguardarTarifa.setEnabled(true);
            }
        }
    }//GEN-LAST:event_jButton9ActionPerformed

    private void btnEliminarTarifaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarTarifaActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = tablatarifas.getSelectedRow(); // cambia "tablaEmpresas" por el nombre real de tu JTable
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debes seleccionar un registro en la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!txtid_tarifas.getText().equals("")) {
            int confirmacion = JOptionPane.showConfirmDialog(rootPane, "Estás seguro de Eliminar el registro?", "Confirmar", 2);

            if (confirmacion == 0) {
                Dtarifas dts = new Dtarifas();
                ApiTarifa func = new ApiTarifa();

                dts.setIdTarifa(Long.valueOf(txtid_tarifas.getText()));
                func.eliminar(dts);
                mostrarTarifa();
                limpiar();

            }

        }
    }//GEN-LAST:event_btnEliminarTarifaActionPerformed

    private void btnEliminarEstudio5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEstudio5ActionPerformed
        // TODO add your handling code here:
        limpiar();
        btnguardarTarifa.setEnabled(true);
    }//GEN-LAST:event_btnEliminarEstudio5ActionPerformed

    private void txtDescripcion_TarifaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDescripcion_TarifaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDescripcion_TarifaActionPerformed

    private void txtTipo_TarifaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTipo_TarifaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTipo_TarifaActionPerformed

    private void txtid_tarifasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtid_tarifasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtid_tarifasActionPerformed

    private void tablatarifasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablatarifasMouseClicked
        // TODO add your handling code here:
        btnguardarTarifa.setEnabled(false);
        btnEliminarTarifa.setEnabled(true);
        accion1 = "editar";

        int fila = tablatarifas.rowAtPoint(evt.getPoint());

        txtid_tarifas.setText(tablatarifas.getValueAt(fila, 0).toString());
        txtTipo_Tarifa.setText(tablatarifas.getValueAt(fila, 1).toString());
        txtDescripcion_Tarifa.setText(tablatarifas.getValueAt(fila, 2).toString());

    }//GEN-LAST:event_tablatarifasMouseClicked

    private void cbo_nombre_estudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_nombre_estudioActionPerformed

    }//GEN-LAST:event_cbo_nombre_estudioActionPerformed

    private void btnexportarPDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexportarPDFActionPerformed
        try {
            int filaSeleccionada = tablaExamen.getSelectedRow();
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(rootPane,
                        "Debes seleccionar un registro en la tabla",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String nombrePDF = txtnombre.getText().trim() + " " + txtapellido.getText().trim();
            if (nombrePDF.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un nombre para el archivo.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String idExamenStr = txtid_examen.getText().trim();
            if (idExamenStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el ID del examen.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Long idExamen = Long.valueOf(idExamenStr);

            // Llamar a tu API Spring Boot (simulación aquí)
            ApiExamen apiExamen = new ApiExamen();
            Dexamen examen = apiExamen.obtenerExamenPorId(idExamen);

            List<Dexamen> lista = new ArrayList<>();
            lista.add(examen);

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(lista);

            // Parámetros adicionales (ejemplo: firma/logo)
            Map<String, Object> parametros = new HashMap<>();

            // ✅ Usamos InputStream porque el parámetro está declarado como java.io.InputStream
            InputStream firma = getClass().getResourceAsStream("/consultorio/imagenes/DraAstrid.jpg");
            if (firma != null) {
                parametros.put("Firma", firma);
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la imagen de la firma en los recursos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }

            String reportePath = new File("").getAbsolutePath() + "/src/main/java/reportes/Resultado.jrxml";
            JasperReport report = JasperCompileManager.compileReport(reportePath);

            JasperPrint print = JasperFillManager.fillReport(report, parametros, dataSource);

            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar reporte");
            fileChooser.setSelectedFile(new File(nombrePDF + ".pdf"));

            int userSelection = fileChooser.showSaveDialog(this);
            if (userSelection != JFileChooser.APPROVE_OPTION) {
                return;
            }

            File archivoSalida = fileChooser.getSelectedFile();
            if (!archivoSalida.getName().toLowerCase().endsWith(".pdf")) {
                archivoSalida = new File(archivoSalida.getAbsolutePath() + ".pdf");
            }

            JasperExportManager.exportReportToPdfFile(print, archivoSalida.getAbsolutePath());

            if (archivoSalida.exists()) {
                Desktop.getDesktop().open(archivoSalida);
            }

        } catch (HeadlessException | IOException | NumberFormatException | JRException e) {
            JOptionPane.showMessageDialog(this, "Error al generar PDF: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_btnexportarPDFActionPerformed

    private void jLabel43MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel43MouseEntered
        // TODO add your handling code here:
        JLabel mensaje = new JLabel("<html><b>El campo Buscar permite realizar busquedas en la tabla con cualquier tipo de parametro CONSECUTIVO, NOMBRE, DOCUMENTO</b></html>");

        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_jLabel43MouseEntered

    private void jLabel44MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel44MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel44MouseClicked

    private void jLabel44MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel44MouseEntered
        // TODO add your handling code here:
        JLabel mensaje = new JLabel("<html><b>El campo Buscar permite realizar busquedas por NOMBRE de empresa</b></html>");

        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_jLabel44MouseEntered

    private void btnexportarPDF1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexportarPDF1ActionPerformed
        // TODO add your handling code here: try {
    }//GEN-LAST:event_btnexportarPDF1ActionPerformed


    private void btnExporteExcel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExporteExcel1ActionPerformed
        // TODO add your handling code here:
        Consultas exportar = new Consultas();
        exportar.exportarExcel(tablaconsultas);
    }//GEN-LAST:event_btnExporteExcel1ActionPerformed

    private void txtid_tarifas_estudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtid_tarifas_estudioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtid_tarifas_estudioActionPerformed

    private void tablatarifas_estudioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablatarifas_estudioMouseClicked
        // TODO add your handling code here:
        btnguardarTarifa_estudio.setEnabled(false);
        btnEliminarTarifa_estudio.setEnabled(true);
        accion1 = "editar";

        int fila = tablatarifas_estudio.rowAtPoint(evt.getPoint());

        txtid_tarifas_estudio.setText(tablatarifas_estudio.getValueAt(fila, 0).toString());
        cboTipo_Tarifa_Estudio.setSelectedItem(tablatarifas_estudio.getValueAt(fila, 1).toString());
        cbo_nombre_estudio1.setSelectedItem(tablatarifas_estudio.getValueAt(fila, 2).toString());
        cboTipo_Tarifa.setSelectedItem(tablatarifas_estudio.getValueAt(fila, 3).toString());
        txtValor.setText(tablatarifas_estudio.getValueAt(fila, 4).toString());

    }//GEN-LAST:event_tablatarifas_estudioMouseClicked

    private void btnguardarTarifa_estudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarTarifa_estudioActionPerformed
        // TODO add your handling code here:
        if (cboTipo_Tarifa_Estudio.getSelectedItem().toString().equals("SELECCIONAR")) {
            JOptionPane.showMessageDialog(rootPane, "Debes seleccionar un tipo de estudio", "Advertencia", JOptionPane.WARNING_MESSAGE);
            cboTipo_Tarifa_Estudio.requestFocus();
            return;
        }
        if (cboTipo_Tarifa.getSelectedItem().toString().equals("SELECCIONE UN ESTUDIO")) {
            JOptionPane.showMessageDialog(rootPane, "Debes seleccionar un tipo de tarifa", "Advertencia", JOptionPane.WARNING_MESSAGE);
            cboTipo_Tarifa.requestFocus();
            return;
        }
        if (cbo_nombre_estudio1.getSelectedItem().toString().equals("SELECCIONAR")) {
            JOptionPane.showMessageDialog(rootPane, "Debes seleccionar un tipo de estudio", "Advertencia", JOptionPane.WARNING_MESSAGE);
            cbo_nombre_estudio1.requestFocus();
            return;
        }

        DtarifaEstudio dts = new DtarifaEstudio();
        ApiTarifaEstudio func = new ApiTarifaEstudio();
        int tarifaEstudio = cboTipo_Tarifa_Estudio.getSelectedIndex();
        dts.setTipoEstudio(cboTipo_Tarifa_Estudio.getItemAt(tarifaEstudio).trim());
        int tipo_estudio = cbo_nombre_estudio1.getSelectedIndex();
        dts.setDesEstudio(cbo_nombre_estudio1.getItemAt(tipo_estudio).trim());
        int tarifaEstudio1 = cboTipo_Tarifa.getSelectedIndex();
        dts.setTipoTarifa(cboTipo_Tarifa.getItemAt(tarifaEstudio1).trim());
        try {
            dts.setValor(new BigDecimal(txtValor.getText().trim()));
        } catch (NumberFormatException | NullPointerException e) {
            dts.setValor(null);
        }

        if (accion.equals("guardar")) {
            try {
                String Respuesta = func.guardar(dts);
                if (Respuesta.startsWith("{")) {
                    JOptionPane.showMessageDialog(null, "Registrado satisfactoriamente");
                    mostrarTarifa_estudio();
                    limpiar();
                }
            } catch (HeadlessException ex) {
                Logger.getLogger(Panel_Principal.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_btnguardarTarifa_estudioActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        // TODO add your handling code here:
        if (cboTipo_Tarifa_Estudio.getSelectedItem().toString().equals("SELECCIONAR")) {
            JOptionPane.showMessageDialog(rootPane, "Debes seleccionar un tipo de estudio", "Advertencia", JOptionPane.WARNING_MESSAGE);
            cboTipo_Tarifa_Estudio.requestFocus();
            return;
        }
        if (cboTipo_Tarifa.getSelectedItem().toString().equals("SELECCIONE UN ESTUDIO")) {
            JOptionPane.showMessageDialog(rootPane, "Debes seleccionar un tipo de tarifa", "Advertencia", JOptionPane.WARNING_MESSAGE);
            cboTipo_Tarifa.requestFocus();
            return;
        }
        if (cbo_nombre_estudio1.getSelectedItem().toString().equals("SELECCIONAR")) {
            JOptionPane.showMessageDialog(rootPane, "Debes seleccionar un tipo de estudio", "Advertencia", JOptionPane.WARNING_MESSAGE);
            cbo_nombre_estudio1.requestFocus();
            return;
        }
        DtarifaEstudio dts = new DtarifaEstudio();
        ApiTarifaEstudio func = new ApiTarifaEstudio();

        int tarifaEstudio = cboTipo_Tarifa_Estudio.getSelectedIndex();
        dts.setTipoEstudio(cboTipo_Tarifa_Estudio.getItemAt(tarifaEstudio).trim());

        int tipo_estudio = cbo_nombre_estudio1.getSelectedIndex();
        dts.setDesEstudio(cbo_nombre_estudio1.getItemAt(tipo_estudio).trim());

        int tarifaEstudio1 = cboTipo_Tarifa.getSelectedIndex();
        dts.setTipoTarifa(cboTipo_Tarifa.getItemAt(tarifaEstudio1).trim());
        try {
            dts.setValor(new BigDecimal(txtValor.getText().trim()));
        } catch (NumberFormatException | NullPointerException e) {
            dts.setValor(null);
        }

        if (accion1.equals("editar")) {
            dts.setIdTarifaEstudio(Long.valueOf(txtid_tarifas_estudio.getText()));
            if (func.actualizar(dts)) {
                JOptionPane.showMessageDialog(null, "Editado satisfactoriamente");
                mostrarTarifa_estudio();
                limpiar();
                btnguardarTarifa_estudio.setEnabled(true);
            }
        }
    }//GEN-LAST:event_jButton10ActionPerformed

    private void btnEliminarTarifa_estudioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarTarifa_estudioActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = tablatarifas_estudio.getSelectedRow(); // cambia "tablaEmpresas" por el nombre real de tu JTable
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debes seleccionar un registro en la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!txtid_tarifas_estudio.getText().equals("")) {
            int confirmacion = JOptionPane.showConfirmDialog(rootPane, "Estás seguro de Eliminar el registro?", "Confirmar", 2);

            if (confirmacion == 0) {
                DtarifaEstudio dts = new DtarifaEstudio();
                ApiTarifaEstudio func = new ApiTarifaEstudio();

                dts.setIdTarifaEstudio(Long.valueOf(txtid_tarifas_estudio.getText()));
                func.eliminar(dts);
                mostrarTarifa_estudio();
                limpiar();

            }

        }
    }//GEN-LAST:event_btnEliminarTarifa_estudioActionPerformed

    private void NuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NuevoActionPerformed
        // TODO add your handling code here:
        limpiar();
        btnguardarTarifa_estudio.setEnabled(true);
    }//GEN-LAST:event_NuevoActionPerformed

    private void jLabel51MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel51MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel51MouseClicked

    private void jLabel51MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel51MouseEntered
        // TODO add your handling code here:
        JLabel mensaje = new JLabel("<html><b>El campo de buscaqueda permite buscar el la tabla <br> con cualquier dato de las columnas</b></html>");

        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_jLabel51MouseEntered

    private void jLabel52MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel52MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel52MouseClicked

    private void jLabel52MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel52MouseEntered
        // TODO add your handling code here:
        JLabel mensaje = new JLabel("<html><b>El campo de buscaqueda permite buscar el la tabla <br> con cualquier dato de las columnas</b></html>");

        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_jLabel52MouseEntered

    private void jLabel53MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel53MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel53MouseClicked

    private void jLabel53MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel53MouseEntered
        // TODO add your handling code here:
        JLabel mensaje = new JLabel("<html><b>El campo de buscaqueda permite buscar el la tabla <br> con cualquier dato de las columnas</b></html>");

        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_jLabel53MouseEntered

    private void jLabel62MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel62MouseEntered
        // TODO add your handling code here:
        JLabel mensaje = new JLabel("<html><b>El campo de buscaqueda permite buscar el la tabla <br> con cualquier dato de las columnas</b></html>");
        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_jLabel62MouseEntered

    private void cbo_nombre_estudio1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_nombre_estudio1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_nombre_estudio1ActionPerformed

    private void cbo_nombre_estudioKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cbo_nombre_estudioKeyPressed
//        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
//            try {
//                String seleccionado = (String) cbo_nombre_estudio.getSelectedItem();
//
//                ApiEstudios api = new ApiEstudios();
//                Destudios estudio = api.buscar(null, seleccionado);
//
//                if (estudio != null && estudio.getIdEstudio() != null) {
//                    // ✅ Sí existe → cargamos los datos
//                    txtid_estudio.setText(estudio.getIdEstudio().toString());
//                    cbo_tipo_estudio.setSelectedItem(estudio.getTipoEstudio());
//                    txtdiagnostico.setText(estudio.getTextoNormal());
//                } else {
//                    // ❌ No existe → preguntamos al usuario si quiere registrarlo
//                    int opcion = JOptionPane.showConfirmDialog(
//                            null,
//                            "El estudio '" + seleccionado + "' no está registrado.\n¿Desea registrarlo ahora?",
//                            "Estudio no encontrado",
//                            JOptionPane.YES_NO_OPTION,
//                            JOptionPane.QUESTION_MESSAGE
//                    );
//
//                    if (opcion == JOptionPane.YES_OPTION) {
//                        int index = estilo_Pestañas.indexOfComponent(PanelEstudio);
//                        if (index != -1) {
//                            estilo_Pestañas.setSelectedIndex(index);
//                        } else {
//                            JOptionPane.showMessageDialog(rootPane,
//                                    "No se encontró el panel de estudios en las pestañas.",
//                                    "Error", JOptionPane.ERROR_MESSAGE);
//                        }
//                    }
//                }
//
//            } catch (HeadlessException ex) {
//                JOptionPane.showMessageDialog(null, "Error al buscar estudio: " + ex.getMessage());
//            }
//        }

    }//GEN-LAST:event_cbo_nombre_estudioKeyPressed

    private void ayudaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ayudaMouseEntered
        JLabel mensaje = new JLabel("<html>Presiona <b>ENTER</b> para bucar un diagnostico de este tipo de estudio</html>");

        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_ayudaMouseEntered

    private void txtporcentageKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtporcentageKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            try {
                // Obtener el valor total del estudio
                double valor = Double.parseDouble(txt_valor_estudio.getText().replace(",", ""));

                // Obtener el porcentaje ingresado
                double porcentaje = Double.parseDouble(txtporcentage.getText().replace(",", ""));

                // Calcular el valor del descuento
                double valorPorcentaje = porcentaje * valor / 100;

                // Mostrar el valor del descuento en el campo txtdescuento, con formato
                txtdescuento.setText(formatoMiles.format(valorPorcentaje));

                // Calcular el valor total después del descuento
                double resta = valor - valorPorcentaje;

                // Mostrar el nuevo valor total con formato
                txtvalor_total.setText(formatoMiles.format(resta));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error al calcular el porcentaje. Verifique los valores ingresados.");
            }
        }


    }//GEN-LAST:event_txtporcentageKeyPressed

    private void txtdescuentoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtdescuentoKeyPressed
        // TODO add your handling code here:

    }//GEN-LAST:event_txtdescuentoKeyPressed

    private void txtcuota_moderadaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtcuota_moderadaKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            try {
                double descuento = Double.parseDouble(txtdescuento.getText().replace(",", ""));
                double cuo_moderada = Double.parseDouble(txtcuota_moderada.getText().replace(",", ""));

                double suma = descuento + cuo_moderada;
                txtvalor_total.setText(formatoMiles.format(suma));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Erro al calcular el porcentaje");
            }

        }

    }//GEN-LAST:event_txtcuota_moderadaKeyPressed

    private void txtvalor_totalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtvalor_totalKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            try {
                double descuento = Double.parseDouble(txtdescuento.getText().replace(",", ""));
                double cuo_moderada = Double.parseDouble(txtcuota_moderada.getText().replace(",", ""));

                double suma = descuento + cuo_moderada;
                txtvalor_total.setText(Double.toString(suma));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Erro al calcular el porcentaje");
            }

        }
    }//GEN-LAST:event_txtvalor_totalKeyPressed

    private void jLabel37MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel37MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel37MouseExited

    private void jLabel36MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel36MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel36MouseExited

    private void jLabel35MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel35MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel35MouseExited

    private void ayudaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ayudaMouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_ayudaMouseExited

    private void jLabel43MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel43MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel43MouseExited

    private void jLabel51MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel51MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel51MouseExited

    private void jLabel44MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel44MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel44MouseExited

    private void jLabel52MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel52MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel52MouseExited

    private void jLabel53MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel53MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel53MouseExited

    private void jLabel62MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel62MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel62MouseExited

    private void jLabel63MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel63MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel63MouseClicked

    private void jLabel63MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel63MouseEntered
        // TODO add your handling code here:
        JLabel mensaje = new JLabel("<html>Los parametros permiten buscar cualquier dato en la tabla Ejemplo por fecha (DD/MM/YYYY) <br> puedes"
                + "                        omiitir el dia y bucar solo por mes. Ó si prefieres puedes buscar por otro tipo de dato, como EMPRESA</html>");

        mensaje.setOpaque(true);
        mensaje.setBackground(new Color(204, 255, 204));
        mensaje.setForeground(Color.BLACK);
        mensaje.setBorder(BorderFactory.createLineBorder(new Color(204, 255, 204)));
        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setSize(mensaje.getPreferredSize());

        ayudaWindow = new JWindow();
        ayudaWindow.getContentPane().add(mensaje);
        ayudaWindow.pack();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - ayudaWindow.getWidth()) / 2;
        int y = (screenSize.height - ayudaWindow.getHeight()) / 2;
        ayudaWindow.setLocation(x, y);

        ayudaWindow.setVisible(true);
    }//GEN-LAST:event_jLabel63MouseEntered

    private void jLabel63MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel63MouseExited
        // TODO add your handling code here:
        if (ayudaWindow != null) {
            ayudaWindow.setVisible(false);
            ayudaWindow.dispose();
            ayudaWindow = null;
        }
    }//GEN-LAST:event_jLabel63MouseExited

    private void btnExporteExcel2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExporteExcel2ActionPerformed
        // TODO add your handling code here:
        Consulta_Por_Empresa Exportar = new Consulta_Por_Empresa();
        Exportar.exportarExcel(tablaconsultasEmpresa);

    }//GEN-LAST:event_btnExporteExcel2ActionPerformed

    private void cbo_nombre_Empresa_ConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_nombre_Empresa_ConsultaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_nombre_Empresa_ConsultaActionPerformed

    private void cbo_nombre_Empresa_ConsultaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cbo_nombre_Empresa_ConsultaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_nombre_Empresa_ConsultaKeyPressed

    private void cbo_Tipo_Estudio_ConsulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Tipo_Estudio_ConsulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Tipo_Estudio_ConsulaActionPerformed

    private void cbo_Tipo_Estudio_ConsulaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cbo_Tipo_Estudio_ConsulaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Tipo_Estudio_ConsulaKeyPressed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        Consulta_Por_Empresa consulta = new Consulta_Por_Empresa();

        try {
            consulta.exportar(
                    txtFechaInicial.getText().trim(),
                    txtFechaFinal.getText().trim(),
                    cbo_Tipo_Estudio_Consula.getSelectedItem().toString(),
                    cbo_nombre_Empresa_Consulta.getSelectedItem().toString(),
                    tablaconsultasEmpresa
            );
        } catch (MalformedURLException ex) {
            Logger.getLogger(Panel_Principal.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void txtFechaInicialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFechaInicialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFechaInicialActionPerformed

    private void btnEliminarEstudio2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEstudio2ActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = tablaExamen.getSelectedRow(); // cambia "tablaEmpresas" por el nombre real de tu JTable
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(rootPane,
                    "Debes seleccionar un registro en la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!txtid_examen.getText().equals("")) {
            int confirmacion = JOptionPane.showConfirmDialog(rootPane, "Estás seguro de Eliminar el registro?", "Confirmar", 2);

            if (confirmacion == 0) {
                ApiExamen func = new ApiExamen();
                Dexamen dts = new Dexamen();

                dts.setIdExamen(Long.valueOf(txtid_examen.getText()));
                func.eliminar(dts);
                mostrarExamenes();

            }

        }
    }//GEN-LAST:event_btnEliminarEstudio2ActionPerformed

    private void cbocodigo_empresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbocodigo_empresaActionPerformed
        ApiEmpresas api = new ApiEmpresas();

        String seleccionado = (String) cbocodigo_empresa.getSelectedItem();
        if (seleccionado != null && !seleccionado.equals("0")) {
            try {
                Long idEmpresa = Long.valueOf(seleccionado);

                // Buscar empresa pasando el ID y null como nombre
                Dempresas empresa = api.buscar(idEmpresa, null);

                if (empresa != null) {
                    cbocodigo_empresa.setSelectedItem(empresa.getIdEmpresa().toString());
                    cboNombre_Empresas.setSelectedItem(empresa.getNombreEmpresa());
                    txttipo_empresa_pa.setText(empresa.getTipoEmpresa());
                    txttarifa_empresa_pa.setText(empresa.getCodTarifa());
                } else {
                    JOptionPane.showMessageDialog(null, "Empresa no encontrada");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }


    }//GEN-LAST:event_cbocodigo_empresaActionPerformed

    private void btneditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneditarActionPerformed
        // TODO add your handling code here:

//        limpiar();
//        accion = "guardar";
        ListaPacientes paceintes = new ListaPacientes();
        paceintes.setExtendedState(JFrame.NORMAL);
        paceintes.requestFocus();
        paceintes.toFront();
        paceintes.setVisible(true);
    }//GEN-LAST:event_btneditarActionPerformed

    private void txtapellidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtapellidoActionPerformed
        // TODO add your handling code here:
        txtapellido.transferFocus();
    }//GEN-LAST:event_txtapellidoActionPerformed

    private void txtnombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnombreActionPerformed

    private void txtnombreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtnombreKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnombreKeyPressed

    private void btnActualizar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizar1ActionPerformed
        // TODO add your handling code here:
        limpiar();
        btnGuardarExamen.setEnabled(true);
        accion = "guardar";
        // Quitar selección de la tabla
        tablaExamen.clearSelection();

    }//GEN-LAST:event_btnActualizar1ActionPerformed

    private void tablaExamenMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaExamenMouseReleased
        // TODO add your handling code here: 


    }//GEN-LAST:event_tablaExamenMouseReleased

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            // Tema inicial
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException ignored) {
        }

        SwingUtilities.invokeLater(() -> new Panel_Principal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Examenes;
    private javax.swing.JButton Nuevo;
    private javax.swing.JPanel PanelAvanzado;
    private javax.swing.JPanel PanelEstudio;
    private javax.swing.JPanel Panel_Estudio;
    private javax.swing.JTextField TxtvalorEStudio;
    private javax.swing.JLabel ayuda;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnActualizar1;
    private javax.swing.JButton btnCorreo;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEditarEmp;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnEliminarEmepresa;
    private javax.swing.JButton btnEliminarEstudio;
    private javax.swing.JButton btnEliminarEstudio1;
    private javax.swing.JButton btnEliminarEstudio2;
    private javax.swing.JButton btnEliminarEstudio5;
    private javax.swing.JButton btnEliminarTarifa;
    private javax.swing.JButton btnEliminarTarifa_estudio;
    private javax.swing.JButton btnExporteExcel1;
    private javax.swing.JButton btnExporteExcel2;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnGuardarEmp;
    private javax.swing.JButton btnGuardarExamen;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btneditar;
    private javax.swing.JButton btnexportarPDF;
    private javax.swing.JButton btnexportarPDF1;
    private javax.swing.JButton btnguardarEstudio;
    private javax.swing.JButton btnguardarTarifa;
    private javax.swing.JButton btnguardarTarifa_estudio;
    public static javax.swing.JTextField cajaBuscar;
    private javax.swing.JComboBox<String> cboNombre_Empresas;
    public static javax.swing.JComboBox<String> cboTiempo;
    private javax.swing.JComboBox<String> cboTipo_Tarifa;
    private javax.swing.JComboBox<String> cboTipo_Tarifa_Estudio;
    private javax.swing.JComboBox<String> cbo_Tipo_Estudio_Consula;
    private javax.swing.JComboBox<String> cbo_nombre_Empresa_Consulta;
    private javax.swing.JComboBox<String> cbo_nombre_estudio;
    private javax.swing.JComboBox<String> cbo_nombre_estudio1;
    private javax.swing.JComboBox<String> cbo_tipo_estudio;
    private javax.swing.JComboBox cboacceso_empleado;
    private javax.swing.JComboBox<String> cbocod_tarifa;
    private javax.swing.JComboBox<String> cbocodigo_empresa;
    private javax.swing.JComboBox<String> cboestado;
    private javax.swing.JComboBox cboestado_empleado;
    public static javax.swing.JComboBox<String> cbosexo;
    private javax.swing.JComboBox<String> cbotipo_documento;
    private javax.swing.JComboBox<String> cbotipo_empresas;
    private javax.swing.JComboBox<String> cbotipo_estudio;
    public static javax.swing.JComboBox<String> cbotipodocumento;
    private consultorio.Diseño.Estilo_Pestañas estilo_Pestañas;
    private consultorio.Diseño.Estilo_Pestañas estilo_Pestañas2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane9;
    public static javax.swing.JLabel lblAcceso;
    private javax.swing.JLabel lblTotalRegistroConsultas;
    private javax.swing.JLabel lblTotalRegistroConsultas1;
    private javax.swing.JLabel lblTotalRegistroEmpresas;
    private javax.swing.JLabel lblTotalRegistroTarifa;
    private javax.swing.JLabel lblTotalRegistroTarifa_Estudio;
    private javax.swing.JLabel lblTotalRegistros;
    public static javax.swing.JLabel lblestado;
    public static javax.swing.JLabel lblid_empleado;
    public static javax.swing.JLabel lblnombre;
    private javax.swing.JLabel lbltotalregistro;
    private javax.swing.JTable tablaEmpresas;
    private javax.swing.JTable tablaExamen;
    private javax.swing.JTable tablaconsultas;
    private javax.swing.JTable tablaconsultasEmpresa;
    private javax.swing.JTable tablaestudio;
    private javax.swing.JTable tablalistadoEmpleado;
    private javax.swing.JTable tablatarifas;
    private javax.swing.JTable tablatarifas_estudio;
    private javax.swing.JTextField txt1parametro;
    private javax.swing.JTextField txt2parametro;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtBuscarEmpresa;
    private javax.swing.JTextField txtBuscarEstudio;
    private javax.swing.JTextField txtBuscarTarifa;
    private javax.swing.JTextField txtBuscarTarifa_estdio;
    private javax.swing.JTextField txtConsecutivo_pa;
    private javax.swing.JTextArea txtDIA;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtDescripcion_Tarifa;
    private javax.swing.JTextField txtFechaFinal;
    private javax.swing.JTextField txtFechaInicial;
    private javax.swing.JTextArea txtObservacion;
    private javax.swing.JTextField txtTipo_Tarifa;
    private javax.swing.JTextField txtValor;
    private javax.swing.JTextField txtValor_Estudio;
    private javax.swing.JTextField txt_documento;
    private javax.swing.JTextField txt_valor_estudio;
    public static javax.swing.JTextField txtapellido;
    private javax.swing.JTextField txtapellidos;
    private javax.swing.JTextField txtbuscarPacientes;
    private javax.swing.JTextField txtcuota_moderada;
    private javax.swing.JTextField txtdescuento;
    public static javax.swing.JTextField txtdireccion;
    private javax.swing.JTextField txtdireccion_empleado;
    public static javax.swing.JTextField txtdocumento;
    public static javax.swing.JTextField txtedad;
    public static javax.swing.JTextField txtemail;
    private javax.swing.JTextField txtemail_empleado;
    private javax.swing.JTextField txtfecha;
    private javax.swing.JTextField txtid_empleado;
    private javax.swing.JTextField txtid_empresas;
    private javax.swing.JTextField txtid_estudio;
    private javax.swing.JTextField txtid_examen;
    private javax.swing.JTextField txtid_tarifas;
    private javax.swing.JTextField txtid_tarifas_estudio;
    private javax.swing.JTextField txtidestudio;
    public static javax.swing.JTextField txtidpacientes;
    private javax.swing.JTextField txtlogin_empleado;
    public static javax.swing.JTextField txtnombre;
    private javax.swing.JTextField txtnombre_empresas;
    private javax.swing.JTextField txtnombres;
    private javax.swing.JTextField txtotro_concepto;
    private javax.swing.JPasswordField txtpassword_empleado;
    private javax.swing.JTextField txtporcentage;
    private javax.swing.JTextField txttarifa_empresa_pa;
    public static javax.swing.JTextField txttelefono;
    private javax.swing.JTextField txttelefono_empleado;
    private javax.swing.JTextField txttipo_empresa_pa;
    private javax.swing.JTextField txtvalor_concepto;
    private javax.swing.JTextField txtvalor_total;
    // End of variables declaration//GEN-END:variables

}
