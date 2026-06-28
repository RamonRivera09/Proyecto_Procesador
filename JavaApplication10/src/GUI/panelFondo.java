package GUI;

import java.awt.*;
import javax.swing.*;

public class panelFondo extends JPanel {

    public Color azul = new Color(0, 170, 234);
    public JPanel panel1, panel2;
    public JLabel lPalabras, lPaginas;
    public JButton bBuscar;
    public JTextField tBuscar;
    int palabras=0;
    int paginas=1;

    public panelFondo() {
        setBackground(azul);
        setLayout(new BorderLayout());
        add(Panel1(), BorderLayout.WEST);
        add(Panel2(), BorderLayout.EAST);
    }

    public JPanel Panel1() {
        panel1 = new JPanel();
        panel1.setBackground(azul);
        panel1.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        lPalabras = new JLabel("Palabras redactadas: "+palabras);
        lPalabras.setForeground(Color.WHITE);
        panel1.add(lPalabras, gbc);
        gbc.gridx = 1;
        gbc.insets = new Insets(5, 5, 5, 5);
        lPaginas = new JLabel("Páginas: "+paginas);
        lPaginas.setForeground(Color.WHITE);
        panel1.add(lPaginas, gbc);
        return panel1;
    }

    public JPanel Panel2() {
        panel2 = new JPanel();
        panel2.setBackground(azul);
        panel2.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        bBuscar = new JButton("Buscar");
        panel2.add(bBuscar, gbc);
        gbc.gridx=1;
        tBuscar=new JTextField(30);
        panel2.add(tBuscar, gbc);
        return panel2;
    }
}
