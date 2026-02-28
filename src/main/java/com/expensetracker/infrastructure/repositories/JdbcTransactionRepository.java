package com.expensetracker.infrastructure.repositories;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.expensetracker.core.entities.Transaction;
import com.expensetracker.core.ports.ITransactionRepository;
import com.expensetracker.infrastructure.database.DatabaseConnection;

public class JdbcTransactionRepository implements ITransactionRepository {

	private Connection connection = DatabaseConnection.getInstance();

	@Override
	public void save(Transaction transaction) {

		try {
			String sql = "INSERT INTO transactions (type, amount, description, date) VALUES (?, ?, ?, ?)";

			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, transaction.getType());
			stmt.setDouble(2, transaction.getAmount());
			stmt.setString(3, transaction.getDescription());
			stmt.setDate(4, Date.valueOf(transaction.getDate()));

			stmt.executeUpdate();

			System.out.println("Transaction saved");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Transaction> findAll() {

		List<Transaction> list = new ArrayList<>();

		try {
			String sql = "SELECT * FROM transactions";

			PreparedStatement stmt = connection.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Transaction t = new Transaction(rs.getInt("id"), rs.getString("type"), rs.getDouble("amount"),
						rs.getString("description"), rs.getDate("date").toLocalDate());

				list.add(t);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public Transaction findById(int id) {

		try {
			String sql = "SELECT * FROM transactions WHERE id = ?";
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setInt(1, id);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				return new Transaction(rs.getInt("id"), rs.getString("type"), rs.getDouble("amount"),
						rs.getString("description"), rs.getDate("date").toLocalDate());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public void update(Transaction transaction) {

		try {
			String sql = "UPDATE transactions SET type=?, amount=?, description=?, date=? WHERE id=?";
			PreparedStatement stmt = connection.prepareStatement(sql);

			stmt.setString(1, transaction.getType());
			stmt.setDouble(2, transaction.getAmount());
			stmt.setString(3, transaction.getDescription());
			stmt.setDate(4, Date.valueOf(transaction.getDate()));
			stmt.setInt(5, transaction.getId());

			stmt.executeUpdate();

			System.out.println("Transaction updated");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void delete(int id) {

		try {
			String sql = "DELETE FROM transactions WHERE id=?";
			PreparedStatement stmt = connection.prepareStatement(sql);

			stmt.setInt(1, id);

			stmt.executeUpdate();

			System.out.println("Transaction deleted");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}