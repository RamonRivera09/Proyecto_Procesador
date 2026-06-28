
package GUI;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;

public class panelCentral extends JPanel {
    
    public Color gris = new Color(156, 156, 156);
    public JTextPane hoja;
    public JScrollPane scroll;
    
    // 1. NUEVA VARIABLE: Controla cuántas páginas están habilitadas
    public int limitePaginas = 1; 

    public panelCentral() {
        setLayout(new BorderLayout());

        hoja = new JTextPane() {
            @Override
            public Dimension getPreferredSize() {
                Dimension d = super.getPreferredSize();
                d.width = 680; 
                
                // 2. FORZAMOS EL TAMAÑO: La hoja medirá exactamente las páginas permitidas.
                // Ya no crecerá sola, dependerá estrictamente de esta variable.
                d.height = limitePaginas * 880; 
                return d;
            }
        };

        // 3. EL BLOQUEO: Escuchamos cada tecla que se presiona
        hoja.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                // Calculamos cuánto espacio quiere ocupar el texto realmente
                int alturaTexto = hoja.getUI().getPreferredSize(hoja).height;
                
                // Si el texto ya rebasó el límite de las hojas actuales
                // y la tecla presionada NO es la de borrar ('\b')...
                if (alturaTexto > (limitePaginas * 880) && e.getKeyChar() != '\b') {
                    e.consume(); // ¡Anulamos la tecla! No dejamos que se escriba.
                    Toolkit.getDefaultToolkit().beep(); // Hace el sonido de "error" de Windows/Mac
                }
            }
        });

        hoja.setBackground(Color.WHITE);
        hoja.setMargin(new Insets(79, 79, 79, 79)); 
        hoja.setBorder(BorderFactory.createEmptyBorder()); 

        // 2. Creamos el "escritorio" (fondo gris) que contendrá la hoja
        JPanel escritorio = new JPanel();
        escritorio.setBackground(gris);
        
        // Usamos GridBagLayout porque es excelente para mantener componentes centrados
        escritorio.setLayout(new GridBagLayout()); 
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(40, 20, 40, 20); // Espacio gris arriba, abajo y a los lados de la hoja
        
        // Agregamos la hoja al escritorio
        escritorio.add(hoja, gbc);

        // 3. Metemos el ESCRITORIO (no la hoja directamente) al JScrollPane
        scroll = new JScrollPane(escritorio);
        
        // Aceleramos un poco la rueda del ratón (por defecto en Java es muy lenta)
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        
        // Quitamos los bordes por defecto del scroll para que se vea más limpio
        scroll.setBorder(null);

        // 4. Agregamos el scroll al centro de nuestra clase principal
        add(scroll, BorderLayout.CENTER);
    }
    
    public JTextPane getHoja() {
        return hoja;
    }
}
