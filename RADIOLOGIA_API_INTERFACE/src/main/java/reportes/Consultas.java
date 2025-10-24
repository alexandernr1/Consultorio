package reportes;

import java.awt.Desktop;
import java.awt.HeadlessException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Consultas {

//    private final Cconexion mysql = new Cconexion();
//    private final Connection cn = mysql.establecerConexion();
    private String sSQL = "";
    public Integer totalregistros;

//    public DefaultTableModel Exportar(JTable tablaconsulta) {
//
//        DefaultTableModel model = (DefaultTableModel) tablaconsulta.getModel();
//        model.setRowCount(0); // Limpiar la tabla antes de llenarla
//
//        // Definir los títulos de la tabla
//        String[] titulos = {"NOMBRE P", "TIPO IDENTIFICACION","IDENTIFICACION", "EDAD", "SEXO", "DIRECCION", "TELEFONO", "EMAIL",
//            "CONSECUTIVO", "FECHA", "DIAGNOSTICO", "ALOR ESTUDIO", "PORCENTAJE", "DESCUENTO",
//            "CUOTA MODERADA", "OTRO CONCEPTO", "VALOR CONCEPTO", "VALOR TOTAL",  "TIPO_ESTUDIO", "ESCRIPCION",
//            "TEXTO NORMAL", "NOMBRE EMPRESA", "TIPO EMPRESA", "COD TARIFA"};
//
//        totalregistros = 0;
//        model.setColumnIdentifiers(titulos);
//
//        // Consulta SQL con parámetros
//        sSQL = "select p.nombre_paciente, p.apellido_paciente, p.tipo_identificacion, p.identificacion, p.edad_paciente, p.sexo_paciente, p.direccion, p.telefono, p.email, "
//                + "e.consecutivo, e.fecha, e.diagnostico, e.valor_estudio, e.porcentaje, e.descuento, e.cuota_moderada, e.otro_concepto, e.valor_concepto, e.valor_total, "
//                + "es.tipo_estudio, es.descripcion, es.texto_normal, "
//                + "em.nombre_empresa, em.tipo_empresa, em.cod_tarifa "
//                + "from examen e "
//                + "inner join paciente p on p.id_paciente = e.id_paciente "
//                + "inner join estudio es on es.id_estudio = e.id_estudio "
//                + "inner join empresa em on em.id_empresa = e.id_empresa "
//                + "order by e.id_examen desc ";
//
//        try (PreparedStatement pst = cn.prepareStatement(sSQL)) {
//            ResultSet rs = pst.executeQuery();
//
//            while (rs.next()) {
//                String[] registro = new String[24];
//
//                registro[0] = rs.getString("p.nombre_paciente") + " " + rs.getString("p.apellido_paciente");
//                registro[1] = rs.getString("p.tipo_identificacion");
//                registro[2] = rs.getString("p.identificacion");
//                registro[3] = rs.getString("p.edad_paciente");
//                registro[4] = rs.getString("p.sexo_paciente");
//                registro[5] = rs.getString("p.direccion");
//                registro[6] = rs.getString("p.telefono");
//                registro[7] = rs.getString("p.email");
//
//                registro[8] = rs.getString("e.consecutivo");
//                registro[9] = rs.getString("e.fecha");
//                registro[10] = rs.getString("e.diagnostico");
//                registro[11] = rs.getString("e.valor_estudio");
//                registro[12] = rs.getString("e.porcentaje");
//                registro[13] = rs.getString("e.descuento");
//                registro[14] = rs.getString("e.cuota_moderada");
//                registro[15] = rs.getString("e.otro_concepto");
//                registro[16] = rs.getString("e.valor_concepto");
//                registro[17] = rs.getString("e.valor_total");
//
//                registro[18] = rs.getString("es.tipo_estudio");
//                registro[19] = rs.getString("es.descripcion");
//                registro[20] = rs.getString("es.texto_normal");
//
//                registro[21] = rs.getString("em.nombre_empresa");
//                registro[22] = rs.getString("em.tipo_empresa");
//                registro[23] = rs.getString("em.cod_tarifa");
//
//                totalregistros++;
//                model.addRow(registro);
//            }
//            // Aplicar el sorter para permitir filtrado
//            TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
//            tablaconsulta.setRowSorter(sorter);
//
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "Error en la consulta: " + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
//        }
//
//        return model;
//    }

    public void openFile(String file) {
        try {
            File path = new File(file);
            Desktop.getDesktop().open(path);
        } catch (IOException ioe) {
            System.out.println(ioe);
        }

    }

    public void exportarExcel(JTable TablaPrepago) {
        try {
            JFileChooser jFileChooser = new JFileChooser();
            jFileChooser.showSaveDialog(TablaPrepago);
            File saveFile = jFileChooser.getSelectedFile();
            if (saveFile != null) {
                saveFile = new File(saveFile.toString() + ".xlsx");
                FileOutputStream out;
                try (XSSFWorkbook wb = new XSSFWorkbook()) {
                    Sheet sheet = wb.createSheet("Reporte");
                    Row rowCol = sheet.createRow(0);
                    // Crear una fuente personalizada
                    XSSFFont fuenteTitulo = new GeneradorFuente.Builder()
                            .setNombreFuente("Arial")
                            .setConNegrita(true)
                            .setTamanioFuente((short) 12)
                            .setColorDefecto(IndexedColors.WHITE.getIndex())
                            .build(wb);
                    // Crear un estilo personalizado
                    XSSFCellStyle estiloTitulo = new GeneradorEstilo.Builder()
                            .setFuente(fuenteTitulo)
                            .setColorDefecto(IndexedColors.BLUE_GREY.getIndex())
                            .setTipoPatron(FillPatternType.SOLID_FOREGROUND)
                            .setAlineacionHorizontal(HorizontalAlignment.CENTER)
                            .setAlineacionVertical(VerticalAlignment.CENTER)
                            .setBordeArriba(BorderStyle.THIN)
                            .setBordeAbajo(BorderStyle.THIN)
                            .setBordeDerecho(BorderStyle.THIN)
                            .setBordeIzquierdo(BorderStyle.THIN)
                            .build(wb);
                    // Aplicar estilo a los títulos
                    for (int i = 0; i < TablaPrepago.getColumnCount(); i++) {
                        Cell cell = rowCol.createCell(i);
                        cell.setCellValue(TablaPrepago.getColumnName(i));
                        cell.setCellStyle(estiloTitulo);
                    }   // Estilo para los datos
                    XSSFFont fuenteDatos = new GeneradorFuente.Builder()
                            .setNombreFuente("Calibri")
                            .setTamanioFuente((short) 12)
                            .build(wb);
                    XSSFCellStyle estiloDatos = new GeneradorEstilo.Builder()
                            .setFuente(fuenteDatos)
                            .setBordeArriba(BorderStyle.THIN)
                            .setBordeAbajo(BorderStyle.THIN)
                            .setBordeDerecho(BorderStyle.THIN)
                            .setBordeIzquierdo(BorderStyle.THIN)
                            .setAlineacionHorizontal(HorizontalAlignment.LEFT)
                            .setAlineacionVertical(VerticalAlignment.CENTER)
                            .build(wb);
                    // Llenar los datos
                    for (int j = 0; j < TablaPrepago.getRowCount(); j++) {
                        Row row = sheet.createRow(j + 1);
                        for (int k = 0; k < TablaPrepago.getColumnCount(); k++) {
                            Cell cell = row.createCell(k);
                            if (TablaPrepago.getValueAt(j, k) != null) {
                                cell.setCellValue(TablaPrepago.getValueAt(j, k).toString());
                            }
                            cell.setCellStyle(estiloDatos);
                        }
                    }   // Ajustar automáticamente el ancho de las columnas
                    for (int i = 0; i < TablaPrepago.getColumnCount(); i++) {
                        sheet.autoSizeColumn(i);
                    }   // Guardar el archivo
                    out = new FileOutputStream(new File(saveFile.toString()));
                    wb.write(out);
                }
                out.close();
                openFile(saveFile.toString());
            } else {
                JOptionPane.showMessageDialog(null, "Error al generar el archivo Excel");
            }
        } catch (HeadlessException | IOException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

}
