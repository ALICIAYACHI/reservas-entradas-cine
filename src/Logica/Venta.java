package Logica;

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Venta {

    public void insertarVenta(String nombreCliente, String apellidoCliente, String nombreSala,
            String nombrePelicula, String asientosSeleccionados, double pagoTotal) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        // Consulta SQL que utiliza directamente el nombre de la sala
        String sql = "INSERT INTO ventas (id_cliente, id_pelicula, nombre_sala, asientos, pago) "
                + "VALUES ((SELECT id_cliente FROM clientes WHERE nombre = ? AND apellido = ?), "
                + "(SELECT id_pelicula FROM peliculas WHERE pelicula = ?), ?, ?, ?)";

        try (PreparedStatement pst = con.prepareStatement(sql)) {
            // Parametrizar los datos
            pst.setString(1, nombreCliente);           // Nombre del cliente
            pst.setString(2, apellidoCliente);         // Apellido del cliente
            pst.setString(3, nombrePelicula);          // Nombre de la película
            pst.setString(4, nombreSala);              // Nombre de la sala (como String)
            pst.setString(5, asientosSeleccionados);   // Lista de asientos seleccionados
            pst.setDouble(6, pagoTotal);               // Total a pagar

            int filasInsertadas = pst.executeUpdate();
            if (filasInsertadas > 0) {
                System.out.println("Venta registrada correctamente.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void cargarDatosVentas(JTable tabla_ventas) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        // Consulta SQL para obtener los datos con el nombre de la sala desde la tabla ventas
        String sql = """
    SELECT 
        (c.nombre || ' ' || c.apellido) AS cliente,
        p.pelicula,
        v.nombre_sala,
        v.asientos,
        v.fecha_venta,
        v.pago
    FROM 
        ventas v
    JOIN 
        clientes c ON v.id_cliente = c.id_cliente
    JOIN 
        peliculas p ON v.id_pelicula = p.id_pelicula
    ORDER BY 
        v.fecha_venta DESC
    """;

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            // Obtener el modelo de la tabla
            DefaultTableModel model = (DefaultTableModel) tabla_ventas.getModel();
            model.setRowCount(0); // Limpiar filas anteriores

            boolean hayDatos = false; // Variable para comprobar si hay datos

            // Recorrer el ResultSet y añadir filas
            while (rs.next()) {
                hayDatos = true; // Si entra aquí, hay datos
                String[] fila = {
                    rs.getString("cliente"), // Nombre y apellido combinados
                    rs.getString("pelicula"),
                    rs.getString("nombre_sala"),
                    rs.getString("asientos"),
                    rs.getDate("fecha_venta").toString(),
                    "S/ " + String.format("%.2f", rs.getDouble("pago")) // Formato del pago
                };
                model.addRow(fila);
            }

            // Comprobar si no hay datos
            if (!hayDatos) {
                System.out.println("El ResultSet está vacío. No hay datos para mostrar.");
            } else {
                System.out.println("Datos cargados exitosamente en la tabla.");
            }

            rs.close();
            pst.close();
            conexion.desconectar(con);

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error al cargar los datos: " + e.getMessage());
        }
    }

    public void buscarVentaPorCliente(JTable tabla_ventas, String cliente) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();

        // Consulta SQL para buscar ventas por nombre y apellido del cliente
        String sql = """
    SELECT 
        (c.nombre || ' ' || c.apellido) AS cliente,
        p.pelicula,
        v.nombre_sala,
        v.asientos,
        v.fecha_venta,
        v.pago
    FROM 
        ventas v
    JOIN 
        clientes c ON v.id_cliente = c.id_cliente
    JOIN 
        peliculas p ON v.id_pelicula = p.id_pelicula
    WHERE 
        LOWER(c.nombre || ' ' || c.apellido) LIKE LOWER(?)
    ORDER BY 
        v.fecha_venta DESC
    """;

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "%" + cliente + "%"); // Usamos LIKE para coincidencias parciales

            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tabla_ventas.getModel();
            model.setRowCount(0); // Limpiar la tabla antes de cargar nuevos datos

            boolean hayDatos = false; // Variable para verificar si se encontraron datos

            // Recorrer el ResultSet y agregar filas al modelo de la tabla
            while (rs.next()) {
                hayDatos = true;
                String[] fila = {
                    rs.getString("cliente"),
                    rs.getString("pelicula"),
                    rs.getString("nombre_sala"),
                    rs.getString("asientos"),
                    rs.getDate("fecha_venta").toString(),
                    "S/ " + String.format("%.2f", rs.getDouble("pago"))
                };
                model.addRow(fila); // Agregar fila al modelo
            }

            // Mensaje de resultado
            if (!hayDatos) {
                System.out.println("No se encontraron ventas para el cliente especificado.");
            } else {
                System.out.println("Búsqueda completada exitosamente.");
            }

            rs.close();
            pst.close();
            conexion.desconectar(con);

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error al buscar ventas: " + e.getMessage());
        }
    }

    public void liberarAsientos(String nombreSala, String asientosSeleccionados) {
        try {
            Connection con = new Conexion().conectar(); // Conectar a la base de datos

            // Dividir la lista de asientos (por ejemplo: "1, 2, 3")
            String[] listaAsientos = asientosSeleccionados.split(", ");

            for (String asiento : listaAsientos) {
                int numeroAsiento = Integer.parseInt(asiento.trim()); // Convertir a entero

                // Actualiza el estado del asiento en la base de datos
                String sql = "UPDATE asientos SET estado = 'Libre' "
                        + "WHERE id_sala = (SELECT id_sala FROM salas WHERE nombre = ?) AND numero = ?";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setString(1, nombreSala);
                stmt.setInt(2, numeroAsiento); // Número del asiento
                stmt.executeUpdate();
                stmt.close();
            }

            con.close(); // Cerrar la conexión
            System.out.println("Asientos liberados correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error al liberar asientos: " + e.getMessage());
        }
    }

    public boolean eliminarVenta(String nombreCliente, String apellidoCliente, String nombreSala, String asientosComprados, String fechaVenta) {
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        String sqlConsulta = "SELECT id_venta FROM ventas WHERE nombre_sala = ? AND asientos = ? AND id_cliente = (SELECT id_cliente FROM clientes WHERE nombre = ? AND apellido = ?) AND TO_CHAR(fecha_venta, 'YYYY-MM-DD') = ?";
        String sqlEliminar = "DELETE FROM ventas WHERE nombre_sala = ? AND asientos = ? AND id_cliente = (SELECT id_cliente FROM clientes WHERE nombre = ? AND apellido = ?) AND TO_CHAR(fecha_venta, 'YYYY-MM-DD') = ?";

        try {
            // Verificar si la venta existe con los parámetros proporcionados
            PreparedStatement pstConsulta = con.prepareStatement(sqlConsulta);
            pstConsulta.setString(1, nombreSala);
            pstConsulta.setString(2, asientosComprados);
            pstConsulta.setString(3, nombreCliente);
            pstConsulta.setString(4, apellidoCliente);
            pstConsulta.setString(5, fechaVenta);
            ResultSet rs = pstConsulta.executeQuery();

            if (rs.next()) {
                // Venta encontrada, proceder con la eliminación
                PreparedStatement pstEliminar = con.prepareStatement(sqlEliminar);
                pstEliminar.setString(1, nombreSala);
                pstEliminar.setString(2, asientosComprados);
                pstEliminar.setString(3, nombreCliente);
                pstEliminar.setString(4, apellidoCliente);
                pstEliminar.setString(5, fechaVenta);

                int filasEliminadas = pstEliminar.executeUpdate();
                pstEliminar.close();

                if (filasEliminadas > 0) {
                    // Liberar los asientos después de la eliminación de la venta
                    liberarAsientos(nombreSala, asientosComprados); // Llama a liberar asientos
                    JOptionPane.showMessageDialog(null, "Venta eliminada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    return true;  // Venta eliminada con éxito
                } else {
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar la venta.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró la venta con los parámetros proporcionados.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }

            rs.close();
            pstConsulta.close();
            conexion.desconectar(con);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error al intentar eliminar la venta:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        return false; // Si no se eliminó, devuelve false
    }
}
