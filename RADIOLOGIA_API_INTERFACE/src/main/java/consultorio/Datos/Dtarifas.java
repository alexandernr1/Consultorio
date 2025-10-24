
package consultorio.Datos;


public class Dtarifas {
    
    public Long idTarifa;
    public String tipoTarifa;
    public String descripcion;

    public Dtarifas() {
    }

    public Dtarifas(Long idTarifa, String tipoTarifa, String descripcion) {
        this.idTarifa = idTarifa;
        this.tipoTarifa = tipoTarifa;
        this.descripcion = descripcion;
    }

    public Long getIdTarifa() {
        return idTarifa;
    }

    public void setIdTarifa(Long idTarifa) {
        this.idTarifa = idTarifa;
    }

    public String getTipoTarifa() {
        return tipoTarifa;
    }

    public void setTipoTarifa(String tipoTarifa) {
        this.tipoTarifa = tipoTarifa;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    
    
}
