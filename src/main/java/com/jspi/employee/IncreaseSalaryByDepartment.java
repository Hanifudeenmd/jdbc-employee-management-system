package com.jspi.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class IncreaseSalaryByDepartment {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {

			// Load PostgreSQL Driver
			Class.forName("org.postgresql.Driver");

			// Create connection
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "8870");

			// Get department name
			System.out.print("Enter department name: ");
			String dept = sc.nextLine();

			// Get bonus amount
			System.out.print("Enter bonus amount: ");
			int bonus = sc.nextInt();

			// SQL query to update salary
			String sql = "UPDATE employees1 SET salary = salary + ? WHERE department = ?";

			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, bonus);
			ps.setString(2, dept);

			// Execute update
			int updatedRows = ps.executeUpdate();

			// Display result
			if (updatedRows > 0) {
				System.out.println("Salary updated");
				System.out.println("Number of employees updated : " + updatedRows);
			} else {
				System.out.println("No employees found in this department");
			}

			con.close();

		} catch (Exception e) {
			System.out.println(e);
		}

		sc.close();
	}
}
