package com.jspi.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SearchStudentById {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("org.postgresql.Driver");
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/studentdb", "postgres", "8870");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a studentid:");
		int id = sc.nextInt();
		PreparedStatement ps = con.prepareStatement("select * from students where student_id=?");
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();

		// 6. Output
		if (rs.next()) {
			System.out.println("------ Student Details ------");
			System.out.println("ID         : " + rs.getInt("student_id"));
			System.out.println("Name       : " + rs.getString("name"));
			System.out.println("Department : " + rs.getString("department"));
			System.out.println("Study Year : " + rs.getInt("study_year"));
		} else {
			System.out.println("Student Not Found");
		}

		// 7. Close
		con.close();

	}
}
