
package consultorio.Diseño;

import javax.swing.ImageIcon;
import javax.swing.JFrame;


public class AplicarIcono {
     public static void icono(JFrame frame, String rutaIcono) {
        frame.setIconImage(new ImageIcon(frame.getClass().getResource(rutaIcono)).getImage());
    }
}
