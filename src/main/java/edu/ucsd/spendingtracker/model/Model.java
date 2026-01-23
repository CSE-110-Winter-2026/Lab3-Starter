package edu.ucsd.spendingtracker.model;

import java.util.List;
import edu.ucsd.spendingtracker.repository.ExpenseRepository;

public class Model {
    private final ExpenseRepository repository;

    public Model(ExpenseRepository repository) {
        this.repository = repository;
    }

    public void addExpense(Expense e){
        repository.addExpense(e);
    }
    public double getTotalSpending() { 
        return repository.getTotal();
    }

    public List<Expense> getExpenses(){
        return repository.getExpenses();
    }
}
