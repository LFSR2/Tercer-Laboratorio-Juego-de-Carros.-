package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ConexionBD {
    // usamos la misma ruta y clave ("1234")utilizando la BD del juego_carros
    private String url = "jdbc:mysql://localhost:3306/juego_carros";
    private String usuario = "root";
    private String contrasena = "1234";
    private Connection conexion = null;

    public Connection conectar() {
        try {
            conexion = DriverManager.getConnection(url, usuario, contrasena);
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al conectar la base de datos: " + error.getMessage());
        }
        return conexion;
    }

    //  guardar puntaje al chocar
    public void guardarPuntaje(String piloto, int puntaje) {
        String sql = "INSERT INTO puntajes (piloto, puntaje) VALUES (?, ?)";
        
        //se llama el metodo conectar
        try (Connection con = this.conectar(); 
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (con != null) {
                ps.setString(1, piloto);
                ps.setInt(2, puntaje);
                ps.executeUpdate();
                System.out.println("¡Puntaje registrado con éxito en MySQL!");
            }
            
        } catch (SQLException e) {
            System.out.println("Error al insertar el puntaje: " + e.getMessage());
        }
    }

    // obtener el podio top 3
    public ArrayList<String> obtenerTop3() {
        ArrayList<String> lista = new ArrayList<>();
        String sql = "SELECT piloto, puntaje FROM puntajes ORDER BY puntaje DESC LIMIT 3"; 
        
        try (Connection con = this.conectar();
             PreparedStatement ps = con.prepareStatement(con.prepareStatement(sql).toString() != null ? sql : sql);
             ResultSet rs = ps.executeQuery()) {
            
            if (con != null) {
                int puesto = 1;
                while (rs.next()) {
                    String fila = puesto + ". " + rs.getString("piloto") + " - " + rs.getInt("puntaje") + " pts";
                    lista.add(fila);
                    puesto++;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar el Top 3: " + e.getMessage());
        }
        return lista;
    }
}