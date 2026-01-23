package edu.ucsd.spendingtracker.repository;

import edu.ucsd.spendingtracker.datasource.InMemoryDataSource;
import edu.ucsd.spendingtracker.model.Expense;

import java.util.List;

public class ExpenseRepository {

    private final InMemoryDataSource dataSource;

    public ExpenseRepository(InMemoryDataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Expense> getExpenses() {
        return dataSource.getExpenses();
    }

    public void addExpense(Expense expense) {
        dataSource.addExpense(expense);
    }

    public double getTotal() {
    return dataSource.getExpenses()
            .stream()
            .mapToDouble(e -> e.getAmount())
            .sum();
    }
}
