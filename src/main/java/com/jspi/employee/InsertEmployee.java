package com.jspi.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertEmployee {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        // 1. Load Driver
        Class.forName("org.postgresql.Driver");

        // 2. Establish Connection
        Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/mydb",
                "postgres",
                "8870"
        );

        // 3. SQL Query (Employee Insert)
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO employees1(empid, name, department, salary) VALUES (?,?,?,?)"
        );

        // 4. Input from user
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee id:");
        int empid = sc.nextInt();

        System.out.println("Enter employee name:");
        String name = sc.next();

        System.out.println("Enter department:");
        String department = sc.next();

        System.out.println("Enter salary:");
        int salary = sc.nextInt();

        // 5. Set values
        ps.setInt(1, empid);
        ps.setString(2, name);
        ps.setString(3, department);
        ps.setInt(4, salary);

        // 6. Execute
        int rows = ps.executeUpdate();

        // 7. Result
        if (rows != 0) {
            System.out.println(rows + " : employee detail inserted");
        } else {
            System.out.println("employee detail not inserted");
        }

        // 8. Close connection
        con.close();
    }
}
