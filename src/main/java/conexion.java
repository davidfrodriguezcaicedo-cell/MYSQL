import java.awt.*;
import java.sql.*;

public class conexion

{
    public static Connection getconexion(){
        Connection conn = null;
        String user = "root";
        String url = "jdbc:mysql://localhost:3306/usuario";
        String password = "";
        try {
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {

            System.out.println("error en la conexion"+e);

        }
        return conn;
    }
    public static void main(String[] args) {
           var conn =  conexion.getconexion();
           if(conn != null){
               System.out.println("progrma ejecutado correctamente");
           }else System.out.println("error");
           try {
               insertar(conn);
           } catch (SQLException e) {
               System.out.println("error al ejecutar");
           }
           solicitar(conn);
    }

    public static void insertar(Connection conn) throws SQLException {

        try {
            String sql = "INSERT INTO personas (nombre, edad) values (?, ?)";
            PreparedStatement pr = conn.prepareStatement(sql);
            pr.setString(1, "david");
            pr.setInt(2, 18);
            int filas = pr.executeUpdate();
            if (filas>0){
                System.out.println("filas alteradas "+filas);
            }
        } catch (Exception e) {
            System.out.println("error"+e);
        }finally {
            System.out.println("programa ejecutado");

        }

    }
    public static void solicitar(Connection conn){
        try {
            String sql = "select * from personas";
            PreparedStatement pr = conn.prepareStatement(sql);
            ResultSet rs = pr.executeQuery();
            while (rs.next()){
               int id = rs.getInt("id");
               String nombre = rs.getString("nombre");
               int edad = rs.getInt("edad");
                System.out.println("id: "+id+" nombre: "+ nombre+ " edad: "+edad);

                           }
        }catch (Exception e){
            System.out.println("problema"+e);
        }

    }
    public static void actualizar(Connection conn){
        try {
            String sql = "UPDATE personas set nombre = ?, edad = ? where id = ?";
            PreparedStatement pr = conn.prepareStatement(sql);
            pr.setString(1, "jose");
            pr.setInt(2, 13);
            pr.setInt(3, 1);
            int filas = pr.executeUpdate();
            System.out.println("✅ " + filas + " persona actualizada.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static void eliminar(Connection conn){
        try {
            String sql = "DELETE from personas where id = ?";
            PreparedStatement pr = conn.prepareStatement(sql);
            pr.setString(1, "jose");
            pr.setInt(2, 13);
            pr.setInt(3, 1);
            int filas = pr.executeUpdate();
            System.out.println("✅ " + filas + " persona actualizada.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

