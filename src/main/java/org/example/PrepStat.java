package org.example;
import java.sql.*;

public class PrepStat {
    public static void main(String[] args) throws Exception {

        int sid = 101;
        String sname = "Reddy";
        int marks = 71;

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/questiondb", "root", "Eswar123@");

        System.out.println("Connected successfully!");

        PreparedStatement st = conn.prepareStatement("insert into student values(?,?,?)");

        st.setInt(1, sid);
        st.setString(2, sname);
        st.setInt(3, marks);

        st.execute();

        conn.close();
        System.out.println("Connection closed");
    }
}