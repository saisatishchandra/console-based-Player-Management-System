package com.player.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

	
	static final String url="jdbc:mysql://localhost:3306/jdbc_db";
	static final String username="root";
	static final String pwd="root";
public static Connection getConnection() throws SQLException {
	      return DriverManager.getConnection(url,username,pwd);
}
}
