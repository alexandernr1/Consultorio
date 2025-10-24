
package consultorio.Datos;

import java.math.BigDecimal;


public class Destudios {
    
    public Long idEstudio;
    public String tipoEstudio;
    public String descripcion;
    public String textoNormal;
    public BigDecimal valor;

    public Destudios() {
    }

    public Destudios(Long idEstudio, String tipoEstudio, String descripcion, String textoNormal, BigDecimal valor) {
        this.idEstudio = idEstudio;
        this.tipoEstudio = tipoEstudio;
        this.descripcion = descripcion;
        this.textoNormal = textoNormal;
        this.valor = valor;
    }

    public Long getIdEstudio() {
        return idEstudio;
    }

    public void setIdEstudio(Long idEstudio) {
        this.idEstudio = idEstudio;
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

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    

  
    
    
}
