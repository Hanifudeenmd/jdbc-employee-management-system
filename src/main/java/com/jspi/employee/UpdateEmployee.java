package com.jspi.employee;


	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import java.sql.SQLException;
	import java.util.Scanner;

	public class UpdateEmployee {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        try {
	            // 1. Load Driver
	            Class.forName("org.postgresql.Driver");

	            // 2. Connection
	            Connection con = DriverManager.getConnection(
	                    "jdbc:postgresql://localhost:5432/mydb",
	                    "postgres",
	                    "8870"
	            );

	            // 3. Inputs
	            System.out.print("Enter Employee ID to update: ");
	            int empid = sc.nextInt();
	            sc.nextLine(); // buffer clear

	            System.out.print("Enter New Name: ");
	            String name = sc.nextLine();

	            System.out.print("Enter New Department: ");
	            String dept = sc.nextLine();

	            System.out.print("Enter New Salary: ");
	            int salary = sc.nextInt();

	            // 4. SQL Update
	            PreparedStatement ps = con.prepareStatement(
	                "UPDATE employees1 SET name=?, department=?, salary=? WHERE empid=?"
	            );

	            ps.setString(1, name);
	            ps.setString(2, dept);
	            ps.setInt(3, salary);
	            ps.setInt(4, empid);

	            // 5. Execute
	            int count = ps.executeUpdate();

	            // 6. Result
	            if (count > 0) {
	                System.out.println("✅ Employee details updated successfully");
	            } else {
	                System.out.println("❌ Employee Not Found");
	            }

	            con.close();

	        } catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}

