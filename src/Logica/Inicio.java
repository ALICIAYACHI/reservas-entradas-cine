package Logica;

import java.awt.Image;
import java.awt.MediaTracker;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class Inicio {

    public void cargarImagenesEnLabels(JLabel[] labels) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String query = "SELECT imagen FROM peliculas WHERE id_pelicula IN "
                + "(SELECT id_pelicula FROM salas WHERE estado_sala = 'Ocupada') "
                + "FETCH FIRST 6 ROWS ONLY";
        List<String> imagenes = new ArrayList<>();
        String imagenPorDefecto = "/img/no-imagenes.jpg";  // Ruta de la imagen por defecto

        // Paso 1: Ejecutar la consulta y obtener las rutas de las imágenes
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String imagen = rs.getString("imagen");
                // Si la imagen es NULL, usar la imagen por defecto
                if (imagen == null || imagen.isEmpty()) {
                    imagenes.add(imagenPorDefecto);
                } else {
                    imagenes.add(imagen);  // Guardar la ruta de la imagen
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return;  // Salir de la función si ocurre un error en la consulta
        }

        // Paso 2: Asignar las imágenes redimensionadas a los JLabel
        try {
            for (int i = 0; i < imagenes.size() && i < labels.length; i++) {
                String ruta = imagenes.get(i);

                // Cargar la imagen, considerando que puede ser un recurso o una ruta local
                ImageIcon icon;
                if (ruta.startsWith("/")) {
                    // Si la ruta comienza con '/', cargar como recurso
                    icon = new ImageIcon(getClass().getResource(ruta));
                } else {
                    // Cargar como ruta local
                    icon = new ImageIcon(ruta);
                }

                // Comprobar si la imagen se cargó correctamente
                if (icon.getImageLoadStatus() == MediaTracker.ERRORED) {
                    icon = new ImageIcon(getClass().getResource(imagenPorDefecto));  // Cargar imagen por defecto si hay error
                }

                Image image = icon.getImage();  // Obtener la imagen original

                // Redimensionar la imagen a 100x130 píxeles
                Image scaledImage = image.getScaledInstance(100, 130, Image.SCALE_SMOOTH);
                icon = new ImageIcon(scaledImage);  // Crear un nuevo ImageIcon con la imagen redimensionada

                labels[i].setIcon(icon);  // Asignar la imagen redimensionada al JLabel
            }
            conexion.desconectar(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

}
