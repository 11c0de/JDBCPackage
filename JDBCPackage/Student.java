package JDBCPackage;

import java.sql.*;

public class Student {

    public void createDatabase(){
        try {
            String url = "jdbc:mysql://localhost:3306/";
            String user = "root";
            String password = "NaruNaru@2608";
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            String query = "CREATE DATABASE jkx";
            stmt.execute(query);
            System.out.println("Database created successfully ");
            conn.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void createTable() {
        try {
            String url = "jdbc:mysql://localhost:3306/javadb";
            String user = "root";
            String password = "NaruNaru@2608";
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            String query = "CREATE TABLE students(sid INT,sname VARCHAR(20),semail VARCHAR(20))";
            stmt.execute(query);
            System.out.println("Table created successfully ");
            conn.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void createData() {
        try {
            String url = "jdbc:mysql://localhost:3306/javadb";
            String user = "root";
            String password = "NaruNaru@2608";
            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "INSERT INTO students(sid ,sname,semail) VALUES (?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, 1);
            pstmt.setString(2, "Washim");
            pstmt.setString(3, "washim455@gmail.com");
            pstmt.executeUpdate();


            pstmt.setInt(1, 2);
            pstmt.setString(2, "Rashim");
            pstmt.setString(3, "rashim455@gmail.com");
            pstmt.executeUpdate();

            pstmt.setInt(1, 3);
            pstmt.setString(2, "Sashim");
            pstmt.setString(3, "sashim455@gmail.com");
            pstmt.executeUpdate();

            System.out.println("Data inserted successfully ");
            conn.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void readData() {

        try {
            String url = "jdbc:mysql://localhost:3306/javadb";
            String user = "root";
            String password = "NaruNaru@2608";
            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "SELECT * from students";
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                System.out.println("Sid : " + rs.getInt("sid"));
                System.out.println("Name : " + rs.getString("sname"));
                System.out.println("Email : " + rs.getString("semail"));
            }
            System.out.println("readData inserted successfully ");
            conn.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void updateData() {
        try {
            String url = "jdbc:mysql://localhost:3306/javadb";
            String user = "root";
            String password = "NaruNaru@2608";
            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "UPDATE students set sid=? where sname=?";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, 4);
            pstmt.setString(2, "Washim");
            pstmt.executeUpdate();
            System.out.println("Data updated successfully ");
            conn.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void deletData() {
        try {
            String url = "jdbc:mysql://localhost:3306/javadb";
            String user = "root";
            String password = "NaruNaru@2608";
            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "DELETE from students where sid=?";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, 1);
            pstmt.executeUpdate();
            System.out.println("Data Deleted successfully ");
            conn.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
