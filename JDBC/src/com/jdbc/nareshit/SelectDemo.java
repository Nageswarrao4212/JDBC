package com.jdbc.nareshit;
import java.sql.*;

public class SelectDemo {

	public static void main(String[] args) {
		 try {
			 Class.forName("oracle.jdbc.driver.OracleDriver");
			 Connection con =DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "NAGESWAR", "nageswara");
			 Statement stmt=con.createStatement();
			 ResultSet rs=stmt.executeQuery("Select * From Student");
			 ResultSetMetaData rm=rs.getMetaData();
			 int n=rm.getColumnCount();
			 for(int i=1;i<=n;i++) {
				 System.out.print(rm.getColumnName(i)+" \t");
			 }
			 System.out.println();
            while(rs.next()) {
            	System.out.print(rs.getInt(1)+"\t");
            	System.out.print(rs.getString(2)+"\t");
            	System.out.print(rs.getInt(3));
            	System.out.println();
            }
		 }catch(ClassNotFoundException | SQLException e) {
			 e.printStackTrace();
		 }

	}

}
	