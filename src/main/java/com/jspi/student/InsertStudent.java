package com.jspi.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertStudent {

    public static void main(String[] args) {

        try {
            // 1. Load Driver
            Class.forName("org.postgresql.Driver");

            // 2. Correct Connection URL ✅
            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/studentdb",
                    "postgres",
                    "8870"
            );

            // 3. SQL Query
            PreparedStatement ps = con.prepareStatement(
            	    "INSERT INTO students(student_id, name, department, study_year) VALUES (?,?,?,?)"
            	);

            // 4. Take input
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Name: ");
            String name = sc.next();

            System.out.print("Enter Department: ");
            String dept = sc.next();

            System.out.print("Enter Year: ");
            int year = sc.nextInt();

            // 5. Set values
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, dept);
            ps.setInt(4, year);

            // 6. Execute
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Student inserted successfully");
            }

            // 7. Close
            sc.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
