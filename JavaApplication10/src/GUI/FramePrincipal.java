package GUI;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.Element;
import javax.swing.text.MutableAttributeSet;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import javax.swing.text.StyledEditorKit;

public class FramePrincipal extends JFrame {

    private java.io.File archivoActual = null;
    public panelBotones panelbtn;
    public panelCentral pCentral;
    public panelFondo pSur;
    public panelALado pLado;

    public FramePrincipal() {
        configFrame();
        initComponents();
        darVidaABotones();
        setVisible(true);
    }

    public void configFrame() {
        setSize(new Dimension(1300, 700));
        setLocationRelativeTo(null);
        Image icon = new ImageIcon(getClass().getResource("/Imagenes/Icono.jpg")).getImage();
        setIconImage(icon);
        setTitle("Escribamos... (beta)");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    public void initComponents() {
        panelbtn = new panelBotones();
        add(panelbtn, BorderLayout.NORTH);
        pCentral = new panelCentral();
        add(pCentral, BorderLayout.CENTER);
        pSur = new panelFondo();
        add(pSur, BorderLayout.SOUTH);
        pLado = new panelALado();
        add(pLado, BorderLayout.WEST);
    }

    public void darVidaABotones() {

        panelbtn.bCopiar.addActionListener(e -> pCentral.hoja.copy());
        panelbtn.bPegar.addActionListener(e -> pCentral.hoja.paste());
        panelbtn.bCortar.addActionListener(e -> pCentral.hoja.cut());

        panelbtn.bNegritas.addActionListener(new StyledEditorKit.BoldAction());
        panelbtn.bDiagonal.addActionListener(new StyledEditorKit.ItalicAction());
        panelbtn.bSubrayado.addActionListener(new StyledEditorKit.UnderlineAction());

        panelbtn.bIzquierda.addActionListener(new StyledEditorKit.AlignmentAction("Izq", StyleConstants.ALIGN_LEFT));
        panelbtn.bCentro.addActionListener(new StyledEditorKit.AlignmentAction("Cen", StyleConstants.ALIGN_CENTER));
        panelbtn.bDerecha.addActionListener(new StyledEditorKit.AlignmentAction("Der", StyleConstants.ALIGN_RIGHT));
        panelbtn.bJustificado.addActionListener(new StyledEditorKit.AlignmentAction("Jus", StyleConstants.ALIGN_JUSTIFIED));

        panelbtn.bColoresF.addActionListener(e -> {
            Color colorSeleccionado = JColorChooser.showDialog(this, "Elige el color de la letra", Color.BLACK);
            if (colorSeleccionado != null) {
                MutableAttributeSet atributos = new SimpleAttributeSet();
                StyleConstants.setForeground(atributos, colorSeleccionado);
                pCentral.hoja.setCharacterAttributes(atributos, false);
            }
        });

        pLado.bFondoHoja.addActionListener(e -> {
            Color colorFondo = JColorChooser.showDialog(this, "Elige el color de la hoja", Color.WHITE);
            if (colorFondo != null) {
                pCentral.hoja.setBackground(colorFondo);
            }
        });

        pCentral.hoja.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                pCentral.hoja = (JTextPane) evt.getSource();
            }
        });

        pCentral.hoja.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                actualizarContadorGlobal();
            }

            public void removeUpdate(DocumentEvent e) {
                actualizarContadorGlobal();
            }

            public void changedUpdate(DocumentEvent e) {
                actualizarContadorGlobal();
            }
        });

        pSur.bBuscar.addActionListener(e -> {
            String palabraBuscada = pSur.tBuscar.getText().toLowerCase();
            String textoHoja = pCentral.hoja.getText().toLowerCase();

            if (palabraBuscada.isEmpty()) {
                return;
            }

            if (textoHoja.contains(palabraBuscada)) {
                JOptionPane.showMessageDialog(this, "¡La palabra '" + palabraBuscada + "' sí está en el documento!", "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Palabra no encontrada.", "Búsqueda", JOptionPane.WARNING_MESSAGE);
            }
        });
        panelbtn.arial.addActionListener(e -> cambiarFuente("Arial"));
        panelbtn.calibri.addActionListener(e -> cambiarFuente("Calibri"));
        panelbtn.comic.addActionListener(e -> cambiarFuente("Comic Sans MS"));
        panelbtn.consola.addActionListener(e -> cambiarFuente("Consolas"));
        panelbtn.timesR.addActionListener(e -> cambiarFuente("Times New Roman"));

        panelbtn.bVinetas.addActionListener(e -> aplicarVineta());

        pLado.bSaltoPag.addActionListener(e -> agregarNuevaHoja());

        pLado.bEliminar.addActionListener(e -> eliminarHojaActual());

        panelbtn.cuadrado.addActionListener(e -> insertarFigura("Cuadrado"));
        panelbtn.circulo.addActionListener(e -> insertarFigura("Círculo"));
        panelbtn.triangulo.addActionListener(e -> insertarFigura("Triángulo"));

        pLado.bInsertar.addActionListener(e -> insertarImagen());

        pLado.bTabla.addActionListener(e -> insertarTabla());

        pLado.bReemplazar.addActionListener(e -> reemplazarTexto());

        panelbtn.bGuardar.addActionListener(e -> guardar());
        panelbtn.bGuardarC.addActionListener(e -> guardarComo());
        panelbtn.bAbrir.addActionListener(e -> abrirArchivo());
        pLado.bImprimir.addActionListener(e -> exportarPDF());
    }

    public void reemplazarTexto() {
        JPanel panelInput = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField campoBuscar = new JTextField();
        JTextField campoReemplazar = new JTextField();

        panelInput.add(new JLabel("Palabra a buscar:"));
        panelInput.add(campoBuscar);
        panelInput.add(new JLabel("Reemplazar con:"));
        panelInput.add(campoReemplazar);

        int opcion = JOptionPane.showConfirmDialog(this, panelInput,
                "Buscar y Reemplazar", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcion == JOptionPane.OK_OPTION) {
            String palabraBuscar = campoBuscar.getText();
            String palabraReemplazar = campoReemplazar.getText();

            if (palabraBuscar.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El campo de búsqueda no puede estar vacío.");
                return;
            }

            try {
                StyledDocument doc = pCentral.hoja.getStyledDocument();
                String textoCompleto = doc.getText(0, doc.getLength());

                int pos = textoCompleto.lastIndexOf(palabraBuscar);
                int reemplazos = 0;

                while (pos >= 0) {
                    javax.swing.text.AttributeSet formato = doc.getCharacterElement(pos).getAttributes();

                    doc.remove(pos, palabraBuscar.length());

                    doc.insertString(pos, palabraReemplazar, formato);

                    reemplazos++;

                    pos = textoCompleto.lastIndexOf(palabraBuscar, pos - 1);
                }

                if (reemplazos > 0) {
                    JOptionPane.showMessageDialog(this, "¡Listo! Se realizaron " + reemplazos + " reemplazos.");
                } else {
                    JOptionPane.showMessageDialog(this, "No se encontró la palabra: '" + palabraBuscar + "'");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error al reemplazar el texto.");
            }
        }
    }

    public void cambiarFuente(String nombreFuente) {
        MutableAttributeSet atributos = new SimpleAttributeSet();

        StyleConstants.setFontFamily(atributos, nombreFuente);

        pCentral.hoja.setCharacterAttributes(atributos, false);

        pCentral.hoja.getInputAttributes().addAttributes(atributos);

        pCentral.hoja.requestFocus();
    }

    public void aplicarVineta() {
        try {
            StyledDocument doc = pCentral.hoja.getStyledDocument();
            int posicionCursor = pCentral.hoja.getCaretPosition();

            Element parrafo = doc.getParagraphElement(posicionCursor);
            int inicioParrafo = parrafo.getStartOffset();

            String textoParrafo = doc.getText(inicioParrafo, parrafo.getEndOffset() - inicioParrafo);

            if (textoParrafo.startsWith("• ")) {
                doc.remove(inicioParrafo, 2);
            } else {
                doc.insertString(inicioParrafo, "• ", null);
            }

            pCentral.hoja.requestFocus();

        } catch (BadLocationException ex) {
            System.out.println("Error al insertar la viñeta: " + ex.getMessage());
        }
    }

    public void agregarNuevaHoja() {
        JPanel escritorio = (JPanel) pCentral.scroll.getViewport().getView();

        JTextPane nuevaHoja = new JTextPane();
        nuevaHoja.setBackground(Color.WHITE);
        nuevaHoja.setMargin(new Insets(50, 50, 50, 50));
        nuevaHoja.setPreferredSize(new Dimension(680, 880));
        nuevaHoja.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        pCentral.hoja.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                verificarDesbordamiento();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                verificarDesbordamiento();
            }

            private void verificarDesbordamiento() {
                SwingUtilities.invokeLater(() -> {
                    int alturaTexto = pCentral.hoja.getPreferredSize().height;
                    int LIMITE_HOJA = 800; // Tu hoja mide 880, dejamos margen

                    if (alturaTexto > LIMITE_HOJA) {
                        try {
                            System.out.println("¡Alerta! El texto se salió de la hoja.");
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                });
            }
        });

        nuevaHoja.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                pCentral.hoja = (JTextPane) evt.getSource();
            }
        });

        nuevaHoja.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                actualizarContadorGlobal();
            }

            public void removeUpdate(DocumentEvent e) {
                actualizarContadorGlobal();
            }

            public void changedUpdate(DocumentEvent e) {
                actualizarContadorGlobal();
            }
        });

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 40, 20); // Margen de separación
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE; // Que se apile hacia abajo

        escritorio.add(nuevaHoja, gbc);

        escritorio.revalidate();
        escritorio.repaint();

        int totalPaginas = escritorio.getComponentCount();
        pSur.lPaginas.setText("Páginas: " + totalPaginas);

        nuevaHoja.requestFocus();
    }

    public void actualizarContadorGlobal() {
        JPanel escritorio = (JPanel) pCentral.scroll.getViewport().getView();
        int totalPalabras = 0;

        for (Component c : escritorio.getComponents()) {
            if (c instanceof JTextPane) {
                String texto = ((JTextPane) c).getText().trim();
                if (!texto.isEmpty()) {
                    totalPalabras += texto.split("\\s+").length;
                }
            }
        }
        pSur.lPalabras.setText("Palabras redactadas: " + totalPalabras);
    }

    public void eliminarHojaActual() {
        JPanel escritorio = (JPanel) pCentral.scroll.getViewport().getView();

        int indiceActual = -1;
        Component[] componentes = escritorio.getComponents();

        for (int i = 0; i < componentes.length; i++) {
            if (componentes[i] == pCentral.hoja) {
                indiceActual = i;
                break;
            }
        }

        if (indiceActual == 0) {
            JOptionPane.showMessageDialog(this,
                    "No puedes eliminar la primer página",
                    "Acción no permitida",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de que deseas eliminar esta página? Todo el contenido se perderá.",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (respuesta == JOptionPane.YES_OPTION) {
            escritorio.remove(pCentral.hoja);

            pCentral.hoja = (JTextPane) componentes[indiceActual - 1];
            pCentral.hoja.requestFocus();

            escritorio.revalidate();
            escritorio.repaint();

            actualizarContadorGlobal(); 
            pSur.lPaginas.setText("Páginas: " + escritorio.getComponentCount());
        }
    }

    class FiguraInteractiva extends JPanel {

        private String tipo;
        private boolean redimensionando = false;
        private boolean moviendo = false;
        private final int MARGEN = 12;
        private int anchoI, altoI, ratonIX, ratonIY, rX, rY;

        public FiguraInteractiva(String tipoFigura) {
            this.tipo = tipoFigura;
            Dimension inicial = new Dimension(100, 100);
            this.setPreferredSize(inicial);
            this.setMinimumSize(inicial);
            this.setOpaque(false);

            MouseAdapter controlador = new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    if (e.getX() >= getWidth() - MARGEN && e.getY() >= getHeight() - MARGEN) {
                        redimensionando = true;
                        anchoI = getWidth();
                        altoI = getHeight();
                        ratonIX = e.getXOnScreen();
                        ratonIY = e.getYOnScreen();
                    } else {
                        moviendo = true;
                        rX = e.getX();
                        rY = e.getY();
                        setCursor(new Cursor(Cursor.MOVE_CURSOR));
                    }
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    if (moviendo) {
                        // 1. Calculamos la posición exacta en la HOJA actual
                        Point pFinal = SwingUtilities.convertPoint(FiguraInteractiva.this, e.getPoint(), pCentral.hoja);

                        // 2. Buscamos el índice del texto más cercano
                        int pos = pCentral.hoja.viewToModel(pFinal);

                        if (pos >= 0) {
                            // 3. Movemos el cursor y RE-INSERTAMOS (esto evita que desaparezca)
                            pCentral.hoja.setCaretPosition(pos);
                            pCentral.hoja.insertComponent(FiguraInteractiva.this);
                        }
                    }
                    redimensionando = false;
                    moviendo = false;
                    setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                    pCentral.hoja.requestFocus(); // Regresar el foco al texto
                }

                @Override
                public void mouseDragged(MouseEvent e) {
                    if (redimensionando) {
                        // Estiramiento libre en X y Y
                        int nAncho = Math.max(30, anchoI + (e.getXOnScreen() - ratonIX));
                        int nAlto = Math.max(30, altoI + (e.getYOnScreen() - ratonIY));
                        actualizarTamaño(nAncho, nAlto);
                    } else if (moviendo) {
                        // Feedback visual mientras arrastras
                        Point p = SwingUtilities.convertPoint(FiguraInteractiva.this, e.getPoint(), pCentral.hoja);
                        setLocation(p.x - rX, p.y - rY);
                    }
                    repaint();
                }

                @Override
                public void mouseMoved(MouseEvent e) {
                    if (e.getX() >= getWidth() - MARGEN && e.getY() >= getHeight() - MARGEN) {
                        setCursor(new Cursor(Cursor.SE_RESIZE_CURSOR));
                    } else {
                        setCursor(new Cursor(Cursor.HAND_CURSOR));
                    }
                }
            };
            this.addMouseListener(controlador);
            this.addMouseMotionListener(controlador);
        }

        private void actualizarTamaño(int w, int h) {
            Dimension d = new Dimension(w, h);
            setPreferredSize(d);
            setMinimumSize(d);
            setSize(d);
            // Avisamos a la hoja que el "carácter" cambió de tamaño
            pCentral.hoja.revalidate();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color fondo = pCentral.hoja.getBackground();
            Color borde = (fondo.equals(Color.BLACK)) ? Color.WHITE : Color.BLACK;

            int w = Math.max(1, getWidth() - MARGEN);
            int h = Math.max(1, getHeight() - MARGEN);

            g2.setColor(fondo);
            dibujar(g2, w, h, true);
            g2.setStroke(new BasicStroke(2));
            g2.setColor(borde);
            dibujar(g2, w, h, false);

            // Cuadrito de control
            g2.setColor(new Color(120, 120, 120, 180));
            g2.fillRect(getWidth() - MARGEN, getHeight() - MARGEN, MARGEN, MARGEN);
        }

        private void dibujar(Graphics2D g2, int w, int h, boolean relleno) {
            if (tipo.equals("Cuadrado")) {
                if (relleno) {
                    g2.fillRect(0, 0, w, h);
                } else {
                    g2.drawRect(0, 0, w, h);
                }
            } else if (tipo.equals("Círculo")) {
                if (relleno) {
                    g2.fillOval(0, 0, w, h);
                } else {
                    g2.drawOval(0, 0, w, h);
                }
            } else if (tipo.equals("Triángulo")) {
                int[] x = {w / 2, 0, w};
                int[] y = {0, h, h};
                if (relleno) {
                    g2.fillPolygon(x, y, 3);
                } else {
                    g2.drawPolygon(x, y, 3);
                }
            }
        }
    }

    public void insertarFigura(String tipo) {
        FiguraInteractiva nuevaFigura = new FiguraInteractiva(tipo);
        // Insertamos en la hoja activa
        pCentral.hoja.insertComponent(nuevaFigura);
        pCentral.hoja.requestFocus();
    }

    class ImagenInteractiva extends JPanel {

        private Image imagen;
        private boolean redimensionando = false, moviendo = false;
        private final int MARGEN = 12;
        private int anchoI, altoI, ratonIX, ratonIY, rX, rY;

        public ImagenInteractiva(Image img) {
            this.imagen = img;
            Dimension inicial = new Dimension(200, 200);
            this.setPreferredSize(inicial);
            this.setMinimumSize(inicial);
            this.setOpaque(false);

            MouseAdapter controlador = new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    if (e.getX() >= getWidth() - MARGEN && e.getY() >= getHeight() - MARGEN) {
                        redimensionando = true;
                        anchoI = getWidth();
                        altoI = getHeight();
                        ratonIX = e.getXOnScreen();
                        ratonIY = e.getYOnScreen();
                    } else {
                        moviendo = true;
                        rX = e.getX();
                        rY = e.getY();
                        setCursor(new Cursor(Cursor.MOVE_CURSOR));
                    }
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    if (moviendo) {
                        Point pFinal = SwingUtilities.convertPoint(ImagenInteractiva.this, e.getPoint(), pCentral.hoja);
                        int pos = pCentral.hoja.viewToModel(pFinal);
                        if (pos >= 0) {
                            pCentral.hoja.setCaretPosition(pos);
                            pCentral.hoja.insertComponent(ImagenInteractiva.this);
                        }
                    }
                    redimensionando = false;
                    moviendo = false;
                    setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                    pCentral.hoja.requestFocus();
                }

                @Override
                public void mouseDragged(MouseEvent e) {
                    if (redimensionando) {
                        int nAncho = Math.max(40, anchoI + (e.getXOnScreen() - ratonIX));
                        int nAlto = Math.max(40, altoI + (e.getYOnScreen() - ratonIY));
                        Dimension d = new Dimension(nAncho, nAlto);
                        setPreferredSize(d);
                        setMinimumSize(d);
                        setSize(d);
                        pCentral.hoja.revalidate();
                    } else if (moviendo) {
                        Point p = SwingUtilities.convertPoint(ImagenInteractiva.this, e.getPoint(), pCentral.hoja);
                        setLocation(p.x - rX, p.y - rY);
                    }
                    repaint();
                }

                @Override
                public void mouseMoved(MouseEvent e) {
                    if (e.getX() >= getWidth() - MARGEN && e.getY() >= getHeight() - MARGEN) {
                        setCursor(new Cursor(Cursor.SE_RESIZE_CURSOR));
                    } else {
                        setCursor(new Cursor(Cursor.HAND_CURSOR));
                    }
                }
            };
            this.addMouseListener(controlador);
            this.addMouseMotionListener(controlador);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2.drawImage(imagen, 0, 0, getWidth() - MARGEN, getHeight() - MARGEN, this);
            g2.setColor(new Color(120, 120, 120, 180));
            g2.fillRect(getWidth() - MARGEN, getHeight() - MARGEN, MARGEN, MARGEN);
        }
    }

    public void insertarImagen() {
        // 1. Creamos el selector de archivos
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccionar Imagen");

        // Filtramos para que solo se vean imágenes
        selector.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Imágenes (jpg, png, gif)", "jpg", "jpeg", "png", "gif"));

        int resultado = selector.showOpenDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            try {
                // 2. Cargamos la imagen desde la ruta seleccionada
                String ruta = selector.getSelectedFile().getAbsolutePath();
                ImageIcon iconoOriginal = new ImageIcon(ruta);

                // 3. Creamos nuestro componente inteligente con la imagen
                ImagenInteractiva imgInterativa = new ImagenInteractiva(iconoOriginal.getImage());

                // 4. La inyectamos en el texto
                pCentral.hoja.insertComponent(imgInterativa);
                pCentral.hoja.requestFocus();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al cargar la imagen: " + e.getMessage());
            }
        }
    }
    class TablaInteractiva extends JPanel {

        private JTable tabla;

        public TablaInteractiva(int filas, int columnas) {
            setLayout(new BorderLayout());
            setOpaque(false);

            tabla = new JTable(filas, columnas);
            tabla.setGridColor(Color.GRAY);
            tabla.setShowGrid(true);
            tabla.setTableHeader(null);
            tabla.setRowHeight(30); // Altura mínima inicial

            // Aplicamos Editor y Renderer multilínea a todas las columnas
            for (int i = 0; i < tabla.getColumnCount(); i++) {
                tabla.getColumnModel().getColumn(i).setCellRenderer(new CeldaMultilineaRenderer());
                tabla.getColumnModel().getColumn(i).setCellEditor(new CeldaMultilineaEditor());
            }

            add(tabla, BorderLayout.CENTER);
            setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

            ajustarTamañoTabla();
        }

        // Método clave CORREGIDO: Ahora mira lo que escribes en vivo
        public void ajustarTamañoTabla() {
            int alturaTotalCeldas = 0;

            for (int fila = 0; fila < tabla.getRowCount(); fila++) {
                int alturaMaximaFila = 30; // Altura mínima

                for (int col = 0; col < tabla.getColumnCount(); col++) {
                    Component c;

                    // ¿Estamos escribiendo en esta celda justo ahora?
                    if (fila == tabla.getEditingRow() && col == tabla.getEditingColumn()) {
                        // Tomamos el componente editor con el texto "en vivo"
                        c = tabla.getEditorComponent();
                    } else {
                        // Tomamos el componente ya guardado
                        c = tabla.prepareRenderer(tabla.getCellRenderer(fila, col), fila, col);
                    }

                    if (c != null) {
                        // FORZAMOS el ancho para que el componente sepa cuándo hacer el salto de línea
                        int anchoColumna = tabla.getColumnModel().getColumn(col).getWidth();
                        c.setSize(new Dimension(anchoColumna, Short.MAX_VALUE));

                        alturaMaximaFila = Math.max(alturaMaximaFila, c.getPreferredSize().height);
                    }
                }
                // Actualizamos la altura de la fila actual
                tabla.setRowHeight(fila, alturaMaximaFila);
                alturaTotalCeldas += alturaMaximaFila;
            }

            // Ajustamos el tamaño del Panel para que el JTextPane lo respete
            int anchoTotal = tabla.getColumnCount() * 100;
            Dimension d = new Dimension(anchoTotal, alturaTotalCeldas + 2); // +2 por los bordes
            setPreferredSize(d);
            setMinimumSize(d);
            setMaximumSize(d);
            setSize(d);

            // Refrescamos la vista
            revalidate();
            if (pCentral != null && pCentral.hoja != null) {
                pCentral.hoja.revalidate();
            }
        }

        class CeldaMultilineaRenderer extends JTextArea implements javax.swing.table.TableCellRenderer {

            public CeldaMultilineaRenderer() {
                setLineWrap(true);
                setWrapStyleWord(true);
                setOpaque(true);
                setMargin(new Insets(4, 6, 4, 6));
                setFont(new Font("SansSerif", Font.PLAIN, 12));
            }

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                setText((value == null) ? "" : value.toString());
                return this;
            }
        }

        class CeldaMultilineaEditor extends AbstractCellEditor implements javax.swing.table.TableCellEditor {

            private JTextArea areaTexto;

            public CeldaMultilineaEditor() {
                areaTexto = new JTextArea();
                areaTexto.setLineWrap(true);
                areaTexto.setWrapStyleWord(true);
                areaTexto.setMargin(new Insets(4, 6, 4, 6));
                areaTexto.setFont(new Font("SansSerif", Font.PLAIN, 12));

                // Escuchador que avisa a la tabla cada que presionas una tecla
                areaTexto.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
                    public void insertUpdate(javax.swing.event.DocumentEvent e) {
                        actualizar();
                    }

                    public void removeUpdate(javax.swing.event.DocumentEvent e) {
                        actualizar();
                    }

                    public void changedUpdate(javax.swing.event.DocumentEvent e) {
                        actualizar();
                    }

                    private void actualizar() {
                        SwingUtilities.invokeLater(() -> ajustarTamañoTabla());
                    }
                });
            }

            @Override
            public Object getCellEditorValue() {
                return areaTexto.getText();
            }

            @Override
            public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
                areaTexto.setText((value != null) ? value.toString() : "");
                return areaTexto;
            }
        }
    }

    public JTextPane obtenerNuevaHoja() {
        pLado.bSaltoPag.doClick();
        return pCentral.hoja;
    }

    public void insertarTabla() {
        JPanel panelInput = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField campoFilas = new JTextField("3");
        JTextField campoCols = new JTextField("3");

        panelInput.add(new JLabel("Filas:"));
        panelInput.add(campoFilas);
        panelInput.add(new JLabel("Columnas:"));
        panelInput.add(campoCols);

        int opcion = JOptionPane.showConfirmDialog(this, panelInput, "Insertar Tabla", JOptionPane.OK_CANCEL_OPTION);

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                int f = Integer.parseInt(campoFilas.getText());
                int c = Integer.parseInt(campoCols.getText());

                StyledDocument doc = pCentral.hoja.getStyledDocument();
                // Ir al final del texto actual
                pCentral.hoja.setCaretPosition(doc.getLength());
                doc.insertString(doc.getLength(), "\n", null);

                // Centrar el párrafo para la tabla
                SimpleAttributeSet center = new SimpleAttributeSet();
                StyleConstants.setAlignment(center, StyleConstants.ALIGN_CENTER);
                pCentral.hoja.setParagraphAttributes(center, false);

                // Crear e insertar
                TablaInteractiva tabla = new TablaInteractiva(f, c);
                pCentral.hoja.insertComponent(tabla);

                // Bajar renglón y resetear alineación
                doc.insertString(doc.getLength(), "\n", null);
                SimpleAttributeSet left = new SimpleAttributeSet();
                StyleConstants.setAlignment(left, StyleConstants.ALIGN_LEFT);
                pCentral.hoja.setParagraphAttributes(left, false);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al crear tabla.");
            }
        }
    }

    public void guardar() {
        if (archivoActual == null) {
            // Si el archivo es nuevo (nunca se ha guardado), abre "Guardar Como"
            guardarComo();
        } else {
            // Si ya existe, sobreescribe el archivo sin preguntar
            guardarEnRuta(archivoActual);
        }
    }

    public void guardarComo() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Guardar como...");

        // Forzamos a que solo se pueda guardar como documento de Word (.doc compatible)
        javax.swing.filechooser.FileNameExtensionFilter filtro = new javax.swing.filechooser.FileNameExtensionFilter("Documento de Word (.doc)", "doc");
        selector.setFileFilter(filtro);

        int seleccion = selector.showSaveDialog(this);
        if (seleccion == JFileChooser.APPROVE_OPTION) {
            java.io.File archivo = selector.getSelectedFile();

            // Si el usuario olvidó ponerle el ".doc" al final, se lo ponemos nosotros
            if (!archivo.getName().toLowerCase().endsWith(".doc")) {
                archivo = new java.io.File(archivo.getAbsolutePath() + ".doc");
            }
            guardarEnRuta(archivo);
        }
    }

    private void guardarEnRuta(java.io.File archivo) {
        try {
            // Usamos el motor RTF de Java para guardar fuentes, tamaños y colores
            javax.swing.text.rtf.RTFEditorKit rtf = new javax.swing.text.rtf.RTFEditorKit();
            java.io.FileOutputStream fos = new java.io.FileOutputStream(archivo);

            rtf.write(fos, pCentral.hoja.getDocument(), 0, pCentral.hoja.getDocument().getLength());
            fos.close();

            // Actualizamos la variable y el título de la ventana
            archivoActual = archivo;
            this.setTitle("Procesador de texto - " + archivo.getName());

            JOptionPane.showMessageDialog(this, "Documento guardado con éxito.", "Guardar", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void abrirArchivo() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Abrir documento");

        // Filtramos para que solo muestre archivos de Word
        javax.swing.filechooser.FileNameExtensionFilter filtro = new javax.swing.filechooser.FileNameExtensionFilter("Documentos de Word (.doc)", "doc");
        selector.setFileFilter(filtro);

        int seleccion = selector.showOpenDialog(this);
        if (seleccion == JFileChooser.APPROVE_OPTION) {
            java.io.File archivo = selector.getSelectedFile();
            try {
                javax.swing.text.rtf.RTFEditorKit rtf = new javax.swing.text.rtf.RTFEditorKit();
                java.io.FileInputStream fis = new java.io.FileInputStream(archivo);

                // Limpiamos la hoja actual creando un documento en blanco
                pCentral.hoja.setDocument(new javax.swing.text.DefaultStyledDocument());

                // Inyectamos el archivo en nuestra hoja
                rtf.read(fis, pCentral.hoja.getDocument(), 0);
                fis.close();

                // Actualizamos variables
                archivoActual = archivo;
                this.setTitle("Procesador de texto - " + archivo.getName());

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al abrir el documento: El archivo puede estar corrupto o no ser compatible.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void exportarPDF() {
        try {
            boolean completado = pCentral.hoja.print(
                    new java.text.MessageFormat(""),
                    new java.text.MessageFormat("- {0} -"), // Número de página abajo
                    true, // Mostrar la ventana de opciones al usuario
                    null,
                    null,
                    true // Imprimir en segundo plano
            );

            if (completado) {
                JOptionPane.showMessageDialog(this, "Documento exportado exitosamente.", "PDF / Imprimir", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ocurrió un error al intentar exportar a PDF.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FramePrincipal());
    }
}
