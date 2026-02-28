package com.expensetracker.core.ports;

import java.util.List;

import com.expensetracker.core.entities.Transaction;

public interface ITransactionRepository {

	void save(Transaction transaction);

	List<Transaction> findAll();

	Transaction findById(int id);

	void update(Transaction transaction);

	void delete(int id);
}