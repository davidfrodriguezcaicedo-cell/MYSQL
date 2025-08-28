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
        boolean salir = true;
        do {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("\n 1. insertar un usuario ");
                sb.append("\n 2. hacer una consulta ");
                sb.append("\n 3. actualizar un usuario ");
                sb.append("\n 4. eliminar un usuario ");
                sb.append("\n 5. salir de la base de datos");
                Scanner sc = new Scanner(System.in);
                int opcion;
                var conn =  conexion.getconexion();
                System.out.println("bienvenido a la base datos");
                System.out.println("escoje la accion que quieres hacer");
                System.out.println(sb);

                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion){
                    case 1 -> insertar(conn, sc);
                    case 2 -> solicitar(conn, sc);
                    case 3 -> actualizar(conn, sc);
                    case 4 -> eliminar(conn, sc );
                    case 5 -> salir = false;               }



            } catch (Exception e) {
                System.out.println("estamos teniendo problemas");
            }
        }while (salir);


    }

    public static void insertar(Connection conn) throws SQLException {

        try {
            System.out.println("ingresa el nombre del usuario");
            String nombre = sc.nextLine();
            System.out.println("ingresa la edad del usuario");
            int edad = Integer.parseInt(sc.nextLine());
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
    public static void solicitar(Connection conn, Scanner sc){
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
    public static void actualizar(Connection conn, Scanner sc){
        try {
            String sql = "UPDATE personas set nombre = ?, edad = ? where id = ?";
            PreparedStatement pr = conn.prepareStatement(sql);
            pr.setString(1, nombre);
            pr.setInt(2, edad);
            pr.setInt(3, id);
            int filas = pr.executeUpdate();
            System.out.println("✅ " + filas + " persona actualizada.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static void eliminar(Connection conn, Scanner sc){
        try {
            System.out.println("selecciona el id del usuario que vas a eliminar");
            int id = Integer.parseInt(sc.nextLine());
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

