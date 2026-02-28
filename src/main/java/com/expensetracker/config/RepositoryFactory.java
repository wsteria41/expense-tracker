package com.expensetracker.config;

import com.expensetracker.core.ports.ITransactionRepository;
import com.expensetracker.infrastructure.repositories.JdbcTransactionRepository;

public class RepositoryFactory {

	private RepositoryFactory() {
	}

	public static ITransactionRepository createTransactionRepository() {
		return new JdbcTransactionRepository();
	}
}