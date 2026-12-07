package Logica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Pelicula {

    public void cargarDatosPeliculas(JTable tabla_peliculas) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sql = "SELECT pelicula, genero, duracion, fecha_estreno, horario_estreno FROM peliculas ORDER BY fecha_estreno DESC";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tabla_peliculas.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                String[] fila = {
                    rs.getString("pelicula"),
                    rs.getString("genero"),
                    rs.getString("duracion"),
                    rs.getDate("fecha_estreno").toString(),
                    rs.getString("horario_estreno")
                };
                model.addRow(fila);
            }

            rs.close();
            pst.close();
            conexion.desconectar(con);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean eliminarPelicula(String pelicula) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sqlConsultaEstado = "SELECT estado FROM peliculas WHERE pelicula = ?";
        String sqlEliminar = "DELETE FROM peliculas WHERE pelicula = ?";

        try {
            // Verificar el estado de la película
            PreparedStatement pstConsulta = con.prepareStatement(sqlConsultaEstado);
            pstConsulta.setString(1, pelicula);
            ResultSet rs = pstConsulta.executeQuery();

            if (rs.next()) {
                String estado = rs.getString("estado");

                if ("finalizada".equalsIgnoreCase(estado)) {
                    // Si el estado es 'finalizada', eliminar la película
                    PreparedStatement pstEliminar = con.prepareStatement(sqlEliminar);
                    pstEliminar.setString(1, pelicula);

                    int filasEliminadas = pstEliminar.executeUpdate();
                    pstEliminar.close();

                    rs.close();
                    pstConsulta.close();
                    conexion.desconectar(con);

                    return filasEliminadas > 0; // Devuelve true si se eliminó
                } else {
                    // Mostrar advertencia si no está finalizada
                    JOptionPane.showMessageDialog(null, "La película no puede eliminarse porque no está en estado 'finalizada'.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(null, "La película no existe en la base de datos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }

            rs.close();
            pstConsulta.close();
            conexion.desconectar(con);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error al intentar eliminar la película:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        return false; // Si no se eliminó, devuelve false
    }

    public void buscarPeliculaPorNombre(JTable tabla_peliculas, String nombrePelicula) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        String sql = "SELECT pelicula, genero, duracion, fecha_estreno FROM peliculas WHERE LOWER(pelicula) LIKE LOWER(?) ORDER BY fecha_estreno DESC";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "%" + nombrePelicula + "%"); // Usamos el operador LIKE para buscar coincidencias parciales

            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tabla_peliculas.getModel();
            model.setRowCount(0); // Limpiar la tabla antes de cargar nuevos datos

            while (rs.next()) {
                String[] fila = {
                    rs.getString("pelicula"),
                    rs.getString("genero"),
                    rs.getString("duracion"),
                    rs.getDate("fecha_estreno").toString()
                };
                model.addRow(fila); // Agregar la fila al modelo de la tabla
            }

            rs.close();
            pst.close();
            conexion.desconectar(con);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modificarPelicula(String nuevaPelicula, String genero, String duracion, Date fechaEstreno, String nombrePelicula) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        // Cambia el SQL para usar el nombre de la película en la cláusula WHERE
        String sql = "UPDATE peliculas SET pelicula = ?, genero = ?, duracion = ?, fecha_estreno = ? WHERE pelicula = ?";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, nuevaPelicula); // Nuevo nombre de película
            pst.setString(2, genero);
            pst.setString(3, duracion);
            pst.setDate(4, new java.sql.Date(fechaEstreno.getTime()));
            pst.setString(5, nombrePelicula); // Usar el nombre de la película existente

            int filasActualizadas = pst.executeUpdate();
            if (filasActualizadas > 0) {
                System.out.println("Película modificada correctamente.");
            }

            pst.close();
            conexion.desconectar(con);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void cargarDatosEstado(JTable tabla_peliculas) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sql = "SELECT pelicula, genero, duracion, estado FROM peliculas ORDER BY fecha_estreno DESC";
        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tabla_peliculas.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                String[] fila = {
                    rs.getString("pelicula"),
                    rs.getString("genero"),
                    rs.getString("duracion"),
                    rs.getString("estado")
                };
                model.addRow(fila);
            }

            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void buscarPeliculaPorNombreEstado(JTable tabla_peliculas, String nombrePelicula) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        // Consulta SQL para buscar películas cuyo nombre coincida parcialmente con el valor ingresado
        String sql = "SELECT pelicula, genero, duracion, estado FROM peliculas WHERE LOWER(pelicula) LIKE LOWER(?) ORDER BY fecha_estreno DESC";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "%" + nombrePelicula + "%"); // Usamos el operador LIKE para buscar coincidencias parciales

            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tabla_peliculas.getModel();
            model.setRowCount(0); // Limpiar la tabla antes de cargar nuevos datos

            while (rs.next()) {
                String[] fila = {
                    rs.getString("pelicula"),
                    rs.getString("genero"),
                    rs.getString("duracion"),
                    rs.getString("estado")
                };
                model.addRow(fila); // Agregar la fila al modelo de la tabla
            }

            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modificarEstadoPelicula(String estado, String nombrePelicula) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        // Cambia el SQL para usar el nombre de la película en la cláusula WHERE
        String sql = "UPDATE peliculas SET estado = ? WHERE pelicula = ?";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, estado);
            pst.setString(2, nombrePelicula);

            int filasActualizadas = pst.executeUpdate();
            if (filasActualizadas > 0) {
                System.out.println("Película modificada correctamente.");
            }

            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void asignarPeliculaASala(int idSala, String idPelicula) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        // SQL para actualizar el id_pelicula en la tabla de salas
        String sql = "UPDATE salas SET id_pelicula = ? WHERE id_sala = ?";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, idPelicula); // ID de la película a asignar
            pst.setInt(2, idSala); // ID de la sala que se va a actualizar

            int filasActualizadas = pst.executeUpdate();
            if (filasActualizadas > 0) {
                System.out.println("Película asignada a la sala correctamente.");
            }

            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void cargarDatosSalas(JTable tablaSalas) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sql = "SELECT s.nombre, s.estado_sala, "
                + "COALESCE(p.pelicula, 'Ninguna') AS nombre_pelicula "
                + "FROM salas s "
                + "LEFT JOIN peliculas p ON s.id_pelicula = p.id_pelicula "
                + "ORDER BY s.nombre";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tablaSalas.getModel();
            model.setRowCount(0); // Limpiar la tabla antes de cargar nuevos datos
            while (rs.next()) {
                String[] fila = {
                    rs.getString("nombre"), // Cambia a "nombre"
                    rs.getString("estado_sala"), // Cambia a "estado_sala"
                    rs.getString("nombre_pelicula") // Este nombre es correcto
                };
                model.addRow(fila); // Agregar la fila al modelo de la tabla
            }

            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void cargarDatosPeliculaCodigo(JTable tabla_peliculas) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sql = "SELECT id_pelicula, pelicula FROM peliculas WHERE estado = 'En emisión' ORDER BY id_pelicula DESC";
        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tabla_peliculas.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_pelicula"),
                    rs.getString("pelicula")
                };
                model.addRow(fila);
            }

            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void buscarPeliculaCodigoPorNombre(JTable tabla_peliculas, String nombrePelicula) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        // Consulta SQL para buscar películas en emisión cuyo nombre coincida parcialmente con el valor ingresado
        String sql = "SELECT id_pelicula, pelicula FROM peliculas WHERE estado = 'En emisión' AND LOWER(pelicula) LIKE LOWER(?) ORDER BY id_pelicula DESC";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "%" + nombrePelicula + "%"); // Usamos LIKE para buscar coincidencias parciales con el nombre

            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tabla_peliculas.getModel();
            model.setRowCount(0); // Limpiar la tabla antes de cargar nuevos datos

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_pelicula"),
                    rs.getString("pelicula")
                };
                model.addRow(fila); // Agregar la fila al modelo de la tabla
            }

            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void asignarPeliculaASala(String nombreSala, int idPelicula) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sql = "UPDATE salas SET id_pelicula = ? WHERE nombre = ?";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, idPelicula); // Asignar el nuevo id_pelicula
            pst.setString(2, nombreSala); // Especificar el nombre de la sala a la que se asignará la película

            int filasActualizadas = pst.executeUpdate();
            if (filasActualizadas > 0) {
                System.out.println("Película asignada a la sala correctamente.");
            } else {
                System.out.println("No se encontró la sala con el nombre especificado.");
            }

            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void cargarDatosPrecios(JTable tabla_precios) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sql = "SELECT precio FROM precios ORDER BY precio DESC";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tabla_precios.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                double precio = rs.getDouble("precio");
                String precioFormateado = "S/ " + precio;

                String[] fila = {precioFormateado};
                model.addRow(fila);
            }

            rs.close();
            pst.close();
            conexion.desconectar(con);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modificarPrecio(JTextField txtNuevoPrecio) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        String sql = "UPDATE precios SET precio = ? WHERE id_precio = 1";

        try {
            // Obtiene el nuevo precio desde el JTextField
            double nuevoPrecio = Double.parseDouble(txtNuevoPrecio.getText().trim());

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setDouble(1, nuevoPrecio);

            // Ejecuta la consulta
            int filasActualizadas = pst.executeUpdate();
            if (filasActualizadas > 0) {
                JOptionPane.showMessageDialog(null,
                        "Precio actualizado correctamente a: S/ " + nuevoPrecio,
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                        "No se encontró un registro con ID 1 para actualizar.",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
            }

            pst.close();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Error: El texto ingresado no es un número válido.",
                    "Error de formato",
                    JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al actualizar el precio: " + e.getMessage(),
                    "Error de base de datos",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

}
