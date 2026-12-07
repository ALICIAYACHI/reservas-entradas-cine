package GUI;

import Logica.Inicio;
import java.awt.Color;
import javax.swing.JLabel;
import Logica.Cartelera;
import Logica.Venta;
import Logica.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

public class vistaUsuario extends javax.swing.JFrame {

    Inicio inicio = new Inicio();
    Cartelera cartelera = new Cartelera();
    Venta venta = new Venta();

    public vistaUsuario() {
        setUndecorated(true);
        initComponents();
        JLabel[] labels = {label1, label2, label3, label4, label5, label6};
        inicio.cargarImagenesEnLabels(labels);
        JLabel[] carteleraLabels = {cartelera1, cartelera2, cartelera3, cartelera4, cartelera5, cartelera6};
        cartelera.cargarImagenesEnCartelera(carteleraLabels);
        agregarListenerAJLabels(carteleraLabels);
        JButton[] asientos = {asiento1, asiento2, asiento3, asiento4, asiento5, asiento6,
            asiento7, asiento8, asiento9, asiento10, asiento11, asiento12,
            asiento13, asiento14, asiento15, asiento16, asiento17, asiento18,
            asiento19, asiento20, asiento21, asiento22, asiento23, asiento24,
            asiento25};
        for (JButton asiento : asientos) {
            asiento.setBackground(Color.GREEN);  // Color inicial
        }

        configurarBotonesAsientos(asientos);
    }

    private void configurarBotonesAsientos(JButton[] asientos) {  // Cambiar a JButton[]
        for (int i = 0; i < asientos.length; i++) {
            final int numeroAsiento = i;  // Número de asiento (0-24), ajustado para índice 0
            asientos[i].addActionListener(e -> {
                if (asientos[numeroAsiento].getBackground().equals(Color.GREEN)) {
                    asientos[numeroAsiento].setBackground(Color.DARK_GRAY);  // Seleccionar asiento
                } else if (asientos[numeroAsiento].getBackground().equals(Color.DARK_GRAY)) {
                    asientos[numeroAsiento].setBackground(Color.GREEN);  // Deseleccionar asiento
                }
            });
        }
    }

