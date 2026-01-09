package com.StaticCon;
import java.sql.Connection;
import java.sql.DriverManager;

public class Test1 {
	public static Connection myCon() {
		Connection con=null;
		try {
			com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(d);
			String url="jdbc.mysql://localhost:3306/ksrm";
			String user="root";
			String pass="root";
			con=DriverManager.getConnection(url,user,pass);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con=Test1.myCon();
		System.out.println(con);

	}

}
