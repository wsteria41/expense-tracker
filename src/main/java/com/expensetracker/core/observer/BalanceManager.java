package com.expensetracker.core.observer;

import java.util.ArrayList;
import java.util.List;

public class BalanceManager {

	private List<BalanceObserver> observers = new ArrayList<>();
	private double balance = 0;

	public void addObserver(BalanceObserver observer) {
		observers.add(observer);
	}

	public void addTransaction(double amount, String type) {

		if (type.equals("EXPENSE")) {
			balance -= amount;
		} else {
			balance += amount;
		}

		notifyObservers();
	}

	private void notifyObservers() {
		for (BalanceObserver observer : observers) {
			observer.update(balance);
		}
	}
}