    public void agregarListenerAJLabels(JLabel[] labels) {
        JButton[] asientos = {asiento1, asiento2, asiento3, asiento4, asiento5, asiento6,
            asiento7, asiento8, asiento9, asiento10, asiento11, asiento12,
            asiento13, asiento14, asiento15, asiento16, asiento17, asiento18,
            asiento19, asiento20, asiento21, asiento22, asiento23, asiento24,
            asiento25};
        for (JLabel label : labels) {
            label.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    JLabel clickedLabel = (JLabel) evt.getSource();
                    obtenerDetallesPorIcono(clickedLabel, asientos, txt_sala, txt_pelicula_seleccionada, txt_hora, txt_fecha);
                    tabla_panel_usuario.setSelectedIndex(2);
                }
            });
        }
    }

    public void obtenerDetallesPorIcono(JLabel label, JButton[] asientos, JLabel txtSala, JLabel txtPelicula, JLabel txtHorario, JLabel txtFechaEstreno) {
        ImageIcon icon = (ImageIcon) label.getIcon();
        String ruta = icon.getDescription(); // Ruta de la imagen de la película
        System.out.println("Ruta de imagen: " + ruta); // Depuración

        // Verificar si la ruta no es nula o vacía
        if (ruta != null && !ruta.isEmpty()) {
            // Consulta para obtener sala, nombre de película, horario_estreno y fecha_estreno
            String query = "SELECT s.nombre AS nombre_sala, p.pelicula AS nombre_pelicula, p.horario_estreno, "
                    + "TO_CHAR(p.fecha_estreno, 'DD/MM/YYYY') AS fecha_estreno "
                    + "FROM peliculas p "
                    + "JOIN salas s ON p.id_pelicula = s.id_pelicula "
                    + "WHERE p.imagen = ?";

            try (Connection con = new Conexion().conectar(); PreparedStatement stmt = con.prepareStatement(query)) {
                stmt.setString(1, ruta); // Asignar ruta de la imagen en la consulta
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    // Obtener datos de la consulta
                    String nombreSala = rs.getString("nombre_sala");
                    String nombrePelicula = rs.getString("nombre_pelicula");
                    String horarioEstreno = rs.getString("horario_estreno");
                    String fechaEstreno = rs.getString("fecha_estreno");

                    // Mostrar datos en los JLabels correspondientes
                    txtSala.setText(nombreSala);
                    txtPelicula.setText(nombrePelicula);
                    txtHorario.setText(horarioEstreno);
                    txtFechaEstreno.setText(fechaEstreno);

                    System.out.println("Sala: " + nombreSala);
                    System.out.println("Película: " + nombrePelicula);
                    System.out.println("Horario: " + horarioEstreno);
                    System.out.println("Fecha de estreno: " + fechaEstreno);

                    // Llamar a cargar los asientos desde la BD
                    cargarAsientosDesdeBD(nombreSala, asientos);
                } else {
                    // Manejo si no se encuentran resultados
                    System.out.println("No se encontró ninguna información para la película.");
                    txtSala.setText("No disponible");
                    txtPelicula.setText("No disponible");
                    txtHorario.setText("No disponible");
                    txtFechaEstreno.setText("No disponible");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("No hay ruta de imagen válida para este label.");
        }
    }

    public void recargarImagenesEnLabels() {
        JLabel[] labels = {label1, label2, label3, label4, label5, label6};
        for (JLabel label : labels) {
            label.setIcon(null);
        }
        inicio.cargarImagenesEnLabels(labels);
    }

    public void cargarAsientosDesdeBD(String nombreSala, JButton[] asientos) {
        try {
            Connection con = new Conexion().conectar(); // Usar tu método de conexión
            String sql = "SELECT numero, estado FROM asientos "
                    + "WHERE id_sala = (SELECT id_sala FROM salas WHERE nombre = ?)";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, nombreSala);
            ResultSet rs = stmt.executeQuery();

            // Reiniciar el estado de los asientos antes de cargar
            for (JButton boton : asientos) {
                boton.setBackground(Color.GREEN); // Establecer todos los asientos como libres inicialmente
                boton.setEnabled(true); // Habilitar todos los botones
            }

            while (rs.next()) {
                int numeroAsiento = rs.getInt("numero");
                String estadoAsiento = rs.getString("estado");

                // Cambiar el fondo del botón basado en el estado
                if (estadoAsiento.equals("Ocupado")) {
                    asientos[numeroAsiento - 1].setBackground(Color.RED);  // Ocupado
                    asientos[numeroAsiento - 1].setEnabled(false);  // Deshabilitar botón ocupado
                } else {
                    asientos[numeroAsiento - 1].setBackground(Color.GREEN);  // Libre
                }
            }

            rs.close();
            stmt.close();
            con.close(); // Cerrar la conexión
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void completarPago(String nombreSala, JButton[] asientos) {
        try {
            Connection con = new Conexion().conectar(); // Usar tu método de conexión

            for (int i = 0; i < asientos.length; i++) {
                JButton asiento = asientos[i];
                if (asiento.getBackground().equals(Color.DARK_GRAY)) {
                    // Actualiza el estado del asiento en la base de datos
                    String sql = "UPDATE asientos SET estado = 'Ocupado' "
                            + "WHERE id_sala = (SELECT id_sala FROM salas WHERE nombre = ?) AND numero = ?";
                    PreparedStatement stmt = con.prepareStatement(sql);
                    stmt.setString(1, nombreSala);
                    stmt.setInt(2, i + 1);  // El número de asiento
                    stmt.executeUpdate();
                    stmt.close();

                    // Cambia el color del botón a rojo (ocupado)
                    asiento.setBackground(Color.RED);
                    asiento.setEnabled(false);  // Deshabilitar el botón
                }
            }

            con.close(); // Cerrar la conexión
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void detectarAsientosSeleccionados(JButton[] asientos, JLabel label) {
        StringBuilder asientosSeleccionados = new StringBuilder(); // Para almacenar los números de los asientos

        for (int i = 0; i < asientos.length; i++) {
            // Verifica si el botón está en rojo
            if (asientos[i].getBackground().equals(Color.DARK_GRAY)) {
                if (asientosSeleccionados.length() > 0) {
                    asientosSeleccionados.append(", "); // Añade una coma para separar los asientos
                }
                asientosSeleccionados.append(i + 1); // Añade el número del asiento (índice + 1)
            }
        }

        // Muestra los asientos seleccionados en el JLabel
        if (asientosSeleccionados.length() > 0) {
            label.setText(asientosSeleccionados.toString());
        } else {
            label.setText("No hay asientos seleccionados.");
        }
    }

    private void calcularTotal(JButton[] asientos, JLabel labelTotal) {
        int cantidadSeleccionados = 0;

        // Contar la cantidad de asientos seleccionados (DARK_GRAY)
        for (JButton asiento : asientos) {
            if (asiento.getBackground().equals(Color.DARK_GRAY)) {
                cantidadSeleccionados++;
            }
        }

        if (cantidadSeleccionados == 0) {
            labelTotal.setText("No hay asientos seleccionados.");
            return; // Salir si no hay asientos seleccionados
        }

        // Obtener el precio de la base de datos
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sql = "SELECT precio FROM precios WHERE id_precio = 1"; // Suponiendo que siempre usas el precio con id 1

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                double precio = rs.getDouble("precio"); // Precio único
                double total = precio * cantidadSeleccionados; // Multiplicación

                // Mostrar el total en el JLabel
                labelTotal.setText(String.format("%.2f", total));
            } else {
                labelTotal.setText("Error: No se encontró el precio.");
            }

            rs.close();
            pst.close();
            conexion.desconectar(con);

        } catch (SQLException e) {
            labelTotal.setText("Error al calcular el total: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void insertarCliente(JTextField txtNombre, JTextField txtApellido) {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty()) {
            System.out.println("Por favor, complete todos los campos.");
            return;
        }

        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        // Consulta para verificar si el cliente ya existe
        String sqlCheck = "SELECT COUNT(*) FROM clientes WHERE nombre = ? AND apellido = ?";

        // Consulta para insertar el cliente si no existe
        String sqlInsert = "INSERT INTO clientes (nombre, apellido) VALUES (?, ?)";

        try {
            // Verificar si el cliente ya existe
            PreparedStatement pstCheck = con.prepareStatement(sqlCheck);
            pstCheck.setString(1, nombre);
            pstCheck.setString(2, apellido);

            ResultSet rs = pstCheck.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {  // Si COUNT(*) devuelve más de 0
                System.out.println("El cliente ya existe.");
            } else {
                // Si el cliente no existe, lo insertamos
                PreparedStatement pstInsert = con.prepareStatement(sqlInsert);
                pstInsert.setString(1, nombre);
                pstInsert.setString(2, apellido);

                int filasInsertadas = pstInsert.executeUpdate();
                if (filasInsertadas > 0) {
                }

                pstInsert.close();
            }

            pstCheck.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void capturarYGuardarImagen(JFrame frame) {
        try {
            // Asegurarse de que el JFrame esté visible y pintado
            frame.setVisible(true);
            frame.repaint();
            frame.update(frame.getGraphics());
            frame.setLocationRelativeTo(null);

            // Crear una imagen con el tamaño del JFrame
            BufferedImage image = new BufferedImage(frame.getWidth(), frame.getHeight(), BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = image.createGraphics();

            // Usar printAll() para renderizar todo el contenido del JFrame
            frame.printAll(g2d);

            // Liberar el recurso gráfico
            g2d.dispose();

            // Guardar la imagen como un archivo PNG
            File tempFile = new File("captura.png");
            javax.imageio.ImageIO.write(image, "PNG", tempFile);

            // Verificar si la imagen se guardó correctamente
            if (!tempFile.exists()) {
                JOptionPane.showMessageDialog(frame, "Error al guardar la imagen.");
                return;
            }

            // Crear un documento PDF
            PDDocument document = new PDDocument();

            // Crear una nueva página en el PDF
            PDPage page = new PDPage(PDRectangle.A4);  // Tamaño de página A4
            document.addPage(page);

            // Crear un flujo de contenido para la página
            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            // Cargar la imagen desde el archivo PNG
            PDImageXObject pdImage = PDImageXObject.createFromFile(tempFile.getAbsolutePath(), document);

            // Calcular el tamaño escalado de la imagen para adaptarla al PDF
            float pageWidth = page.getMediaBox().getWidth();
            float pageHeight = page.getMediaBox().getHeight();
            float imageWidth = pdImage.getWidth();
            float imageHeight = pdImage.getHeight();

            // Escalar la imagen al 80% del ancho de la página y mantener la proporción
            float scaleFactor = Math.min(pageWidth * 0.8f / imageWidth, pageHeight * 0.8f / imageHeight);
            float scaledWidth = imageWidth * scaleFactor;
            float scaledHeight = imageHeight * scaleFactor;

            // Centrar la imagen en la página
            float xOffset = (pageWidth - scaledWidth) / 2;
            float yOffset = (pageHeight - scaledHeight) / 2;

            // Dibujar la imagen escalada y centrada
            contentStream.drawImage(pdImage, xOffset, yOffset, scaledWidth, scaledHeight);
            contentStream.close();

            // Guardar el documento PDF
            document.save("ticket_entrada.pdf");
            document.close();

            // Eliminar el archivo temporal de la imagen
            tempFile.delete();
            

        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error al exportar el JFrame.");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel14 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        label_inicio2 = new javax.swing.JLabel();
        label_inicio = new javax.swing.JLabel();
        abrir_editarProyeccion2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lateral = new javax.swing.JLabel();
        header = new javax.swing.JLabel();
        tabla_panel_usuario = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        label1 = new javax.swing.JLabel();
        label2 = new javax.swing.JLabel();
        label3 = new javax.swing.JLabel();
        label6 = new javax.swing.JLabel();
        label4 = new javax.swing.JLabel();
        label5 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        cartelera6 = new javax.swing.JLabel();
        cartelera1 = new javax.swing.JLabel();
        cartelera2 = new javax.swing.JLabel();
        cartelera3 = new javax.swing.JLabel();
        cartelera4 = new javax.swing.JLabel();
        cartelera5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        txt_sala = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        asiento19 = new javax.swing.JButton();
        asiento5 = new javax.swing.JButton();
        asiento7 = new javax.swing.JButton();
        asiento13 = new javax.swing.JButton();
        asiento1 = new javax.swing.JButton();
        asiento2 = new javax.swing.JButton();
        asiento8 = new javax.swing.JButton();
        asiento14 = new javax.swing.JButton();
        asiento9 = new javax.swing.JButton();
        asiento15 = new javax.swing.JButton();
        asiento3 = new javax.swing.JButton();
        asiento21 = new javax.swing.JButton();
        asiento20 = new javax.swing.JButton();
        asiento4 = new javax.swing.JButton();
        asiento10 = new javax.swing.JButton();
        asiento16 = new javax.swing.JButton();
        asiento22 = new javax.swing.JButton();
        asiento6 = new javax.swing.JButton();
        asiento17 = new javax.swing.JButton();
        asiento11 = new javax.swing.JButton();
        asiento23 = new javax.swing.JButton();
        asiento24 = new javax.swing.JButton();
        asiento25 = new javax.swing.JButton();
        asiento18 = new javax.swing.JButton();
        asiento12 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txt_fecha = new javax.swing.JLabel();
        txt_hora = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txt_total = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JTextField();
        txt_apellido = new javax.swing.JTextField();
        txt_asientos = new javax.swing.JLabel();
        label556 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txt_pelicula_seleccionada = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setFont(new java.awt.Font("MV Boli", 1, 36)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("x");
        jLabel14.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel14MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 10, 30, 40));

        jLabel6.setFont(new java.awt.Font("MV Boli", 1, 36)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("-");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 10, 50, 50));

        label_inicio2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        label_inicio2.setForeground(new java.awt.Color(255, 255, 255));
        label_inicio2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        label_inicio2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/cartelera.png"))); // NOI18N
        label_inicio2.setText("  Cartelera                ");
        label_inicio2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        label_inicio2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        label_inicio2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                label_inicio2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                label_inicio2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                label_inicio2MouseExited(evt);
            }
        });
        getContentPane().add(label_inicio2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 180, 48));

        label_inicio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        label_inicio.setForeground(new java.awt.Color(255, 255, 255));
        label_inicio.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        label_inicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/inicio.png"))); // NOI18N
        label_inicio.setText("  Inicio                      ");
        label_inicio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        label_inicio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        label_inicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                label_inicioMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                label_inicioMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                label_inicioMouseExited(evt);
            }
        });
        getContentPane().add(label_inicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 190, 180, 48));

        abrir_editarProyeccion2.setBackground(new java.awt.Color(255, 255, 255));
        abrir_editarProyeccion2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        abrir_editarProyeccion2.setForeground(new java.awt.Color(255, 255, 255));
        abrir_editarProyeccion2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        abrir_editarProyeccion2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logout.png"))); // NOI18N
        abrir_editarProyeccion2.setText("    Salir                      ");
        abrir_editarProyeccion2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        abrir_editarProyeccion2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        abrir_editarProyeccion2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                abrir_editarProyeccion2MouseClicked(evt);
            }
        });
        getContentPane().add(abrir_editarProyeccion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 410, 180, 48));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/login-user.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(59, 49, 63, 76));

        lateral.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/lateral_usuario.jpg"))); // NOI18N
        getContentPane().add(lateral, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 181, 500));

        header.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/top_usuario.jpg"))); // NOI18N
        getContentPane().add(header, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 0, 719, 61));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/inicio_usuario.jpg"))); // NOI18N
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 700, 232));
        jPanel1.add(label1, new org.netbeans.lib.awtextra.AbsoluteConstraints(11, 295, 100, 130));
        jPanel1.add(label2, new org.netbeans.lib.awtextra.AbsoluteConstraints(131, 295, 100, 130));
        jPanel1.add(label3, new org.netbeans.lib.awtextra.AbsoluteConstraints(251, 295, 100, 130));
        jPanel1.add(label6, new org.netbeans.lib.awtextra.AbsoluteConstraints(611, 295, 100, 130));
        jPanel1.add(label4, new org.netbeans.lib.awtextra.AbsoluteConstraints(371, 295, 100, 130));
        jPanel1.add(label5, new org.netbeans.lib.awtextra.AbsoluteConstraints(491, 295, 100, 130));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("PELÍCULAS DESTACADAS");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, -1, -1));

        tabla_panel_usuario.addTab("tab1", jPanel1);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(cartelera6, new org.netbeans.lib.awtextra.AbsoluteConstraints(401, 235, 140, 200));
        jPanel2.add(cartelera1, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, 20, 143, 200));
        jPanel2.add(cartelera2, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 20, 143, 200));
        jPanel2.add(cartelera3, new org.netbeans.lib.awtextra.AbsoluteConstraints(401, 20, 143, 200));
        jPanel2.add(cartelera4, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, 235, 143, 200));
        jPanel2.add(cartelera5, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 235, 143, 200));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/cienama.jpg"))); // NOI18N
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(559, 103, 143, 200));

        tabla_panel_usuario.addTab("tab2", jPanel2);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_sala.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txt_sala.setText("Sala 1");
        jPanel3.add(txt_sala, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 138, 29));

        jPanel4.setBackground(new java.awt.Color(0, 0, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Arial Black", 1, 20)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("PANTALLA");
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(268, 5, -1, -1));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 660, 40));

        asiento19.setBackground(new java.awt.Color(0, 204, 102));
        asiento19.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento19.setText("19");
        asiento19.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento19ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento19, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 310, 60, 60));

        asiento5.setBackground(new java.awt.Color(0, 204, 102));
        asiento5.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento5.setText("5");
        asiento5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento5ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento5, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 100, 60, 60));

        asiento7.setBackground(new java.awt.Color(0, 204, 102));
        asiento7.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento7.setText("7");
        asiento7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento7ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 170, 60, 60));

        asiento13.setBackground(new java.awt.Color(0, 204, 102));
        asiento13.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento13.setText("13");
        asiento13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento13ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento13, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 240, 60, 60));

        asiento1.setBackground(new java.awt.Color(0, 204, 102));
        asiento1.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento1.setText("1");
        asiento1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento1ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 60, 60));

        asiento2.setBackground(new java.awt.Color(0, 204, 102));
        asiento2.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento2.setText("2");
        asiento2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento2ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 100, 60, 60));

        asiento8.setBackground(new java.awt.Color(0, 204, 102));
        asiento8.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento8.setText("8");
        asiento8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento8ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento8, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 170, 60, 60));

        asiento14.setBackground(new java.awt.Color(0, 204, 102));
        asiento14.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento14.setText("14");
        asiento14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento14ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento14, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 240, 60, 60));

        asiento9.setBackground(new java.awt.Color(0, 204, 102));
        asiento9.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento9.setText("9");
        asiento9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento9ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento9, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 170, 60, 60));

        asiento15.setBackground(new java.awt.Color(0, 204, 102));
        asiento15.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento15.setText("15");
        asiento15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento15ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento15, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 240, 60, 60));

        asiento3.setBackground(new java.awt.Color(0, 204, 102));
        asiento3.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento3.setText("3");
        asiento3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento3ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento3, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 100, 60, 60));

        asiento21.setBackground(new java.awt.Color(0, 204, 102));
        asiento21.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento21.setText("21");
        asiento21.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento21ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento21, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 310, 60, 60));

        asiento20.setBackground(new java.awt.Color(0, 204, 102));
        asiento20.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento20.setText("20");
        asiento20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento20ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento20, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 310, 60, 60));

        asiento4.setBackground(new java.awt.Color(0, 204, 102));
        asiento4.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento4.setText("4");
        asiento4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento4ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento4, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, 60, 60));

        asiento10.setBackground(new java.awt.Color(0, 204, 102));
        asiento10.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento10.setText("10");
        asiento10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento10ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento10, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 170, 60, 60));

        asiento16.setBackground(new java.awt.Color(0, 204, 102));
        asiento16.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento16.setText("16");
        asiento16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento16ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento16, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 240, 60, 60));

        asiento22.setBackground(new java.awt.Color(0, 204, 102));
        asiento22.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento22.setText("22");
        asiento22.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento22ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento22, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 310, 60, 60));

        asiento6.setBackground(new java.awt.Color(0, 204, 102));
        asiento6.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento6.setText("6");
        asiento6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento6ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento6, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 100, 60, 60));

        asiento17.setBackground(new java.awt.Color(0, 204, 102));
        asiento17.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento17.setText("17");
        asiento17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento17ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento17, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 240, 60, 60));

        asiento11.setBackground(new java.awt.Color(0, 204, 102));
        asiento11.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento11.setText("11");
        asiento11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento11ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento11, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 170, 60, 60));

        asiento23.setBackground(new java.awt.Color(0, 204, 102));
        asiento23.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento23.setText("23");
        asiento23.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento23ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento23, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 310, 60, 60));

        asiento24.setBackground(new java.awt.Color(0, 204, 102));
        asiento24.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento24.setText("24");
        asiento24.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento24ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento24, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 310, 60, 60));

        asiento25.setBackground(new java.awt.Color(0, 204, 102));
        asiento25.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento25.setText("25");
        asiento25.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento25ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento25, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 310, 60, 60));

        asiento18.setBackground(new java.awt.Color(0, 204, 102));
        asiento18.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento18.setText("18");
        asiento18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento18ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento18, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 240, 60, 60));

        asiento12.setBackground(new java.awt.Color(0, 204, 102));
        asiento12.setFont(new java.awt.Font("Arial Black", 1, 13)); // NOI18N
        asiento12.setText("12");
        asiento12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                asiento12ActionPerformed(evt);
            }
        });
        jPanel3.add(asiento12, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 170, 60, 60));

        jButton1.setBackground(new java.awt.Color(0, 102, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Realizar Pago");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 390, 640, 40));

        tabla_panel_usuario.addTab("tab3", jPanel3);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Boleto de compra");
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        txt_fecha.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel5.add(txt_fecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 127, 110, 30));

        txt_hora.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel5.add(txt_hora, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 65, 110, 30));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setText("TOTAL: ");
        jLabel8.setToolTipText("");
        jPanel5.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 270, 70, 30));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setText("Nombre:");
        jPanel5.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 200, 80, 30));

        txt_total.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel5.add(txt_total, new org.netbeans.lib.awtextra.AbsoluteConstraints(516, 270, 80, 30));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setText("Apellido:");
        jPanel5.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 270, 90, 30));

        jButton2.setBackground(new java.awt.Color(51, 102, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Confirmar Pago");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 340, 630, 40));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setText("Asientos:");
        jPanel5.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 127, 80, 30));

        txt_nombre.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel5.add(txt_nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 200, 160, 30));

        txt_apellido.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel5.add(txt_apellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 270, 160, 30));

        txt_asientos.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel5.add(txt_asientos, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 127, 100, 30));

        label556.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        label556.setText("S/");
        jPanel5.add(label556, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 270, 20, 30));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("Fecha:");
        jPanel5.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 127, -1, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setText("Película Seleccionada:");
        jPanel5.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 65, -1, 30));

        txt_pelicula_seleccionada.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel5.add(txt_pelicula_seleccionada, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 65, 200, 30));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setText("Hora:");
        jPanel5.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 65, -1, 30));

        tabla_panel_usuario.addTab("tab4", jPanel5);

        getContentPane().add(tabla_panel_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, 720, 480));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void label_inicioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_inicioMouseClicked
        // TODO add your handling code here:
        tabla_panel_usuario.setSelectedIndex(0);

    }//GEN-LAST:event_label_inicioMouseClicked

    private void label_inicioMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_inicioMouseEntered
        // TODO add your handling code here:
        label_inicio.setOpaque(true);
        label_inicio.setBackground(new Color(59, 142, 237));
    }//GEN-LAST:event_label_inicioMouseEntered

    private void label_inicioMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_inicioMouseExited
        // TODO add your handling code here:
        label_inicio.setBackground(new java.awt.Color(1, 1, 1, 0));

        label_inicio.setOpaque(false);
    }//GEN-LAST:event_label_inicioMouseExited

    private void label_inicio2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_inicio2MouseClicked
        // TODO add your handling code here:
        tabla_panel_usuario.setSelectedIndex(1);

    }//GEN-LAST:event_label_inicio2MouseClicked

    private void label_inicio2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_inicio2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_label_inicio2MouseEntered

    private void label_inicio2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_inicio2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_label_inicio2MouseExited

    private void abrir_editarProyeccion2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_abrir_editarProyeccion2MouseClicked
        // TODO add your handling code here:

        usuario_administrador usuario_administrador = new usuario_administrador();
        usuario_administrador.setVisible(true);
        usuario_administrador.setLocationRelativeTo(null);
        dispose();

    }//GEN-LAST:event_abrir_editarProyeccion2MouseClicked

    private void asiento19ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento19ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento19ActionPerformed

    private void asiento5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento5ActionPerformed

    private void asiento7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento7ActionPerformed

    private void asiento13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento13ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento13ActionPerformed

    private void asiento1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento1ActionPerformed

    private void asiento2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento2ActionPerformed

    private void asiento8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento8ActionPerformed

    private void asiento14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento14ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento14ActionPerformed

    private void asiento9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento9ActionPerformed

    private void asiento15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento15ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento15ActionPerformed

    private void asiento3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento3ActionPerformed

    private void asiento21ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento21ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento21ActionPerformed

    private void asiento20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento20ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento20ActionPerformed

    private void asiento4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento4ActionPerformed

    private void asiento10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento10ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento10ActionPerformed

    private void asiento16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento16ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento16ActionPerformed

    private void asiento22ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento22ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento22ActionPerformed

    private void asiento6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento6ActionPerformed

    private void asiento17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento17ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento17ActionPerformed

    private void asiento11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento11ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento11ActionPerformed

    private void asiento23ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento23ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento23ActionPerformed

    private void asiento24ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento24ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento24ActionPerformed

    private void asiento25ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento25ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento25ActionPerformed

    private void asiento18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento18ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento18ActionPerformed

    private void asiento12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_asiento12ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_asiento12ActionPerformed

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        // TODO add your handling code here:
        tabla_panel_usuario.setSelectedIndex(3);
    }//GEN-LAST:event_jButton1MouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        String nombreCliente = txt_nombre.getText().trim();
        String apellidoCliente = txt_apellido.getText().trim();
        String nombreCompleto = nombreCliente + " " + apellidoCliente;
        String nombrePelicula = txt_pelicula_seleccionada.getText().trim();
        String horaPelicula = txt_hora.getText().trim();
        String fechaPelicula = txt_fecha.getText().trim();
        // Validación de campos obligatorios
        if (nombreCliente.isEmpty() || apellidoCliente.isEmpty() || nombrePelicula.isEmpty()) {
            System.out.println("Por favor, complete todos los campos necesarios.");
            return; // Detener la ejecución si hay campos vacíos
        }

        // Lista de botones (asientos)
        JButton[] asientos = {asiento1, asiento2, asiento3, asiento4, asiento5, asiento6, asiento7, asiento8, asiento9,
            asiento10, asiento11, asiento12, asiento13, asiento14, asiento15, asiento16, asiento17, asiento18, asiento19,
            asiento20, asiento21, asiento22, asiento23, asiento24, asiento25};

        // Verificar si hay asientos seleccionados
        int asientosSeleccionados = 0;
        for (JButton asiento : asientos) {
            if (asiento.getBackground().equals(Color.DARK_GRAY)) {
                asientosSeleccionados++;
            }
        }

        if (asientosSeleccionados == 0) {
            System.out.println("No se han seleccionado asientos.");
            return; // Detener la ejecución si no hay asientos seleccionados
        }

        // Obtener el precio por asiento y calcular el total
        double pagoTotal = 0.0;
        try {
            pagoTotal = Double.parseDouble(txt_total.getText().trim());
        } catch (NumberFormatException e) {
            System.out.println("El precio por asiento no es válido.");
            return; // Detener la ejecución si el precio no es válido
        }
        // Insertar el cliente si no existe
        insertarCliente(txt_nombre, txt_apellido);

        // Llamada para registrar la venta
        venta.insertarVenta(nombreCliente, apellidoCliente, txt_sala.getText(), nombrePelicula, txt_asientos.getText().trim(), pagoTotal);
        TicketEntrada ticket = new TicketEntrada();
        ticket.setDatos(nombreCompleto, nombrePelicula, fechaPelicula, horaPelicula, txt_sala.getText(), txt_asientos.getText(), txt_total.getText());
        capturarYGuardarImagen(ticket);
        ticket.dispose();
        // Confirmación de la operación
        System.out.println("Venta registrada correctamente para el cliente " + nombreCliente + " " + apellidoCliente);
        System.out.println("Operación realizada correctamente.");
        completarPago(txt_sala.getText(), asientos);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        JButton[] asientos = {asiento1, asiento2, asiento3, asiento4, asiento5, asiento6,
            asiento7, asiento8, asiento9, asiento10, asiento11, asiento12,
            asiento13, asiento14, asiento15, asiento16, asiento17, asiento18,
            asiento19, asiento20, asiento21, asiento22, asiento23, asiento24,
            asiento25};
        detectarAsientosSeleccionados(asientos, txt_asientos);
        calcularTotal(asientos, txt_total);

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jLabel14MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel14MouseClicked
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_jLabel14MouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:
        this.setExtendedState(1);
    }//GEN-LAST:event_jLabel6MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel abrir_editarProyeccion2;
    private javax.swing.JButton asiento1;
    private javax.swing.JButton asiento10;
    private javax.swing.JButton asiento11;
    private javax.swing.JButton asiento12;
    private javax.swing.JButton asiento13;
    private javax.swing.JButton asiento14;
    private javax.swing.JButton asiento15;
    private javax.swing.JButton asiento16;
    private javax.swing.JButton asiento17;
    private javax.swing.JButton asiento18;
    private javax.swing.JButton asiento19;
    private javax.swing.JButton asiento2;
    private javax.swing.JButton asiento20;
    private javax.swing.JButton asiento21;
    private javax.swing.JButton asiento22;
    private javax.swing.JButton asiento23;
    private javax.swing.JButton asiento24;
    private javax.swing.JButton asiento25;
    private javax.swing.JButton asiento3;
    private javax.swing.JButton asiento4;
    private javax.swing.JButton asiento5;
    private javax.swing.JButton asiento6;
    private javax.swing.JButton asiento7;
    private javax.swing.JButton asiento8;
    private javax.swing.JButton asiento9;
    private javax.swing.JLabel cartelera1;
    private javax.swing.JLabel cartelera2;
    private javax.swing.JLabel cartelera3;
    private javax.swing.JLabel cartelera4;
    private javax.swing.JLabel cartelera5;
    private javax.swing.JLabel cartelera6;
    private javax.swing.JLabel header;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JLabel label1;
    private javax.swing.JLabel label2;
    private javax.swing.JLabel label3;
    private javax.swing.JLabel label4;
    private javax.swing.JLabel label5;
    private javax.swing.JLabel label556;
    private javax.swing.JLabel label6;
    private javax.swing.JLabel label_inicio;
    private javax.swing.JLabel label_inicio2;
    private javax.swing.JLabel lateral;
    private javax.swing.JTabbedPane tabla_panel_usuario;
    private javax.swing.JTextField txt_apellido;
    private javax.swing.JLabel txt_asientos;
    private javax.swing.JLabel txt_fecha;
    private javax.swing.JLabel txt_hora;
    private javax.swing.JTextField txt_nombre;
    private javax.swing.JLabel txt_pelicula_seleccionada;
    private javax.swing.JLabel txt_sala;
    private javax.swing.JLabel txt_total;
    // End of variables declaration//GEN-END:variables
}
