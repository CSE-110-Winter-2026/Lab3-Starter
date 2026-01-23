package edu.ucsd.spendingtracker.presenter;

import edu.ucsd.spendingtracker.repository.ExpenseRepository;
import edu.ucsd.spendingtracker.view.SummaryView;

public class SummaryPresenter extends AbstractPresenter<SummaryView> {
    private final ExpenseRepository repo;
    private Runnable onBack = () -> {};

    public SummaryPresenter(SummaryView view, ExpenseRepository repo) {
        super(view);
        this.repo = repo;

        view.getBackButton().setOnAction(e -> onBack.run());
    }

    @Override
    public String getViewTitle() {
        return "Summary";
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    public void refresh() {
        double total = repo.getTotal();
        view.setTotal(total);
    }
}
