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

    public void addExpense(Expense e) {
        dataSource.addExpense(e);
    }

    public double getTotal() {
        double sum = 0.0;
        for (Expense e : dataSource.getExpenses()) {
            sum += e.getAmount();
        }
        return sum;
    }
}
