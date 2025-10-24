
package consultorio.Diseño;

import javax.swing.JFormattedTextField;
import javax.swing.text.MaskFormatter;
import java.text.ParseException;

public class CampoFecha extends JFormattedTextField {

    public CampoFecha() {
        super(crearMascara());
        this.setColumns(10); // Ancho del campo
    }

    // Método privado para crear la máscara dd/MM/yyyy
    @SuppressWarnings("CallToPrintStackTrace")
    private static MaskFormatter crearMascara() {
        MaskFormatter mascara = null;
        try {
            mascara = new MaskFormatter("####/##/##");
            mascara.setPlaceholderCharacter('_'); // Puedes cambiarlo a ' ' si prefieres
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return mascara;
    }
}
