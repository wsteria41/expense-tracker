package com.expensetracker.app;

import com.expensetracker.core.entities.Transaction;
import com.expensetracker.core.ports.ITransactionRepository;

public class SubmitTransactionService {

	private final ITransactionRepository repository;

	public SubmitTransactionService(ITransactionRepository repository) {
		this.repository = repository;
	}

	public SubmitTransactionResult execute(SubmitTransactionCommand command) {

		if (command.type() == null || command.type().isBlank()) {
			throw new IllegalArgumentException("Type cannot be empty");
		}

		if (command.description() == null || command.description().isBlank()) {
			throw new IllegalArgumentException("Description cannot be empty");
		}

		Transaction transaction = new Transaction(command.type(), command.amount(), command.description(),
				command.date());

		repository.save(transaction);

		return new SubmitTransactionResult(transaction.getId());
	}
}