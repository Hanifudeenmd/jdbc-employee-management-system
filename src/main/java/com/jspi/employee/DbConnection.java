package com.jspi.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// 1.load and register the driver
		Class.forName("org.postgresql.Driver");

		// 2.Establish connection
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "8870");
		System.out.println("connection established");
		System.out.println(con);

	}

}
