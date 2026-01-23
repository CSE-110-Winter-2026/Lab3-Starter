package edu.ucsd.spendingtracker.presenter;

import edu.ucsd.spendingtracker.model.Expense;
import edu.ucsd.spendingtracker.repository.ExpenseRepository;
import edu.ucsd.spendingtracker.view.SpendingView;

import java.util.List;

public class SpendingPresenter extends AbstractPresenter<SpendingView> {
    private final ExpenseRepository repo;
    private Runnable onShowSummary = () -> {};

    public SpendingPresenter(SpendingView view, ExpenseRepository repo) {
        super(view);
        this.repo = repo;

        // 点击 Summary -> 交给 PresenterManager 去切页
        view.getSummaryButton().setOnAction(e -> onShowSummary.run());

        refresh();
    }

    @Override
    public String getViewTitle() {
        return "Spending";
    }

    public void setOnShowSummary(Runnable onShowSummary) {
        this.onShowSummary = onShowSummary;
    }

    public void refresh() {
        List<Expense> expenses = repo.getExpenses();
        view.setExpenses(expenses);   // ✅ 让 View 自己把 Expense 变成 row
    }
}
