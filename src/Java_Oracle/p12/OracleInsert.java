package Java_Oracle.p12;

import java.sql.*;

public class OracleInsert {
    public static void main(String[] args){
        String driver = "oracle.jdbc.driver.OracleDriver";
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "c##sisait";
        String password = "sisait1234";

        try {
            Class.forName(driver);
            System.out.println("jdbc driver loading success.");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("oracle connection success.\n");

            Statement stmt = conn.createStatement();

            String sql = "Select * FROM dept";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()){
                System.out.print(rs.getString("deptno")+ " ");
                System.out.print(rs.getString("dname")+ " ");
                System.out.println(rs.getString("loc")+ " ");
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}