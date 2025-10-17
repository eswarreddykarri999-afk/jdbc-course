package org.example;
import java.sql.*;

public class UpdateJdbc {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/questiondb", "root", "Eswar123@");

        System.out.println("Connected successfully!");

        Statement st = conn.createStatement();

        st.execute("update student set sname='max' where sid=5");

        conn.close();
        System.out.println("Connection closed");
    }
}