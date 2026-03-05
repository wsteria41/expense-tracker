package com.expensetracker.app;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.expensetracker.core.entities.Transaction;
import com.expensetracker.core.ports.ITransactionRepository;

class SubmitTransactionServiceTest {

	@Test
	void shouldSaveTransaction() {

		FakeRepository fakeRepo = new FakeRepository();
		SubmitTransactionService service = new SubmitTransactionService(fakeRepo);

		SubmitTransactionCommand command = new SubmitTransactionCommand("EXPENSE", 10000, "Test", LocalDate.now());

		service.execute(command);

		assertEquals(1, fakeRepo.storage.size());
	}

	static class FakeRepository implements ITransactionRepository {

		List<Transaction> storage = new ArrayList<>();

		@Override
		public void save(Transaction transaction) {
			storage.add(transaction);
		}

		@Override
		public List<Transaction> findAll() {
			return storage;
		}

		@Override
		public Transaction findById(int id) {
			return null;
		}

		@Override
		public void update(Transaction transaction) {
		}

		@Override
		public void delete(int id) {
		}
	}
}