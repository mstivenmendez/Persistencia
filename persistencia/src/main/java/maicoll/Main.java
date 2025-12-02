package maicoll;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JOptionPane;

import maicoll.Conexion.ConexionMysql;

public class Main {
   public static void main(String[] args) {

      String query = " INSERT INTO Usuario(nombre) VALUES(?)";

      try (Connection conexion = ConexionMysql.conectar();
            PreparedStatement stmt = conexion.prepareStatement(query)) {

         try {
            String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del usuario");
            stmt.setString(1, nombre);
         } catch (Exception ex) {
            ex.printStackTrace();
         }

         var filas = stmt.executeUpdate();
         JOptionPane.showMessageDialog(null, "Usuario ingresado");
         JOptionPane.showMessageDialog(null, "Filas afectadas: " + filas);

      } catch (Exception e) {
         e.printStackTrace();
         JOptionPane.showMessageDialog(null, "Hubo error en la hora de guardar datos");
      }

      
   }
}
