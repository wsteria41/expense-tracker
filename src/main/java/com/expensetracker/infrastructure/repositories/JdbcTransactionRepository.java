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

	@Override
	public void save(Transaction transaction) {

		String sql = "INSERT INTO transactions (type, amount, description, date) VALUES (?, ?, ?, ?)";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement stmt = connection.prepareStatement(sql)) {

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

		String sql = "SELECT * FROM transactions";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement stmt = connection.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {
				list.add(mapRow(rs));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public Transaction findById(int id) {

		String sql = "SELECT * FROM transactions WHERE id = ?";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement stmt = connection.prepareStatement(sql)) {

			stmt.setInt(1, id);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return mapRow(rs);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public void update(Transaction transaction) {

		String sql = "UPDATE transactions SET type=?, amount=?, description=?, date=? WHERE id=?";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement stmt = connection.prepareStatement(sql)) {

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

		String sql = "DELETE FROM transactions WHERE id = ?";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement stmt = connection.prepareStatement(sql)) {

			stmt.setInt(1, id);
			stmt.executeUpdate();

			System.out.println("Transaction deleted");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private Transaction mapRow(ResultSet rs) throws Exception {
		return new Transaction(rs.getInt("id"), rs.getString("type"), rs.getDouble("amount"),
				rs.getString("description"), rs.getDate("date").toLocalDate());
	}
}