package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class Conexion{
    Connection con;
    
    public Conexion (){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con  = DriverManager.getConnection("jdbc:mysql://localhost:3310/videoclub","root","");
            JOptionPane.showMessageDialog(null,"La conexion se realizó con éxito");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Error al conectarse a la base de datos, error: "+ e.toString()); 
            System.exit(0);
        }
    }
    public Connection getConnection(){
        return con;
    }

}
    

