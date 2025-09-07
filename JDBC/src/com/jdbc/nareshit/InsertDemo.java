package com.jdbc.nareshit;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

public class InsertDemo {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "NAGESWAR", "nageswara");
			Statement stmt=con.createStatement();
			stmt.executeUpdate("INSERT INTO Student Values(1,'RAM',93)");
			stmt.executeUpdate("INSERT INTO Student Values(2,'Shyam',94)");
			stmt.executeUpdate("INSERT INTO Student Values(3,'Krish',95)");
			
			System.out.println("Another 2  records inserted successfully....");	        		
		}catch(ClassNotFoundException  |  SQLException e) {
			e.printStackTrace();
		}
	}

}
