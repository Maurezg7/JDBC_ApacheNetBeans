import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AprendiendoJDBC {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testjdbc?useSSL=false&serverTimezone=UTC";
            
        try {
            Connection connection = DriverManager.getConnection(url, "root", "Kingmaster7+");
            Statement instruccion = connection.createStatement();
            String sql = "select id, nombre, apellido, edad from persona";
            ResultSet resultado = instruccion.executeQuery(sql);
            
            while(resultado.next()){
                System.out.println("----- Persona N°" + resultado.getInt(1) + " -----");
                System.out.println("Nombre: " + resultado.getString(2));
                System.out.println("Apellido: " + resultado.getString(3));
                System.out.println("Edad: " + resultado.getInt(4));
            }
            
            resultado.close();
            instruccion.close();
            connection.close();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
    }
    
}