package com.jspi.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewAllStudents {

	public static void main(String[] args) {

		try {
			// 1. Load Driver
			Class.forName("org.postgresql.Driver");

			// 2. Connection
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/studentdb", "postgres",
					"8870");

			// 3. Statement
			Statement st = con.createStatement();

			// 4. Query
			ResultSet rs = st.executeQuery("SELECT * FROM students");

			int count = 0;

			System.out.println("ID   Name      Department     StudyYear");
			System.out.println("----------------------------------------");

			// 5. Fetch & display
			while (rs.next()) {
				count++;

				System.out.println(rs.getInt("student_id") + "   " + rs.getString("name") + "   "
						+ rs.getString("department") + "   " + rs.getInt("study_year"));
			}

			// 6. Total count
			System.out.println("----------------------------------------");
			System.out.println("Total students = " + count);

			// 7. Close connection
			con.close();

		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
