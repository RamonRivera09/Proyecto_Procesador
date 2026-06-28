package GUI;
import java.awt.*;
import javax.swing.*;
public class panelBotones extends JPanel{
    public Color azul=new Color(0,170,234);
    public JPanel panel1, panel2, panel3;
    public JButton bGuardar, bGuardarC, bAbrir, bNegritas, bSubrayado, bDiagonal, bColoresF;
    public JButton bIzquierda, bDerecha, bCentro, bJustificado, bVinetas, bCopiar, bPegar, bCortar;
    public JMenuBar menuFuentes, menuFiguras;
    public JMenu fuentes, figuras;
    public JMenuItem arial, calibri, comic, consola, timesR, cuadrado, circulo, triangulo;
    panelBotones(){
        setBackground(azul);
        setLayout(new BorderLayout());
        add(Panel1(), BorderLayout.WEST);
        add(Panel2(), BorderLayout.CENTER);
        add(Panel3(), BorderLayout.EAST);
    }
    public JPanel Panel1(){
        panel1=new JPanel();
        panel1.setBackground(azul);
        panel1.setLayout(new GridBagLayout());
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(5, 5, 5, 5);
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.fill=GridBagConstraints.HORIZONTAL;
        ImageIcon iguardar = new ImageIcon(getClass().getResource("/Imagenes/Guardar.png"));
        bGuardar=new JButton(iguardar);
        bGuardar.setBackground(Color.WHITE);
        panel1.add(bGuardar, gbc);
        gbc.gridx=1;
        gbc.gridy=0;
        gbc.fill=GridBagConstraints.HORIZONTAL;
        ImageIcon iguardarc = new ImageIcon(getClass().getResource("/Imagenes/GuardarComo.png"));
        bGuardarC=new JButton(iguardarc);
        bGuardarC.setBackground(Color.WHITE);
        panel1.add(bGuardarC, gbc);
        gbc.gridx=2;
        ImageIcon iabrir = new ImageIcon(getClass().getResource("/Imagenes/Abrir.png"));
        bAbrir=new JButton(iabrir);
        bAbrir.setBackground(Color.WHITE);
        panel1.add(bAbrir, gbc);
        return panel1;
    }
    public JPanel Panel2(){
        panel2=new JPanel();
        panel2.setBackground(azul);
        panel2.setLayout(new GridBagLayout());
        arial=new JMenuItem("Arial");
        calibri=new JMenuItem("Calibri");
        timesR=new JMenuItem("Times New Roman");
        comic=new JMenuItem("Comic Sans MS");
        consola=new JMenuItem("Consola");
        JMenuItem []arrMenu=new JMenuItem [] {calibri, arial, timesR, comic, consola};
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(3, 3, 3, 3);
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.fill=GridBagConstraints.HORIZONTAL;
        menuFuentes=new JMenuBar();
        ImageIcon ifiguras = new ImageIcon(getClass().getResource("/Imagenes/figura.png"));
        fuentes=new JMenu("Fuentes");
        for(JMenuItem f:arrMenu){
            fuentes.add(f);
        }
        menuFuentes.add(fuentes);
        gbc.gridwidth=4;
        panel2.add(menuFuentes, gbc);
        gbc.gridwidth=1;
        gbc.gridy=1;
        bNegritas=new JButton("N");
        bNegritas.setFont(new Font("Arial", Font.BOLD, 10));
        panel2.add(bNegritas, gbc);
        gbc.gridx=1;
        bSubrayado=new JButton("_");
        panel2.add(bSubrayado, gbc);
        gbc.gridx=2;
        bDiagonal=new JButton("K");
        bDiagonal.setFont(new Font("Arial", Font.ITALIC, 11));
        panel2.add(bDiagonal, gbc);
        gbc.gridx=3;
        bColoresF=new JButton("A");
        bColoresF.setForeground(Color.RED);
        panel2.add(bColoresF, gbc);
        return panel2;
    }
    public JPanel Panel3(){
        panel3=new JPanel();
        panel3.setBackground(azul);
        panel3.setLayout(new GridBagLayout());
        GridBagConstraints gbc =new GridBagConstraints();
        gbc.insets=new Insets(10, 5, 10, 5);
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.fill=GridBagConstraints.HORIZONTAL;
        cuadrado=new JMenuItem ("Cuadrado");
        circulo=new JMenuItem("Círculo");
        triangulo=new JMenuItem("Triangulo");
        JMenuItem []arrFiguras=new JMenuItem[]{cuadrado, circulo, triangulo};
        menuFiguras=new JMenuBar();
        figuras=new JMenu("Figuras");
        for(JMenuItem f: arrFiguras){
            figuras.add(f);
        }
        menuFiguras.add(figuras);
        panel3.add(menuFiguras, gbc);
        ImageIcon icortar = new ImageIcon(getClass().getResource("/Imagenes/cortar.png"));
        bCortar=new JButton(icortar);
        ImageIcon iizquierda = new ImageIcon(getClass().getResource("/Imagenes/izquierda.png"));
        bIzquierda=new JButton (iizquierda);
        ImageIcon icentro = new ImageIcon(getClass().getResource("/Imagenes/centrado.png"));
        bCentro=new JButton (icentro);
        ImageIcon iderecha = new ImageIcon(getClass().getResource("/Imagenes/derecha.png"));
        bDerecha=new JButton (iderecha);
        ImageIcon ijustificado = new ImageIcon(getClass().getResource("/Imagenes/justificado.png"));
        bJustificado=new JButton (ijustificado);
        ImageIcon icopiar = new ImageIcon(getClass().getResource("/Imagenes/copiar.png"));
        bCopiar=new JButton (icopiar);
        ImageIcon ipegar = new ImageIcon(getClass().getResource("/Imagenes/pegar.png"));
        bPegar=new JButton (ipegar);
        ImageIcon ivinetas = new ImageIcon(getClass().getResource("/Imagenes/viñetas.png"));
        bVinetas=new JButton(ivinetas);
        JButton[] arrBotones=new JButton []{bVinetas, bCopiar, bPegar, bCortar,bIzquierda,bCentro, bDerecha, bJustificado};
        int c=1;
        for(JButton b : arrBotones){
            b.setBackground(Color.WHITE);
            gbc.gridx=c;
            panel3.add(b,gbc);
            c++;
        }
        return panel3;
    }
}
