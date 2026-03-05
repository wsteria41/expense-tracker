package com.expensetracker.config;

import com.expensetracker.core.ports.ITransactionRepository;
import com.expensetracker.infrastructure.database.DatabaseConnection;
import com.expensetracker.infrastructure.repositories.JdbcTransactionRepository;

public class RepositoryFactory {

	private RepositoryFactory() {
	}

	public static ITransactionRepository createTransactionRepository() {

		String mode = DatabaseConnection.getPersistenceMode();

		if ("DB".equalsIgnoreCase(mode)) {
			return new JdbcTransactionRepository();
		}

		throw new RuntimeException("Unsupported persistence mode: " + mode);
	}
}