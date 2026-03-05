package com.expensetracker.ui;

import com.expensetracker.core.observer.BalanceObserver;

public class ConsoleBalanceObserver implements BalanceObserver {

    @Override
    public void update(double newBalance) {
        System.out.println("Current balance: " + newBalance);
    }
}