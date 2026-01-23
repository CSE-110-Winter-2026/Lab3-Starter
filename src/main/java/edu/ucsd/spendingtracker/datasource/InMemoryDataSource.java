package edu.ucsd.spendingtracker.datasource;

import edu.ucsd.spendingtracker.model.Category;
import edu.ucsd.spendingtracker.model.Expense;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InMemoryDataSource {

    private final List<Expense> expenses = new ArrayList<>();


    public InMemoryDataSource() {
        this(true);
    }


    public InMemoryDataSource(boolean prepopulate) {
        if (prepopulate) {
            expenses.add(new Expense("Groceries", Category.FOOD, 101.75));
            expenses.add(new Expense("Utilities", Category.UTILITIES, 80.50));
            expenses.add(new Expense("Gas", Category.TRANSPORT, 60.00));
            expenses.add(new Expense("Movie Tickets", Category.ENTERTAINMENT, 30.00));
            expenses.add(new Expense("Online Order", Category.OTHER, 45.25));
        }
    }


    public void addExpense(Expense expense) {
        expenses.add(expense);
    }


    public List<Expense> getExpenses() {
        return Collections.unmodifiableList(expenses);
    }


    public void clear() {
        expenses.clear();
    }
}
