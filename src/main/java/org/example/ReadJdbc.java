package org.example;
import java.sql.*;

public class ReadJdbc {
    public static void main(String[] args) throws Exception {
        /*
        import package
        load and register
        create connection
        create statement
        execute statement
        process the results
        close
         */
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/questiondb", "root", "Eswar123@");

        System.out.println("Connected successfully!");

        Statement st = conn.createStatement();
        //ResultSet rs = st.executeQuery("select sname from student where sid=1");
        ResultSet rs = st.executeQuery("select * from student");
        //System.out.println(rs.next());
//        rs.next();//It refers to first line
//        String name = rs.getString("sname");
//        System.out.println("Name of a student is: "+name);
        while (rs.next()) {
            System.out.print(rs.getInt(1)+ " : ");
            System.out.print(rs.getString(2)+ " : ");
            System.out.print(rs.getInt(3));
            System.out.println();
        }
        conn.close();
        System.out.println("Connection closed");

    }
}
