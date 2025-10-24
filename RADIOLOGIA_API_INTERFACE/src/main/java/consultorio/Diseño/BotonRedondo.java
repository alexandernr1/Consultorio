
package consultorio.Diseño;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class BotonRedondo extends JButton {

    private Color colorNormal = new Color(153,204,255);
    private Color colorHover = new Color(102,153,255);
    private Color colorPresionado = new Color(20, 100, 200);
    private Color colorActual = colorNormal;

    public BotonRedondo(String texto) {
        super(texto);
        setOpaque(false);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setForeground(Color.BLACK);
        setBackground(colorNormal);
        setPreferredSize(new Dimension(60, 60));
        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.BOTTOM);

        // Eventos de mouse para hover y presionado
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                colorActual = colorHover;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                colorActual = colorNormal;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                colorActual = colorPresionado;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                colorActual = isRolloverEnabled() ? colorHover : colorNormal;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(colorActual);
        g2.fillOval(0, 0, getWidth(), getHeight());

        g2.dispose();

        // Para que se pinte el ícono y texto encima
        super.paintComponent(g);
    }
}

