package com.jspi.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SearchEmployeeById {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			// 1. Load driver
			Class.forName("org.postgresql.Driver");

			// 2. Connection
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "8870");

			// 3. Input
			System.out.print("Enter Employee ID: ");
			int empid = sc.nextInt();

			// 4. SQL
			PreparedStatement ps = con.prepareStatement("SELECT * FROM employees1 WHERE empid = ?");
			ps.setInt(1, empid);

			// 5. Execute
			ResultSet rs = ps.executeQuery();

			// 6. Output
			if (rs.next()) {
				System.out.println("Employee Found ✅");
				System.out.println("--------------------");
				System.out.println("Emp ID     : " + rs.getInt("empid"));
				System.out.println("Name       : " + rs.getString("name"));
				System.out.println("Department : " + rs.getString("department"));
				System.out.println("Salary     : " + rs.getInt("salary"));
			} else {
				System.out.println("❌ Employee Not Found");
			}

			con.close();

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
