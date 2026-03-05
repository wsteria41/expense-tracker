package com.expensetracker.infrastructure.database;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {

	private static Connection connection;
	private static Properties properties;

	private DatabaseConnection() {
		try {
			properties = new Properties();

			InputStream input = getClass().getClassLoader().getResourceAsStream("database.properties");

			if (input == null) {
				throw new RuntimeException("database.properties not found");
			}

			properties.load(input);

			Class.forName(properties.getProperty("db.driver"));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getConnection() {
		try {
			if (connection == null || connection.isClosed()) {

				if (properties == null) {
					new DatabaseConnection();
				}

				connection = DriverManager.getConnection(properties.getProperty("db.url"),
						properties.getProperty("db.user"), properties.getProperty("db.password"));

				System.out.println("Database connected successfully");

				initializeDatabase(connection);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return connection;
	}

	private static void initializeDatabase(Connection conn) {
		try {
			String sql = """
					CREATE TABLE IF NOT EXISTS transactions (
					    id BIGINT AUTO_INCREMENT PRIMARY KEY,
					    type VARCHAR(20),
					    amount DOUBLE,
					    description VARCHAR(255),
					    date DATE
					)
					""";

			conn.createStatement().execute(sql);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static String getPersistenceMode() {
		if (properties == null) {
			synchronized (DatabaseConnection.class) {
				if (properties == null) {
					new DatabaseConnection();
				}
			}
		}
		return properties.getProperty("app.persistence.mode");
	}
}