package GUI;

import Logica.Pelicula;
import Logica.Inicio;
import Logica.Conexion;
import Logica.Venta;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Image;
import java.io.File;
import java.sql.Connection;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public final class vistaMenu extends javax.swing.JFrame {

    private String dato;
    Pelicula peli = new Pelicula();
    Inicio inicio = new Inicio();
    Venta venta = new Venta();

    public vistaMenu() {
        setUndecorated(true);
        initComponents();
        JLabel[] labels = {label1, label2, label3, label4, label5, label6};
        inicio.cargarImagenesEnLabels(labels);
        setSize(950, 550);
        peli.cargarDatosPeliculas(tabla_peliculas);

    }

    public void setDato(String dato) {
        this.dato = dato;
        nombre_usuario.setText(dato);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel8 = new javax.swing.JLabel();
        btn_salir = new javax.swing.JLabel();
        btn_editar_sala = new javax.swing.JLabel();
        abrir_agregar = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        abrir_editarProyeccion3 = new javax.swing.JLabel();
        label_inicio = new javax.swing.JLabel();
        nombre_usuario = new javax.swing.JLabel();
        abrir_editarProyeccion = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lateral = new javax.swing.JLabel();
        header = new javax.swing.JLabel();
        panel_principal = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        label6 = new javax.swing.JLabel();
        label1 = new javax.swing.JLabel();
        label2 = new javax.swing.JLabel();
        label3 = new javax.swing.JLabel();
        label4 = new javax.swing.JLabel();
        label5 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        txt_fecha = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_peliculas = new javax.swing.JTable();
        btn_agregar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt_nombrePelicula = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        btn_imagen = new javax.swing.JButton();
        label_imagen = new javax.swing.JLabel();
        txt_genero = new javax.swing.JComboBox<>();
        btn_eliminar = new javax.swing.JButton();
        txt_duracion = new javax.swing.JSpinner();
        jLabel9 = new javax.swing.JLabel();
        btn_modificar = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        txt_pelicula_buscar = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        txt_numero_hora = new javax.swing.JSpinner();
        txt_periodo = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabla_peliculas_estados = new javax.swing.JTable();
        label_imagen_estado = new javax.swing.JLabel();
        titulo_pelicula_estado = new javax.swing.JLabel();
        txt_estado = new javax.swing.JComboBox<>();
        btn_actualizarEstado = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txt_buscar_pelicula_estado = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabla_salas = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        tabla_pelicula_codigo = new javax.swing.JTable();
        txt_codigo_pelicula = new javax.swing.JSpinner();
        jLabel10 = new javax.swing.JLabel();
        btn_precio = new javax.swing.JButton();
        btn_asignar_pelicula = new javax.swing.JButton();
        txt_buscar_pelicula_codigo = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jScrollPane6 = new javax.swing.JScrollPane();
        tabla_precio = new javax.swing.JTable();
        jLabel17 = new javax.swing.JLabel();
        txt_precio = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tabla_ventas = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        txt_buscarVenta = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("MV Boli", 1, 36)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("x");
        jLabel8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 10, 30, 40));

        btn_salir.setBackground(new java.awt.Color(255, 255, 255));
        btn_salir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_salir.setForeground(new java.awt.Color(255, 255, 255));
        btn_salir.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        btn_salir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logout.png"))); // NOI18N
        btn_salir.setText("    Salir                      ");
        btn_salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_salir.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btn_salir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_salirMouseClicked(evt);
            }
        });
        getContentPane().add(btn_salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 490, 180, 48));

        btn_editar_sala.setBackground(new java.awt.Color(255, 255, 255));
        btn_editar_sala.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_editar_sala.setForeground(new java.awt.Color(255, 255, 255));
        btn_editar_sala.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        btn_editar_sala.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/editar_sala.png"))); // NOI18N
        btn_editar_sala.setText("  Editar Sala              ");
        btn_editar_sala.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_editar_sala.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btn_editar_sala.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_editar_salaMouseClicked(evt);
            }
        });
        getContentPane().add(btn_editar_sala, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 350, 180, 48));

        abrir_agregar.setBackground(new java.awt.Color(255, 255, 255));
        abrir_agregar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        abrir_agregar.setForeground(new java.awt.Color(255, 255, 255));
        abrir_agregar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        abrir_agregar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/agregar.png"))); // NOI18N
        abrir_agregar.setText(" Agregar Peliculas");
        abrir_agregar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        abrir_agregar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        abrir_agregar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                abrir_agregarMouseClicked(evt);
            }
        });
        getContentPane().add(abrir_agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 180, 48));

        jLabel5.setFont(new java.awt.Font("MV Boli", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("-");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 10, 50, 50));

        abrir_editarProyeccion3.setBackground(new java.awt.Color(255, 255, 255));
        abrir_editarProyeccion3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        abrir_editarProyeccion3.setForeground(new java.awt.Color(255, 255, 255));
        abrir_editarProyeccion3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        abrir_editarProyeccion3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/ventas.png"))); // NOI18N
        abrir_editarProyeccion3.setText("   Ventas                    ");
        abrir_editarProyeccion3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        abrir_editarProyeccion3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        abrir_editarProyeccion3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                abrir_editarProyeccion3MouseClicked(evt);
            }
        });
        getContentPane().add(abrir_editarProyeccion3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 410, 180, 48));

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
        getContentPane().add(label_inicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 180, 48));

        nombre_usuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        nombre_usuario.setForeground(new java.awt.Color(255, 255, 255));
        nombre_usuario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nombre_usuario.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(nombre_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 132, 131, 24));

        abrir_editarProyeccion.setBackground(new java.awt.Color(255, 255, 255));
        abrir_editarProyeccion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        abrir_editarProyeccion.setForeground(new java.awt.Color(255, 255, 255));
        abrir_editarProyeccion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        abrir_editarProyeccion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/editarProyeccion.png"))); // NOI18N
        abrir_editarProyeccion.setText(" Editar Proyeccion");
        abrir_editarProyeccion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        abrir_editarProyeccion.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        abrir_editarProyeccion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                abrir_editarProyeccionMouseClicked(evt);
            }
        });
        getContentPane().add(abrir_editarProyeccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 290, 180, 48));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/login-user.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(59, 49, 63, 76));

        lateral.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/left-cine.png"))); // NOI18N
        getContentPane().add(lateral, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 181, 550));

        header.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/header-cine.jpg"))); // NOI18N
        getContentPane().add(header, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 0, 770, 61));

        panel_principal.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/inicio_top.png"))); // NOI18N
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 750, 250));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("PELÍCULAS DESTACADAS");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 280, -1, -1));
        jPanel1.add(label6, new org.netbeans.lib.awtextra.AbsoluteConstraints(651, 328, 100, 130));
        jPanel1.add(label1, new org.netbeans.lib.awtextra.AbsoluteConstraints(11, 328, 100, 130));
        jPanel1.add(label2, new org.netbeans.lib.awtextra.AbsoluteConstraints(139, 328, 100, 130));
        jPanel1.add(label3, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 328, 100, 130));
        jPanel1.add(label4, new org.netbeans.lib.awtextra.AbsoluteConstraints(395, 328, 100, 130));
        jPanel1.add(label5, new org.netbeans.lib.awtextra.AbsoluteConstraints(523, 328, 100, 130));

        panel_principal.addTab("tab1", jPanel1);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(txt_fecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 345, 170, 25));

        tabla_peliculas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Titulo de Pelicula", "Genero", "Duración", "Fecha", "Hora"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tabla_peliculas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabla_peliculasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabla_peliculas);
        if (tabla_peliculas.getColumnModel().getColumnCount() > 0) {
            tabla_peliculas.getColumnModel().getColumn(0).setPreferredWidth(100);
        }

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 70, 440, 410));

        btn_agregar.setBackground(new java.awt.Color(35, 116, 235));
        btn_agregar.setForeground(new java.awt.Color(255, 255, 255));
        btn_agregar.setText("Agregar");
        btn_agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregarActionPerformed(evt);
            }
        });
        jPanel2.add(btn_agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 80, 35));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Titulo:");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Genero:");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, -1, -1));

        txt_nombrePelicula.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel2.add(txt_nombrePelicula, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 220, 170, 25));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Duración:");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Fecha:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 345, -1, -1));

        btn_imagen.setBackground(new java.awt.Color(35, 116, 235));
        btn_imagen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_imagen.setForeground(new java.awt.Color(255, 255, 255));
        btn_imagen.setText("Agregar imagen");
        btn_imagen.setBorder(null);
        btn_imagen.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btn_imagen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_imagenActionPerformed(evt);
            }
        });
        jPanel2.add(btn_imagen, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 170, 147, 30));

        label_imagen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/no-imagenes.jpg"))); // NOI18N
        jPanel2.add(label_imagen, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 30, 100, 130));

        txt_genero.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Acción", "Comedia", "Drama", "Terror", "Ciencia", "Ficción", "Romance", "Aventura" }));
        txt_genero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_generoActionPerformed(evt);
            }
        });
        jPanel2.add(txt_genero, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 260, 170, 25));

        btn_eliminar.setBackground(new java.awt.Color(255, 0, 0));
        btn_eliminar.setForeground(new java.awt.Color(255, 255, 255));
        btn_eliminar.setText("Eliminar");
        btn_eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminarActionPerformed(evt);
            }
        });
        jPanel2.add(btn_eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 440, 80, 35));

        txt_duracion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel2.add(txt_duracion, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 300, 90, 25));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("Minutos");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 300, -1, -1));

        btn_modificar.setBackground(new java.awt.Color(31, 163, 80));
        btn_modificar.setForeground(new java.awt.Color(255, 255, 255));
        btn_modificar.setText("Actualizar");
        btn_modificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_modificarActionPerformed(evt);
            }
        });
        jPanel2.add(btn_modificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 440, 100, 35));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel12.setText("Pelicula:");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));
        jPanel2.add(txt_pelicula_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 30, 150, -1));

        jButton1.setBackground(new java.awt.Color(51, 102, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Buscar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 30, -1, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel16.setText("Hora:");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, -1, -1));

        txt_numero_hora.setModel(new javax.swing.SpinnerNumberModel(1, 1, 12, 1));
        jPanel2.add(txt_numero_hora, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 390, 80, 25));

        txt_periodo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "am", "pm" }));
        jPanel2.add(txt_periodo, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 390, -1, 25));

        panel_principal.addTab("tab2", jPanel2);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tabla_peliculas_estados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Pelicula", "Genero", "Duración", "Estado"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tabla_peliculas_estados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabla_peliculas_estadosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabla_peliculas_estados);

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 70, -1, 400));

        label_imagen_estado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/no-imagenes.jpg"))); // NOI18N
        jPanel3.add(label_imagen_estado, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, 100, 130));

        titulo_pelicula_estado.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        titulo_pelicula_estado.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo_pelicula_estado.setText("Titulo");
        jPanel3.add(titulo_pelicula_estado, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 180, 180, -1));

        txt_estado.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_estado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "En emisión", "Finalizada" }));
        jPanel3.add(txt_estado, new org.netbeans.lib.awtextra.AbsoluteConstraints(134, 230, 110, 30));

        btn_actualizarEstado.setBackground(new java.awt.Color(0, 153, 0));
        btn_actualizarEstado.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_actualizarEstado.setForeground(new java.awt.Color(255, 255, 255));
        btn_actualizarEstado.setText("Actualizar");
        btn_actualizarEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_actualizarEstadoActionPerformed(evt);
            }
        });
        jPanel3.add(btn_actualizarEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 290, 110, 30));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setText("Estado:");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 230, -1, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel13.setText("Pelicula:");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));
        jPanel3.add(txt_buscar_pelicula_estado, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 30, 150, -1));

        jButton2.setBackground(new java.awt.Color(51, 102, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Buscar");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 30, -1, -1));

        panel_principal.addTab("tab3", jPanel3);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tabla_salas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Salas", "Estado", "Pelicula"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tabla_salas);

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 360, 150));

        tabla_pelicula_codigo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Codigo", "Pelicula"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tabla_pelicula_codigo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabla_pelicula_codigoMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tabla_pelicula_codigo);

        jPanel4.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 80, 320, 150));

        txt_codigo_pelicula.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel4.add(txt_codigo_pelicula, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 260, 140, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setText("PRECIO:");
        jPanel4.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 263, -1, -1));

        btn_precio.setBackground(new java.awt.Color(0, 102, 255));
        btn_precio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_precio.setForeground(new java.awt.Color(255, 255, 255));
        btn_precio.setText("Actualizar precio");
        btn_precio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_precioActionPerformed(evt);
            }
        });
        jPanel4.add(btn_precio, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 320, 160, 30));

        btn_asignar_pelicula.setBackground(new java.awt.Color(0, 102, 255));
        btn_asignar_pelicula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_asignar_pelicula.setForeground(new java.awt.Color(255, 255, 255));
        btn_asignar_pelicula.setText("Agregar a la sala");
        btn_asignar_pelicula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_asignar_peliculaActionPerformed(evt);
            }
        });
        jPanel4.add(btn_asignar_pelicula, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 320, 160, 30));
        jPanel4.add(txt_buscar_pelicula_codigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 40, 150, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setText("Pelicula:");
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 40, -1, -1));

        jButton3.setBackground(new java.awt.Color(51, 102, 255));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Buscar");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 40, -1, -1));

        tabla_precio.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null},
                {null},
                {null},
                {null}
            },
            new String [] {
                "Precio"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane6.setViewportView(tabla_precio);
        if (tabla_precio.getColumnModel().getColumnCount() > 0) {
            tabla_precio.getColumnModel().getColumn(0).setResizable(false);
        }

        jPanel4.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 130, 110));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel17.setText("CODIGO:");
        jPanel4.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 265, -1, -1));

        txt_precio.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel4.add(txt_precio, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 260, 130, -1));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel19.setText("Salas");
        jPanel4.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        panel_principal.addTab("tab4", jPanel4);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tabla_ventas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nombre y Apellido", "Pelicula", "Sala", "Asientos", "Fecha", "Pago"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane5.setViewportView(tabla_ventas);
        if (tabla_ventas.getColumnModel().getColumnCount() > 0) {
            tabla_ventas.getColumnModel().getColumn(0).setMinWidth(150);
        }

        jPanel5.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 740, 340));

        jButton4.setBackground(new java.awt.Color(255, 51, 51));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Eliminar");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, 740, 40));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel18.setText("Ventas");
        jPanel5.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel20.setText("Cliente:");
        jPanel5.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 30, -1, 30));

        txt_buscarVenta.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel5.add(txt_buscarVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 30, 140, 30));

        jButton5.setBackground(new java.awt.Color(51, 102, 255));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Buscar");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 30, 110, 30));

        panel_principal.addTab("tab5", jPanel5);

        getContentPane().add(panel_principal, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, 770, 530));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void recargarImagenesEnLabels() {
        JLabel[] labels = {label1, label2, label3, label4, label5, label6};  // Asegúrate de que estos son tus JLabel
        for (JLabel label : labels) {
            label.setIcon(null);  // Limpiar los íconos actuales antes de recargar
        }
        // Llamar a la función para cargar las imágenes pasando el arreglo de labels
        inicio.cargarImagenesEnLabels(labels);
    }

    public void insertarPelicula(String pelicula, String genero, String duracion, Date fechaEstreno, String horarioEstreno) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sql = "INSERT INTO peliculas (pelicula, genero, duracion, fecha_estreno, horario_estreno, estado) "
                + "VALUES (?, ?, ?, ?, ?, 'En emisión')";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, pelicula); // Nombre de la película
            pst.setString(2, genero); // Género
            pst.setString(3, duracion); // Duración como String
            pst.setDate(4, new java.sql.Date(fechaEstreno.getTime())); // Convierte java.util.Date a java.sql.Date
            pst.setString(5, horarioEstreno); // Horario de estreno

            int filasInsertadas = pst.executeUpdate();
            if (filasInsertadas > 0) {
                System.out.println("Película insertada correctamente.");
            }

            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String obtenerRutaImagen() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Imágenes", "jpg", "png", "gif"));

        int resultado = fileChooser.showOpenDialog(null);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoSeleccionado = fileChooser.getSelectedFile();
            String rutaImagen = archivoSeleccionado.getAbsolutePath();
            System.out.println("Ruta de la imagen seleccionada: " + rutaImagen);
            return rutaImagen;
        } else {
            System.out.println("No se seleccionó ninguna imagen.");
            return null;
        }
    }

    private String obtenerRutaImagenDeBaseDeDatos(String pelicula) {
        String rutaImagen = null;
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sql = "SELECT imagen FROM peliculas WHERE pelicula = ?";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, pelicula);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                rutaImagen = rs.getString("imagen");
            }

            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rutaImagen;
    }

    private void mostrarImagen(String rutaImagen, JLabel label_imagen) {
        if (rutaImagen != null) {
            ImageIcon icon = new ImageIcon(rutaImagen);
            Image imagen = icon.getImage().getScaledInstance(100, 130, Image.SCALE_SMOOTH); // Ajusta el tamaño
            label_imagen.setIcon(new ImageIcon(imagen));
        } else {
            ImageIcon iconoDefault = new ImageIcon(getClass().getResource("/img/no-imagenes.jpg"));
            Image imagenDefault = iconoDefault.getImage().getScaledInstance(100, 130, Image.SCALE_SMOOTH); // Ajusta el tamaño
            label_imagen.setIcon(new ImageIcon(imagenDefault));
            System.out.println("No se encontró la imagen, se ha cargado la imagen predeterminada.");
        }
    }

    public void actualizarRutaImagen() {
        // Verificar si se ha seleccionado una fila
        int filaSeleccionada = tabla_peliculas.getSelectedRow();
        if (filaSeleccionada != -1) {
            // Obtener el nombre de la película de la fila seleccionada
            String pelicula = (String) tabla_peliculas.getValueAt(filaSeleccionada, 0); // Asumiendo que la primera columna es el nombre de la película

            // Obtener la ruta de la imagen
            String rutaImagen = obtenerRutaImagen(); // Asegúrate de que esta función retorne la ruta

            if (rutaImagen != null && !rutaImagen.isEmpty()) {
                Conexion conexion = new Conexion();
                Connection con = conexion.conectar();
                String sql = "UPDATE peliculas SET imagen = ? WHERE pelicula = ?";

                try {
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, rutaImagen);
                    pst.setString(2, pelicula);

                    int filasActualizadas = pst.executeUpdate();
                    if (filasActualizadas > 0) {
                        System.out.println("Ruta de imagen actualizada correctamente.");
                    } else {
                        System.out.println("No se actualizó ninguna fila (la imagen podría no estar vacía).");
                    }

                    pst.close();
                } catch (SQLException e) {
                }
            } else {
                System.out.println("Ruta de imagen no válida.");
            }
        } else {
            System.out.println("Seleccione una fila de la tabla.");
        }
    }


    private void label_inicioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_label_inicioMouseClicked
        // TODO add your handling code here:
        panel_principal.setSelectedIndex(0);
        JLabel[] labels = {label1, label2, label3, label4, label5, label6};
        inicio.cargarImagenesEnLabels(labels);
        recargarImagenesEnLabels();
    }//GEN-LAST:event_label_inicioMouseClicked

    private void abrir_agregarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_abrir_agregarMouseClicked
        // TODO add your handling code here:
        panel_principal.setSelectedIndex(1);

    }//GEN-LAST:event_abrir_agregarMouseClicked

    private void btn_agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregarActionPerformed
        Date fecha = txt_fecha.getDate();
        String textoPelicula = txt_nombrePelicula.getText().trim(); // Eliminar espacios
        String textoGenero = (String) txt_genero.getSelectedItem();
        int duracionMinutos = (int) txt_duracion.getValue();
        String textoDuracion = duracionMinutos + " minutos";
        String numHora = txt_numero_hora.getValue().toString();
        String periodo = txt_periodo.getSelectedItem().toString(); // Convertir JComboBox a String
        String horarioCompleto = numHora + " " + periodo;

        if (textoPelicula.isEmpty() || "Seleccionar".equals(textoGenero) || textoDuracion.isEmpty() || fecha == null) {
            JOptionPane.showMessageDialog(null, "Por favor, completa todos los campos.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
        } else {
            // Llama a la función directamente con el objeto Date
            insertarPelicula(textoPelicula, textoGenero, textoDuracion, fecha, horarioCompleto);
            peli.cargarDatosPeliculas(tabla_peliculas);

        }


    }//GEN-LAST:event_btn_agregarActionPerformed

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

    private void btn_imagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_imagenActionPerformed
        // TODO add your handling code here:

        actualizarRutaImagen();
    }//GEN-LAST:event_btn_imagenActionPerformed

    private void tabla_peliculasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabla_peliculasMouseClicked
        // TODO add your handling code here:
        int filaSeleccionada = tabla_peliculas.getSelectedRow();
        if (filaSeleccionada != -1) {
            String genero = (String) tabla_peliculas.getValueAt(filaSeleccionada, 1);
            String duracion = (String) tabla_peliculas.getValueAt(filaSeleccionada, 2);
            String fechaEstrenoStr = (String) tabla_peliculas.getValueAt(filaSeleccionada, 3);
            String pelicula = (String) tabla_peliculas.getValueAt(filaSeleccionada, 0);
            String rutaImagen = obtenerRutaImagenDeBaseDeDatos(pelicula);
            mostrarImagen(rutaImagen, label_imagen);

            txt_nombrePelicula.setText(pelicula);
            txt_genero.setSelectedItem(genero);

            int duracionInt = Integer.parseInt(duracion.replace(" minutos", "").trim());

            txt_duracion.setValue(duracionInt);

            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
            Date fechaEstreno;
            try {
                fechaEstreno = formato.parse(fechaEstrenoStr);
                txt_fecha.setDate(fechaEstreno);

            } catch (ParseException ex) {
                Logger.getLogger(vistaMenu.class.getName()).log(Level.SEVERE, null, ex);
            }

            // Asignar la fecha al JDateChooser
        }

    }//GEN-LAST:event_tabla_peliculasMouseClicked

    private void txt_generoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_generoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_generoActionPerformed

    private void btn_eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminarActionPerformed
        // TODO add your handling code here:

        int filaSeleccionada = tabla_peliculas.getSelectedRow();
        if (filaSeleccionada != -1) {
            // Obtener el nombre de la película desde la fila seleccionada
            String pelicula = (String) tabla_peliculas.getValueAt(filaSeleccionada, 0);

            // Confirmar antes de eliminar
            int confirmacion = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que deseas eliminar la película '" + pelicula + "'?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                // Eliminar la película de la base de datos
                boolean eliminado = peli.eliminarPelicula(pelicula);

                if (eliminado) {
                    // Si se eliminó en la base de datos, también eliminar del JTable
                    DefaultTableModel model = (DefaultTableModel) tabla_peliculas.getModel();
                    model.removeRow(filaSeleccionada);
                    recargarImagenesEnLabels();
                } else {
                    // Mostrar mensaje si no se eliminó
                    JOptionPane.showMessageDialog(null, "La película no se eliminó.", "Información", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Selecciona una película para eliminar.");
        }
    }//GEN-LAST:event_btn_eliminarActionPerformed

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        // TODO add your handling code here:
        this.setExtendedState(1);
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_jLabel8MouseClicked

    private void btn_modificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_modificarActionPerformed

        int selectedRow = tabla_peliculas.getSelectedRow(); // Fila seleccionada
        if (selectedRow != -1) {
            // Obtener el nombre de la película
            String nombrePelicula = (String) tabla_peliculas.getValueAt(selectedRow, 0);

            String nuevaPelicula = txt_nombrePelicula.getText().trim();
            String nuevoGenero = (String) txt_genero.getSelectedItem();
            int duracionMinutos = (int) txt_duracion.getValue();
            String nuevaDuracion = duracionMinutos + " minutos";
            Date nuevaFechaEstreno = txt_fecha.getDate();

            // Verificar que los campos no estén vacíos
            if (nuevaPelicula.isEmpty() || nuevoGenero.equals("Seleccionar") || nuevaDuracion.isEmpty() || nuevaFechaEstreno == null) {
                JOptionPane.showMessageDialog(null, "Por favor, completa todos los campos.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            } else {
                // Llama a la función para modificar la película usando el nombre
                peli.modificarPelicula(nuevaPelicula, nuevoGenero, nuevaDuracion, nuevaFechaEstreno, nombrePelicula); // Usa nombrePelicula como identificador

                // Recargar la tabla después de la modificación
                peli.cargarDatosPeliculas(tabla_peliculas);
            }
        }

    }//GEN-LAST:event_btn_modificarActionPerformed

    private void abrir_editarProyeccionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_abrir_editarProyeccionMouseClicked
        panel_principal.setSelectedIndex(2);
        peli.cargarDatosEstado(tabla_peliculas_estados);
    }//GEN-LAST:event_abrir_editarProyeccionMouseClicked

    private void btn_actualizarEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_actualizarEstadoActionPerformed

        int selectedRow = tabla_peliculas_estados.getSelectedRow();
        String nuevoEstado = (String) txt_estado.getSelectedItem();

        if (selectedRow != -1) {
            if (!nuevoEstado.equals("Seleccionar")) {
                String nombrePelicula = (String) tabla_peliculas.getValueAt(selectedRow, 0);

                peli.modificarEstadoPelicula(nuevoEstado, nombrePelicula);
                peli.cargarDatosEstado(tabla_peliculas_estados);
                recargarImagenesEnLabels();

            } else {
                JOptionPane.showMessageDialog(null, "Selecciona un estado válido.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Selecciona una película.");
        }

    }//GEN-LAST:event_btn_actualizarEstadoActionPerformed

    private void tabla_peliculas_estadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabla_peliculas_estadosMouseClicked
        // TODO add your handling code here:
        int selectedRow = tabla_peliculas_estados.getSelectedRow();
        String nombrePelicula = (String) tabla_peliculas.getValueAt(selectedRow, 0);
        titulo_pelicula_estado.setText(nombrePelicula);
        String rutaImagen = obtenerRutaImagenDeBaseDeDatos(nombrePelicula);
        mostrarImagen(rutaImagen, label_imagen_estado);

    }//GEN-LAST:event_tabla_peliculas_estadosMouseClicked

    private void btn_editar_salaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_editar_salaMouseClicked
        // TODO add your handling code here:
        panel_principal.setSelectedIndex(3);
        peli.cargarDatosSalas(tabla_salas);
        peli.cargarDatosPeliculaCodigo(tabla_pelicula_codigo);
        peli.cargarDatosPrecios(tabla_precio);

    }//GEN-LAST:event_btn_editar_salaMouseClicked

    private void tabla_pelicula_codigoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabla_pelicula_codigoMouseClicked
        // TODO add your handling code here:
        int filaSeleccionada = tabla_pelicula_codigo.getSelectedRow();

        if (filaSeleccionada != -1) { // Verificar que se haya seleccionado una fila
            int valor = (int) tabla_pelicula_codigo.getValueAt(filaSeleccionada, 0);
            txt_codigo_pelicula.setValue(valor); // Asignar directamente el valor al text field
            System.out.println("Valor obtenido: " + valor);
        }


    }//GEN-LAST:event_tabla_pelicula_codigoMouseClicked

    private void btn_asignar_peliculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_asignar_peliculaActionPerformed
        try {
            int id_pelicula = (Integer) txt_codigo_pelicula.getValue();

            // Obtener el id de la sala seleccionada en la tabla
            int selectedRow = tabla_salas.getSelectedRow();
            if (selectedRow != -1) { // Verificar que se haya seleccionado una fila
                String nombre_sala = (String) tabla_salas.getValueAt(selectedRow, 0);

                // Llamar al método para asignar la película a la sala
                peli.asignarPeliculaASala(nombre_sala, id_pelicula);
                peli.cargarDatosSalas(tabla_salas);

            } else {
                System.out.println("Por favor, seleccione una sala.");
            }
        } catch (NumberFormatException ex) {
            System.out.println("Por favor, ingrese un código de película válido.");
        }

    }//GEN-LAST:event_btn_asignar_peliculaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        peli.buscarPeliculaPorNombre(tabla_peliculas, txt_pelicula_buscar.getText());


    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:

        peli.buscarPeliculaPorNombreEstado(tabla_peliculas_estados, txt_buscar_pelicula_estado.getText());
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:

        peli.buscarPeliculaCodigoPorNombre(tabla_pelicula_codigo, txt_buscar_pelicula_codigo.getText());
    }//GEN-LAST:event_jButton3ActionPerformed

    private void btn_salirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_salirMouseClicked
        // TODO add your handling code here:

        usuario_administrador usuario_administrador = new usuario_administrador();
        usuario_administrador.setVisible(true);
        usuario_administrador.setLocationRelativeTo(null);
        dispose();

    }//GEN-LAST:event_btn_salirMouseClicked

    private void abrir_editarProyeccion3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_abrir_editarProyeccion3MouseClicked
        venta.cargarDatosVentas(tabla_ventas);
        panel_principal.setSelectedIndex(4);
    }//GEN-LAST:event_abrir_editarProyeccion3MouseClicked

    private void btn_precioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_precioActionPerformed
        // TODO add your handling code here:
        peli.modificarPrecio(txt_precio);
        peli.cargarDatosPrecios(tabla_precio);
    }//GEN-LAST:event_btn_precioActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = tabla_ventas.getSelectedRow();
        if (filaSeleccionada != -1) {
            // Obtener el nombre completo desde la fila seleccionada
            String nombreCompleto = (String) tabla_ventas.getValueAt(filaSeleccionada, 0);
            String nombreSala = (String) tabla_ventas.getValueAt(filaSeleccionada, 2);
            String asientosVentas = (String) tabla_ventas.getValueAt(filaSeleccionada, 3);
            String fechaVenta = (String) tabla_ventas.getValueAt(filaSeleccionada, 4);
            // Separar el nombre completo en nombre y apellido
            String[] partes = nombreCompleto.split(" ");  // Dividir por el espacio

            if (partes.length >= 2) {
                String nombre = partes[0];  
                String apellido = partes[1];  
                venta.eliminarVenta(nombre, apellido, nombreSala, asientosVentas, fechaVenta);
                venta.cargarDatosVentas(tabla_ventas);
            } else {
                // Si no hay suficientes partes, mostrar un error
                System.out.println("Error: El nombre completo no tiene el formato esperado.");
            }
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        String cliente = txt_buscarVenta.getText().trim();
        venta.buscarVentaPorCliente(tabla_ventas, cliente);
    }//GEN-LAST:event_jButton5ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel abrir_agregar;
    private javax.swing.JLabel abrir_editarProyeccion;
    private javax.swing.JLabel abrir_editarProyeccion3;
    private javax.swing.JButton btn_actualizarEstado;
    private javax.swing.JButton btn_agregar;
    private javax.swing.JButton btn_asignar_pelicula;
    private javax.swing.JLabel btn_editar_sala;
    private javax.swing.JButton btn_eliminar;
    private javax.swing.JButton btn_imagen;
    private javax.swing.JButton btn_modificar;
    private javax.swing.JButton btn_precio;
    private javax.swing.JLabel btn_salir;
    private javax.swing.JLabel header;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JLabel label1;
    private javax.swing.JLabel label2;
    private javax.swing.JLabel label3;
    private javax.swing.JLabel label4;
    private javax.swing.JLabel label5;
    private javax.swing.JLabel label6;
    private javax.swing.JLabel label_imagen;
    private javax.swing.JLabel label_imagen_estado;
    private javax.swing.JLabel label_inicio;
    private javax.swing.JLabel lateral;
    private javax.swing.JLabel nombre_usuario;
    private javax.swing.JTabbedPane panel_principal;
    private javax.swing.JTable tabla_pelicula_codigo;
    private javax.swing.JTable tabla_peliculas;
    private javax.swing.JTable tabla_peliculas_estados;
    private javax.swing.JTable tabla_precio;
    private javax.swing.JTable tabla_salas;
    private javax.swing.JTable tabla_ventas;
    private javax.swing.JLabel titulo_pelicula_estado;
    private javax.swing.JTextField txt_buscarVenta;
    private javax.swing.JTextField txt_buscar_pelicula_codigo;
    private javax.swing.JTextField txt_buscar_pelicula_estado;
    private javax.swing.JSpinner txt_codigo_pelicula;
    private javax.swing.JSpinner txt_duracion;
    private javax.swing.JComboBox<String> txt_estado;
    private com.toedter.calendar.JDateChooser txt_fecha;
    private javax.swing.JComboBox<String> txt_genero;
    private javax.swing.JTextField txt_nombrePelicula;
    private javax.swing.JSpinner txt_numero_hora;
    private javax.swing.JTextField txt_pelicula_buscar;
    private javax.swing.JComboBox<String> txt_periodo;
    private javax.swing.JTextField txt_precio;
    // End of variables declaration//GEN-END:variables
}
