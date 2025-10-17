package org.example;
import java.sql.*;

public class InsertJdbc {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/questiondb", "root", "Eswar123@");

        System.out.println("Connected successfully!");

        Statement st = conn.createStatement();

        boolean status = st.execute("insert into student values(5, 'john', 45)");

        System.out.println(status);
        conn.close();
        System.out.println("Connection closed");

    }
}
