package maicoll.Conexion;

import java.sql.Connection;
import java.sql.DriverManager;

import javax.swing.JOptionPane;

public class ConexionMysql {
   private static final String URL = "jdbc:mysql://localhost:3309/Persistencia";
   private static final String USER = "root";
   private static final String PASSWORD = "admin";

   public static Connection conectar(){
      Connection conexion = null;
      try {
         Class.forName("com.mysql.cj.jdbc.Driver");
         conexion = DriverManager.getConnection(URL, USER, PASSWORD);
         JOptionPane.showMessageDialog(null,"Conexion exitosa");
      } catch (Exception e) {
         JOptionPane.showMessageDialog(null, "Hubo error en la conexion con la base de datos");
         e.printStackTrace();
      }
      return conexion;
   }
}
