package consultorio.Diseño;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class MayusculasFilter extends DocumentFilter {

    @Override
    public void insertString(FilterBypass fb, int offset, String text, AttributeSet attr)
            throws BadLocationException {
        if (text != null) {
            text = corregirTexto(text);
        }
        super.insertString(fb, offset, text, attr);
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
            throws BadLocationException {
        if (text != null) {
            text = corregirTexto(text);
        }
        super.replace(fb, offset, length, text, attrs);
    }

    @Override
    public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
        // Permite el borrado normal
        super.remove(fb, offset, length);
    }

    private String corregirTexto(String texto) {
        texto = texto.toUpperCase();
        texto = texto.replace("�", "");
        texto = texto.replace("Á", "A")
                     .replace("É", "E")
                     .replace("Í", "I")
                     .replace("Ó", "O")
                     .replace("Ú", "U");
        // Permite letras, números, Ñ, espacios, puntuación básica y saltos de línea
        texto = texto.replaceAll("[^A-Z0-9Ñ .,;:!?()\\-\\n]", "");
        return texto;
    }

}
