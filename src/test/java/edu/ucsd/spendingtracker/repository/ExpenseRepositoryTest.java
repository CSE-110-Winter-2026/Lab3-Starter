package edu.ucsd.spendingtracker.repository;

import edu.ucsd.spendingtracker.datasource.DataSource;
import edu.ucsd.spendingtracker.model.Category;
import edu.ucsd.spendingtracker.model.Expense;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExpenseRepositoryTest {

    private ExpenseRepository repository;

    private static class FakeDataSource implements DataSource {
        private final List<Expense> expenses = new ArrayList<>();

        @Override
        public List<Expense> getExpenses() {
            return expenses;
        }

        @Override
        public void addExpense(Expense expense) {
            expenses.add(expense);
        }
    }

    @BeforeEach
    void setUp() {
        repository = new ExpenseRepository(new FakeDataSource());
    }

    @Test
    @DisplayName("Test that getTotal() correctly sums multiple expenses")
    void testGetTotalCalculatesCorrectSum() {
        repository.addExpense(new Expense("Coffee", Category.FOOD, 5.50));
        repository.addExpense(new Expense("Uber", Category.TRANSPORT, 15.00));
        repository.addExpense(new Expense("Movie", Category.ENTERTAINMENT, 10.00));

        double total = repository.getTotal();
        assertEquals(30.50, total);
    }

    @Test
    @DisplayName("Test that getTotal() returns 0.0 when no expenses exist")
    void testGetTotalWithEmptyList() {
        assertEquals(0.0, repository.getTotal());
    }
}
