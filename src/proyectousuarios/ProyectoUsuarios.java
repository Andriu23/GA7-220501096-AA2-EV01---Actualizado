/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectousuarios;

/**
 *
 * @author satok
 */
import java.sql.*;
public class ProyectoUsuarios {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String usuario = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/tiendaonline";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        try {
            // TODO code application logic here
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.getLogger(ProyectoUsuarios.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        try {
            conexion = DriverManager.getConnection(url,usuario,password);
            statement = conexion.createStatement();
            rs = statement.executeQuery("SELECT * FROM USUARIO");
            rs.next();
            do{
               System.out.println(rs.getInt("id") +":"+ rs.getString("nombre") +" "+ rs.getString("correo"));
            }while (rs.next());
            
            //Insert 
            statement.executeUpdate("INSERT INTO USUARIO VALUES(18,'Tatiana','tatiana_forero@soy.sena.edu.co','8590')");
            System.out.println("");
            rs = statement.executeQuery("SELECT * FROM USUARIO");
            rs.next();
            do{
               System.out.println(rs.getInt("id") +":"+ rs.getString("nombre") +" "+ rs.getString("correo"));
            }while (rs.next());
            
            //Update
            statement.executeUpdate("UPDATE USUARIO SET nombre = 'Andy' WHERE id = 8");
            System.out.println("");
            rs = statement.executeQuery("SELECT * FROM USUARIO");
            rs.next();
            do{
               System.out.println(rs.getInt("id") +":"+ rs.getString("nombre") +" "+ rs.getString("correo"));
            }while (rs.next());
            
            //Delete
             statement.executeUpdate("DELETE FROM USUARIO WHERE id = 10");
            System.out.println("");
            rs = statement.executeQuery("SELECT * FROM USUARIO");
            rs.next();
            do{
               System.out.println(rs.getInt("id") +":"+ rs.getString("nombre") +" "+ rs.getString("correo"));
            }while (rs.next());
            
        } catch (SQLException ex) {
            System.getLogger(ProyectoUsuarios.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
}
