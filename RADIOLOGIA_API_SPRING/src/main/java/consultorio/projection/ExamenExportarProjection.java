package consultorio.projection;

import java.math.BigDecimal;

public interface ExamenExportarProjection {

    String getNombrePaciente();

    String getFecha();

    String getDescripcion();

    String getNombreEmpresa();

    String getTipoEstudio();

    BigDecimal getValorEstudio();

    BigDecimal getPorcentaje();

    BigDecimal getDescuento();

    BigDecimal getCuotaModerada();

    String getOtroConcepto();

    BigDecimal getValorConcepto();

    BigDecimal getValorTotal();
}
