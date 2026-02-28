package com.expensetracker.infrastructure.database;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {

	private static Connection connection;

	private DatabaseConnection() {
	}

	public static Connection getInstance() {
		if (connection == null) {
			try {
				Properties props = new Properties();
				InputStream input = DatabaseConnection.class.getClassLoader()
						.getResourceAsStream("database.properties");

				props.load(input);

				String url = props.getProperty("db.url");
				String username = props.getProperty("db.username");
				String password = props.getProperty("db.password");

				connection = DriverManager.getConnection(url, username, password);

				System.out.println("Database connected");

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return connection;
	}
}