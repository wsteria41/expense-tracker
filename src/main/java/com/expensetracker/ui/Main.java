package com.expensetracker.ui;

import java.time.LocalDate;
import java.util.List;

import com.expensetracker.config.RepositoryFactory;
import com.expensetracker.core.entities.Transaction;
import com.expensetracker.core.observer.BalanceManager;
import com.expensetracker.core.ports.ITransactionRepository;

public class Main {

	public static void main(String[] args) {

		ITransactionRepository repo = RepositoryFactory.createTransactionRepository();

		Transaction t = new Transaction("EXPENSE", 20000, "Dinner", LocalDate.now());

		repo.save(t);

		List<Transaction> transactions = repo.findAll();

		for (Transaction tr : transactions) {
			System.out
					.println(tr.getId() + " | " + tr.getType() + " | " + tr.getAmount() + " | " + tr.getDescription());
		}

		BalanceManager manager = new BalanceManager();
		manager.addObserver(new ConsoleBalanceObserver());

		manager.addTransaction(2000, "EXPENSE");
		manager.addTransaction(5000, "INCOME");

	}
}