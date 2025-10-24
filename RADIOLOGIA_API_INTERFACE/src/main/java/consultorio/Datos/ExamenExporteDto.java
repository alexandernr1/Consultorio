package consultorio.Datos;

public class ExamenExporteDto {

    private String fecha;
    private String nombrePaciente;
    private String descripcion;
    private String nombreEmpresa;
    private String tipoEstudio;
    private String valorEstudio;
    private String porcentaje;
    private String descuento;
    private String cuotaModerada;
    private String otroConcepto;
    private String valorConcepto;
    private String valorTotal;

    public ExamenExporteDto(String fecha, String nombrePaciente, String descripcion, String nombreEmpresa, String tipoEstudio, String valorEstudio, String porcentaje, String descuento, String cuotaModerada, String otroConcepto, String valorConcepto, String valorTotal) {
        this.fecha = fecha;
        this.nombrePaciente = nombrePaciente;
        this.descripcion = descripcion;
        this.nombreEmpresa = nombreEmpresa;
        this.tipoEstudio = tipoEstudio;
        this.valorEstudio = valorEstudio;
        this.porcentaje = porcentaje;
        this.descuento = descuento;
        this.cuotaModerada = cuotaModerada;
        this.otroConcepto = otroConcepto;
        this.valorConcepto = valorConcepto;
        this.valorTotal = valorTotal;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTipoEstudio() {
        return tipoEstudio;
    }

    public void setTipoEstudio(String tipoEstudio) {
        this.tipoEstudio = tipoEstudio;
    }

    public String getValorEstudio() {
        return valorEstudio;
    }

    public void setValorEstudio(String valorEstudio) {
        this.valorEstudio = valorEstudio;
    }

    public String getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(String porcentaje) {
        this.porcentaje = porcentaje;
    }

    public String getDescuento() {
        return descuento;
    }

    public void setDescuento(String descuento) {
        this.descuento = descuento;
    }

    public String getCuotaModerada() {
        return cuotaModerada;
    }

    public void setCuotaModerada(String cuotaModerada) {
        this.cuotaModerada = cuotaModerada;
    }

    public String getOtroConcepto() {
        return otroConcepto;
    }

    public void setOtroConcepto(String otroConcepto) {
        this.otroConcepto = otroConcepto;
    }

    public String getValorConcepto() {
        return valorConcepto;
    }

    public void setValorConcepto(String valorConcepto) {
        this.valorConcepto = valorConcepto;
    }

    public String getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(String valorTotal) {
        this.valorTotal = valorTotal;
    }
    
    
}
