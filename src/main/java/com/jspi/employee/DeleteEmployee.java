package com.jspi.employee;



	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.util.Scanner;

	public class DeleteEmployee {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        try {
	            // 1. Load driver
	            Class.forName("org.postgresql.Driver");

	            // 2. Connection
	            Connection con = DriverManager.getConnection(
	                    "jdbc:postgresql://localhost:5432/mydb",
	                    "postgres",
	                    "8870"
	            );

	            // 3. Input empid
	            System.out.print("Enter Employee ID to delete: ");
	            int empid = sc.nextInt();

	            // 4. Check employee exists
	            PreparedStatement psCheck =
	                    con.prepareStatement("SELECT * FROM employees1 WHERE empid = ?");
	            psCheck.setInt(1, empid);

	            ResultSet rs = psCheck.executeQuery();

	            if (rs.next()) {
	                System.out.print("Are you sure you want to delete? (Y/N): ");
	                char choice = sc.next().charAt(0);

	                if (choice == 'Y' || choice == 'y') {

	                    PreparedStatement psDelete =
	                            con.prepareStatement("DELETE FROM employees1 WHERE empid = ?");
	                    psDelete.setInt(1, empid);

	                    int rows = psDelete.executeUpdate();

	                    if (rows > 0) {
	                        System.out.println("✅ Employee deleted successfully");
	                    }

	                } else {
	                    System.out.println("❌ Delete operation cancelled");
	                }

	            } else {
	                System.out.println("❌ Employee Not Found");
	            }

	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}

