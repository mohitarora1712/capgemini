package com.lpu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeCRUD {

	private static String url = "jdbc:postgresql://localhost:5433/Mohit";
	private static String user = "postgres";
	private static String pass = "root";
	private static Connection con;
	static {
		try {
			// 1st step driver loader
			Class.forName("org.postgresql.Driver");
			System.out.println("Loaded");
			// 2nd step create connection
			con = DriverManager.getConnection(url, user, pass);
			System.out.println(con);

		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void saveEmployee() throws SQLException {
		Statement stm = con.createStatement();
		stm.execute("insert into employee values(1,'xyz',10,'abc@gmail.com',12345)");
	}

	public static void fetchEmployee() throws SQLException {
		Statement stm = con.createStatement();
		stm.execute("select * from employee");
		ResultSet rs = stm.getResultSet();
		while (rs.next()) {
			System.out.print(rs.getInt("id") + " ");
			System.out.print(rs.getString("name") + " ");
			System.out.print(rs.getDouble("sal") + " ");
			System.out.print(rs.getString("email") + " ");
			System.out.println(rs.getBigDecimal("phone") + " ");
		}
	}

	public static void insert() throws SQLException {
		// Statement stm=con.createStatement();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name");
		String name = sc.nextLine();
		System.out.println("Enter Salary");
		double sal = sc.nextDouble();
		sc.nextLine();
		System.out.println("Enter Email");
		String email = sc.nextLine();

		System.out.println("Enter Phone No");
		long phone = sc.nextLong();
		PreparedStatement ps = con.prepareStatement("insert into employee values(?,?,?,?,?)");
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setDouble(3, sal);
		ps.setString(4, email);
		ps.setLong(5, phone);
		ps.execute();
		System.out.println("Inserted");

	}

	public static void update() throws SQLException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Updated Salary");
		double sal = sc.nextDouble();
		PreparedStatement ps = con.prepareStatement("update employee set sal=? where id=?");
		ps.setDouble(1, sal);
		ps.setInt(2, id);
		ps.execute();
		System.out.println("Updated");
	}

	public static void delete() throws SQLException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id");
		int id = sc.nextInt();
		PreparedStatement ps = con.prepareStatement("delete from employee where id=?");
		ps.setInt(1, id);
		ps.execute();
		System.out.println("Deleted");
	}

	public static void find() throws SQLException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id");
		int id = sc.nextInt();
		PreparedStatement ps = con.prepareStatement("select * from employee where id=?");
		ps.setInt(1, id);
		ps.execute();
		System.out.println("Found");
		ResultSet rs = ps.getResultSet();
		while (rs.next()) {
			System.out.print(rs.getInt("id") + " ");
			System.out.print(rs.getString("name") + " ");
			System.out.print(rs.getDouble("sal") + " ");
			System.out.print(rs.getString("email") + " ");
			System.out.println(rs.getBigDecimal("phone") + " ");
		}
	}

	public static void main(String args[]) throws SQLException {
//		saveEmployee();
//		System.out.println("Inserted");
		// fetchEmployee();
		// userInput();
		// update();
		// delete();

		int choice;
		do {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Choice");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Update Operation");
				update();
				break;
			case 2:
				System.out.println("Delete Operation");
				delete();
				break;
			case 3:
				System.out.println("Find Operation");
				find();
				break;
			case 4:
				System.out.println("Inser Operation");
				insert();
				break;
			}
		} while (choice >= 1 && choice <= 5);

	}

}
