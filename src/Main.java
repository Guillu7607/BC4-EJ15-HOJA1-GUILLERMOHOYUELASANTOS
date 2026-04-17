import java.sql.*;

public class Main {
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USER = "RIBERA";
    private static final String PASS = "ribera";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println("Conexión exitosa a Oracle.");
            ejecutar(conn);
        } catch (SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
    }

    public static void ejecutar(Connection conn) {
        String sql = "SELECT EMPLEADO.NOMBRE AS NOM_EMP, DEPARTAMENTO.NOMBRE AS NOM_DEP " +
                "FROM EMPLEADO  " +
                "JOIN DEPARTAMENTO  ON EMPLEADO.DEP_ID = DEPARTAMENTO.ID";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("--- Listado de Empleados y sus Departamentos ---");

            while (rs.next()) {
                String nomEmp = rs.getString("NOM_EMP");
                String nomDep = rs.getString("NOM_DEP");

                System.out.println("Empleado: " + nomEmp + " | Departamento: " + nomDep);
            }

        } catch (SQLException e) {
            System.err.println("Error al ejecutar la consulta: " + e.getMessage());
        }
    }
}