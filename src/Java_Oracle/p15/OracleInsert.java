
package Java_Oracle.p15;

import java.sql.*;

public class OracleInsert {
    public static void main(String[] args) {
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

            // 데이터 입력
            String sdname = "IT";
            String sloc = "SEOUL";

            // 시퀀스를 이용해 부서 번호 자동 생성
            String sql = "INSERT INTO dept VALUES (dept_seq.NEXTVAL, '"
                    + sdname + "','" + sloc + "')";

            // INSERT 실행 및 결과 확인
            int result = stmt.executeUpdate(sql);

            if (result > 0) {
                System.out.println("Insert success.\n");
            } else {
                System.out.println("Insert fail.\n");
            }

            // 데이터 조회
            String sql2 = "SELECT deptno, dname, loc FROM dept";
            ResultSet rs = stmt.executeQuery(sql2);

            while (rs.next()) {
                System.out.print(rs.getString("deptno") + "\t");
                System.out.print(rs.getString("dname") + "\t");
                System.out.println(rs.getString("loc"));
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (ClassNotFoundException e) {
            System.out.println(e);
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
