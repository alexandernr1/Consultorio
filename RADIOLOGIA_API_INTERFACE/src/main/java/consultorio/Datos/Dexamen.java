package consultorio.Datos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Dexamen {

    private Long idExamen;
    private Long idEmpleado;
    private Long idEstudio;
    private Long idPaciente;
    private Long idEmpresa;
    private String consecutivo;
    private LocalDateTime fecha; // o String si solo vas a mostrar
    private String diagnostico;
    private String tipoEstudioEx;
    private String desEstudio;
    private BigDecimal valorEstudio;
    private BigDecimal porcentaje;
    private BigDecimal descuento;
    private BigDecimal cuotaModerada;
    private String otroConcepto;
    private BigDecimal valorConcepto;
    private BigDecimal valorTotal;
    private String estado;

    // Datos del paciente
    private String nombrePaciente;
    private String apellidoPaciente;
    private String tipoIdentificacion;
    private String identificacion;
    private String edad;
    private String sexo;
    private String direccion;
    private String telefono;
    private String email;

    // Datos del estudio
    private String tipoEstudio;
    private String descripcion;
    private String textoNormal;

    // Datos de la empresa
    private String nombreEmpresa;
    private String tipoEmpresa;
    private String codTarifa;

    public Dexamen() {
    }

    public Dexamen(Long idExamen, Long idEmpleado, Long idEstudio, Long idPaciente, Long idEmpresa, String consecutivo, LocalDateTime fecha, String diagnostico, String tipoEstudioEx, String desEstudio, BigDecimal valorEstudio, BigDecimal porcentaje, BigDecimal descuento, BigDecimal cuotaModerada, String otroConcepto, BigDecimal valorConcepto, BigDecimal valorTotal, String estado, String nombrePaciente, String apellidoPaciente, String tipoIdentificacion, String identificacion, String edad, String sexo, String direccion, String telefono, String email, String tipoEstudio, String descripcion, String textoNormal, String nombreEmpresa, String tipoEmpresa, String codTarifa) {
        this.idExamen = idExamen;
        this.idEmpleado = idEmpleado;
        this.idEstudio = idEstudio;
        this.idPaciente = idPaciente;
        this.idEmpresa = idEmpresa;
        this.consecutivo = consecutivo;
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.tipoEstudioEx = tipoEstudioEx;
        this.desEstudio = desEstudio;
        this.valorEstudio = valorEstudio;
        this.porcentaje = porcentaje;
        this.descuento = descuento;
        this.cuotaModerada = cuotaModerada;
        this.otroConcepto = otroConcepto;
        this.valorConcepto = valorConcepto;
        this.valorTotal = valorTotal;
        this.estado = estado;
        this.nombrePaciente = nombrePaciente;
        this.apellidoPaciente = apellidoPaciente;
        this.tipoIdentificacion = tipoIdentificacion;
        this.identificacion = identificacion;
        this.edad = edad;
        this.sexo = sexo;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.tipoEstudio = tipoEstudio;
        this.descripcion = descripcion;
        this.textoNormal = textoNormal;
        this.nombreEmpresa = nombreEmpresa;
        this.tipoEmpresa = tipoEmpresa;
        this.codTarifa = codTarifa;
    }

  

    public Long getIdExamen() {
        return idExamen;
    }

    public void setIdExamen(Long idExamen) {
        this.idExamen = idExamen;
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Long getIdEstudio() {
        return idEstudio;
    }

    public void setIdEstudio(Long idEstudio) {
        this.idEstudio = idEstudio;
    }

    public Long getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(Long idPaciente) {
        this.idPaciente = idPaciente;
    }

    public Long getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(Long idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getConsecutivo() {
        return consecutivo;
    }

    public void setConsecutivo(String consecutivo) {
        this.consecutivo = consecutivo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getTipoEstudioEx() {
        return tipoEstudioEx;
    }

    public void setTipoEstudioEx(String tipoEstudioEx) {
        this.tipoEstudioEx = tipoEstudioEx;
    }

    public String getDesEstudio() {
        return desEstudio;
    }

    public void setDesEstudio(String desEstudio) {
        this.desEstudio = desEstudio;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public BigDecimal getValorEstudio() {
        return valorEstudio;
    }

    public void setValorEstudio(BigDecimal valorEstudio) {
        this.valorEstudio = valorEstudio;
    }

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public void setDescuento(BigDecimal descuento) {
        this.descuento = descuento;
    }

    public BigDecimal getCuotaModerada() {
        return cuotaModerada;
    }

    public void setCuotaModerada(BigDecimal cuotaModerada) {
        this.cuotaModerada = cuotaModerada;
    }

    public String getOtroConcepto() {
        return otroConcepto;
    }

    public void setOtroConcepto(String otroConcepto) {
        this.otroConcepto = otroConcepto;
    }

    public BigDecimal getValorConcepto() {
        return valorConcepto;
    }

    public void setValorConcepto(BigDecimal valorConcepto) {
        this.valorConcepto = valorConcepto;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getApellidoPaciente() {
        return apellidoPaciente;
    }

    public void setApellidoPaciente(String apellidoPaciente) {
        this.apellidoPaciente = apellidoPaciente;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipoEstudio() {
        return tipoEstudio;
    }

    public void setTipoEstudio(String tipoEstudio) {
        this.tipoEstudio = tipoEstudio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTextoNormal() {
        return textoNormal;
    }

    public void setTextoNormal(String textoNormal) {
        this.textoNormal = textoNormal;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTipoEmpresa() {
        return tipoEmpresa;
    }

    public void setTipoEmpresa(String tipoEmpresa) {
        this.tipoEmpresa = tipoEmpresa;
    }

    public String getCodTarifa() {
        return codTarifa;
    }

    public void setCodTarifa(String codTarifa) {
        this.codTarifa = codTarifa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}
