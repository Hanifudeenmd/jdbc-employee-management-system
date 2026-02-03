package com.jspi.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewAllEmployees {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		// 1. Load Driver
		Class.forName("org.postgresql.Driver");

		// 2. Create Connection
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "8870");

		// 3. Create Statement
		Statement st = con.createStatement();

		// 4. Query (NO WHERE condition)
		ResultSet rs = st.executeQuery("SELECT * FROM employees1");

		int count = 0;

		System.out.println("EmpID   Name   Department   Salary");

		// 5. Fetch & Display all employees
		while (rs.next()) {
			count++;
			System.out.println(rs.getInt("empid") + "   " + rs.getString("name") + "   " + rs.getString("department")
					+ "   " + rs.getDouble("salary"));
		}

		// 6. Total count
		System.out.println("Total Employees = " + count);

		// 7. Close connection
		con.close();
	}
}
