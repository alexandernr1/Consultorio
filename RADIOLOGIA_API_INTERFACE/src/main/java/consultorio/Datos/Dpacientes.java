package consultorio.Datos;

/**
 *
 * @author JEFE CIBERSEGURIDA
 */
public class Dpacientes {

    public Long idPaciente;
    public String nombrePaciente;
    public String apellidoPaciente;
    public String tipoIdentificacion;
    public String identificacion;
    public String edadPaciente;
    public String sexoPaciente;
    public String direccion;
    public String telefono;
    public String email;

    public Dpacientes() {
    }

    public Dpacientes(Long idPaciente, String nombrePaciente, String apellidoPaciente, String tipoIdentificacion, String identificacion, String edadPaciente, String sexoPaciente, String direccion, String telefono, String email) {
        this.idPaciente = idPaciente;
        this.nombrePaciente = nombrePaciente;
        this.apellidoPaciente = apellidoPaciente;
        this.tipoIdentificacion = tipoIdentificacion;
        this.identificacion = identificacion;
        this.edadPaciente = edadPaciente;
        this.sexoPaciente = sexoPaciente;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
    }

    public Long getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(Long idPaciente) {
        this.idPaciente = idPaciente;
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

    public String getEdadPaciente() {
        return edadPaciente;
    }

    public void setEdadPaciente(String edadPaciente) {
        this.edadPaciente = edadPaciente;
    }

    public String getSexoPaciente() {
        return sexoPaciente;
    }

    public void setSexoPaciente(String sexoPaciente) {
        this.sexoPaciente = sexoPaciente;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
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

}
