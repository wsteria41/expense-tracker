package com.expensetracker.ui;

import java.time.LocalDate;

import com.expensetracker.app.SubmitTransactionCommand;
import com.expensetracker.app.SubmitTransactionService;
import com.expensetracker.config.RepositoryFactory;
import com.expensetracker.core.ports.ITransactionRepository;

public class Main {

	public static void main(String[] args) {

		ITransactionRepository repo = RepositoryFactory.createTransactionRepository();

		SubmitTransactionService service = new SubmitTransactionService(repo);

		SubmitTransactionCommand command = new SubmitTransactionCommand("EXPENSE", 15000, "Lunch", LocalDate.now());

		service.execute(command);
	}
}