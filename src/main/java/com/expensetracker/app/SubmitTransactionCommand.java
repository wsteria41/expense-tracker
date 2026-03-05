package com.expensetracker.app;

import java.time.LocalDate;

public record SubmitTransactionCommand(String type, double amount, String description, LocalDate date) {
}