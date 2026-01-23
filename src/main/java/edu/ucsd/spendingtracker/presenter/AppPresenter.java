package edu.ucsd.spendingtracker.presenter;

import java.util.List;

import edu.ucsd.spendingtracker.model.Expense;
import edu.ucsd.spendingtracker.repository.ExpenseRepository;

public class AppPresenter {
    private final ExpenseRepository repo;

    public AppPresenter(ExpenseRepository repo) {
        this.repo = repo;
    }

    public List<Expense> getExpenses() {
        return repo.getExpenses();
    }
}
