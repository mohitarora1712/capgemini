package com.lpu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateOperation {
	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5433/Mohit";
		String user = "postgres";
		String pass = "root";
		// 1st Step Load Driver
		try {
			// 1st step driver loader
			Class.forName("org.postgresql.Driver");
			System.out.println("Loaded");
			// 2nd step create connection
			Connection con = DriverManager.getConnection(url, user, pass);
			System.out.println(con);
			// 3rd step
			Statement stn = con.createStatement();
			// 4th step
			stn.execute("update student set marks=56 ");
			System.out.println("Updated");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
