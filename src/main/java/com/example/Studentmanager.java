package com.example;

import java.io.*;
import java.util.*;
import java.sql.*;

public class Studentmanager {
    private ArrayList<Student> students;
    private Connection connection;

    public Studentmanager(){
        this.students = new ArrayList<>();
        try{
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_db","root", "@Zly642465589");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void addStudentToDB(Student student) {
        String query = "INSERT INTO students (name, age, student_id) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setString(1, student.getName());
            stmt.setInt(2, student.getAge());
            stmt.setString(3, student.getStudentId());
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void removeStudentFromDB(String studentId) {
        String query = "DELETE FROM students WHERE student_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, studentId);
            stmt.executeUpdate();
            System.out.println("Student removed from the database.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateStudent(String studentId, String newName, int newAge) {
        String query = "UPDATE students SET name = ?, age = ? WHERE student_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, newName);
            stmt.setInt(2, newAge);
            stmt.setString(3, studentId);
            stmt.executeUpdate();
            System.out.println("Student information updated.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void printAllStudentsFromDB() {
        String query = "SELECT * FROM students";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                System.out.println(rs.getString("name") + ", " + rs.getInt("age"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
