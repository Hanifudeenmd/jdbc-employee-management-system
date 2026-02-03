package com.jspi.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchEmployeeByDepartment {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {

			// load driver
			Class.forName("org.postgresql.Driver");

			// connection
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "8870");

			System.out.print("Enter department name: ");
			String dept = sc.nextLine();

			PreparedStatement ps = con.prepareStatement("select * from employees1 where department = ?");

			ps.setString(1, dept);

			ResultSet rs = ps.executeQuery();

			int count = 0;

			while (rs.next()) {

				System.out.println("--------------------");
				System.out.println("Emp Id      : " + rs.getInt("empid"));
				System.out.println("Name        : " + rs.getString("name"));
				System.out.println("Department  : " + rs.getString("department"));
				System.out.println("Salary      : " + rs.getInt("salary"));

				count++;
			}

			if (count == 0) {
				System.out.println("No employee found in this department");
			} else {
				System.out.println("--------------------");
				System.out.println("Total employees in " + dept + " : " + count);
			}

			con.close();

		} catch (Exception e) {
			System.out.println(e);
		}

		sc.close();
	}
}
