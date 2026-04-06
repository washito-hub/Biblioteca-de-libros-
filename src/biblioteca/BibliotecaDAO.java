/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author BRANDON
 */
import java.sql.*;

public class BibliotecaDAO {

    public void agregarLibro(String titulo, String autor) {
        String sql = "INSERT INTO libros (titulo, autor) VALUES (?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setString(2, autor);
            ps.executeUpdate();

            System.out.println("Libro agregado");

        } catch (SQLException e) {
            System.out.println("Error al agregar: " + e.getMessage());
        }
    }

    public void eliminarLibro(String titulo) {
        String sql = "DELETE FROM libros WHERE titulo = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, titulo);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Libro eliminado");
            } else {
                System.out.println("No encontrado");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }

    public boolean buscarLibro(String titulo) {
        String sql = "SELECT * FROM libros WHERE titulo = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Encontrado: " + rs.getString("titulo"));
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }

        return false;
    }

    public void listarLibros() {
        String sql = "SELECT * FROM libros";

        try (Connection conn = ConexionBD.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nLista:");
            while (rs.next()) {
                System.out.println(rs.getString("titulo") + " - " + rs.getString("autor"));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
    }

    
}


