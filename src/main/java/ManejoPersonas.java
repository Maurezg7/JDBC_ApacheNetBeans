
import datos.Conexion;
import datos.PersonaJDBC;
import domain.Persona;
import java.sql.Connection;
import java.sql.SQLException;

public class ManejoPersonas {
    public static void main(String[] args){
        Connection connection = null;
        
        try {
            connection = Conexion.getConnection();
            if(connection.getAutoCommit()){
                connection.setAutoCommit(false);
            }
            
            PersonaJDBC personajdbc = new PersonaJDBC(connection);
            Persona persona = new Persona();
            persona.setNombre("Mauro Leonel");
            persona.setApellido("Gomez");
            persona.setEdad(24);
            persona.setId(1);
            personajdbc.update(persona);
            
            persona.setNombre("Francisco11111111111111111111111111111111111111111111111");
            persona.setApellido("Liendro");
            persona.setEdad(23);
            
            personajdbc.insert(persona);
            
            connection.commit();
            
            System.out.println("Se ha hecho commit de la transaccion");
        } catch (SQLException ex) {
           ex.printStackTrace(System.out);
           System.out.println("Entramos en rollback");
           try{
               connection.rollback();
           }catch (SQLException ex1){
               ex1.printStackTrace(System.out);
           }
        }

    }
}
