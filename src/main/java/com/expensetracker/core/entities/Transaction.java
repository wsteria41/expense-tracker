package com.expensetracker.core.entities;

import java.time.LocalDate;

public class Transaction {

	private int id;
	private String type;
	private double amount;
	private String description;
	private LocalDate date;

	public Transaction(int id, String type, double amount, String description, LocalDate date) {
		this.id = id;
		this.type = type;
		this.amount = amount;
		this.description = description;
		this.date = date;
	}

	public Transaction(String type, double amount, String description, LocalDate date) {
		this.type = type;
		this.amount = amount;
		this.description = description;
		this.date = date;
	}

	public int getId() {
		return id;
	}

	public String getType() {
		return type;
	}

	public double getAmount() {
		return amount;
	}

	public String getDescription() {
		return description;
	}

	public LocalDate getDate() {
		return date;
	}
}