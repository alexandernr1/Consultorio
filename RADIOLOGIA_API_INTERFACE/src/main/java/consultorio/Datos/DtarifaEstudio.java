
package consultorio.Datos;

import java.math.BigDecimal;


public class DtarifaEstudio {
    
    public Long idTarifaEstudio;
    public String tipoEstudio;
    public String desEstudio;
    public String tipoTarifa;
    public BigDecimal Valor;

    public DtarifaEstudio() {
    }

    public DtarifaEstudio(Long idTarifaEstudio, String tipoEstudio, String desEstudio, String tipoTarifa, BigDecimal Valor) {
        this.idTarifaEstudio = idTarifaEstudio;
        this.tipoEstudio = tipoEstudio;
        this.desEstudio = desEstudio;
        this.tipoTarifa = tipoTarifa;
        this.Valor = Valor;
    }

    public Long getIdTarifaEstudio() {
        return idTarifaEstudio;
    }

    public void setIdTarifaEstudio(Long idTarifaEstudio) {
        this.idTarifaEstudio = idTarifaEstudio;
    }

    public String getTipoEstudio() {
        return tipoEstudio;
    }

    public void setTipoEstudio(String tipoEstudio) {
        this.tipoEstudio = tipoEstudio;
    }

    public String getDesEstudio() {
        return desEstudio;
    }

    public void setDesEstudio(String DesEstudio) {
        this.desEstudio = DesEstudio;
    }

    public String getTipoTarifa() {
        return tipoTarifa;
    }

    public void setTipoTarifa(String tipoTarifa) {
        this.tipoTarifa = tipoTarifa;
    }

 

    public BigDecimal getValor() {
        return Valor;
    }

    public void setValor(BigDecimal Valor) {
        this.Valor = Valor;
    }

 
    
    
}
