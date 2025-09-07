package com.jdbc.nareshit;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class CreateDemo {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "NAGESWAR", "nageswara");
	        Statement stmt=con.createStatement();
	        stmt.execute("create table Student (RollNo NUMBER(3),Name VARCHAR2(10),Marks NUMBER(3))");
	        System.out.println("Table created successfully....");
		}catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

}
