package com.jdbc.nareshit;
import java.sql.*;

public class ConnectionDemo {

	public static void main(String[] args) {
		try {
			 Class.forName("oracle.jdbc.driver.OracleDriver");
			 Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","NAGESWAR","nageswara");
			 System.out.println("Connection established successfully...");
		}catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}

// C:\Users\K N R Achary\git\repository6\JDBC