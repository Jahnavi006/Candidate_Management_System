package com.wipro.candidate.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getDBConn() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/candimansys",
                "root",
                ""
            );
        } catch (Exception e) {
            con = null;
        }
        return con;
    }

	public static Connection getConnection() {
		// TODO Auto-generated method stub
		return null;
	}
}
