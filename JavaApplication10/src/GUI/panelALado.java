package GUI;

import java.awt.*;
import javax.swing.*;

public class panelALado extends JPanel {

    public Color azul = new Color(0, 170, 234);
    public JPanel pArriba, pAbajo;
    public JButton  bInsertar, bTabla, bFondoHoja, bSaltoPag, bEliminar, bReemplazar;
    public JButton bImprimir;

    public panelALado() {
        setBackground(azul);
        setLayout(new BorderLayout());
        add(panelArriba(), BorderLayout.NORTH);
        add(panelAbajo(),BorderLayout.SOUTH);
    }

    public JPanel panelArriba() {
        pArriba = new JPanel();
        pArriba.setBackground(azul);
        pArriba.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridy=0;
        ImageIcon iinsertar = new ImageIcon(getClass().getResource("/Imagenes/insertar.png"));
        bInsertar=new JButton(iinsertar);
        pArriba.add(bInsertar, gbc);
        gbc.gridy=3;
        ImageIcon itabla = new ImageIcon(getClass().getResource("/Imagenes/tabla.png"));
        bTabla=new JButton(itabla);
        pArriba.add(bTabla, gbc);
        gbc.gridy=4;
        ImageIcon ifondo = new ImageIcon(getClass().getResource("/Imagenes/fondoColor.png"));
        bFondoHoja=new JButton(ifondo);
        pArriba.add(bFondoHoja, gbc);
        gbc.gridy=5;
        ImageIcon isalto = new ImageIcon(getClass().getResource("/Imagenes/saltoPagina.png"));
        bSaltoPag=new JButton(isalto);
        pArriba.add(bSaltoPag, gbc);
        gbc.gridy=6;
        ImageIcon ireemplazar = new ImageIcon(getClass().getResource("/Imagenes/reemplazar.png"));
        bReemplazar=new JButton(ireemplazar);
        pArriba.add(bReemplazar, gbc);
        gbc.gridy=7;
        ImageIcon iborrar = new ImageIcon(getClass().getResource("/Imagenes/eliminar.png"));
        bEliminar=new JButton(iborrar);
        JButton []arrbtn=new JButton []{ bInsertar, bTabla, bFondoHoja, bSaltoPag, bEliminar, bReemplazar};
        for(JButton b: arrbtn){
            b.setBackground(Color.WHITE);
        }
        pArriba.add(bEliminar, gbc);
        return pArriba;
    }
    public JPanel panelAbajo(){
        pAbajo=new JPanel();
        pAbajo.setBackground(azul);
        pAbajo.setLayout(new FlowLayout());
        ImageIcon iimprimir = new ImageIcon(getClass().getResource("/Imagenes/imprimir.png"));
        bImprimir=new JButton(iimprimir);
        bImprimir.setBackground(Color.WHITE);
        pAbajo.add(bImprimir);
        return pAbajo;
    }
    
}
