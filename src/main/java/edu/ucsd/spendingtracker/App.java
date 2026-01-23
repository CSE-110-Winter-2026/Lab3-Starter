package edu.ucsd.spendingtracker;

import edu.ucsd.spendingtracker.datasource.InMemoryDataSource;
import edu.ucsd.spendingtracker.presenter.PresenterManager;
import edu.ucsd.spendingtracker.presenter.SpendingPresenter;
import edu.ucsd.spendingtracker.presenter.SummaryPresenter;
import edu.ucsd.spendingtracker.repository.ExpenseRepository;
import edu.ucsd.spendingtracker.view.SpendingView;
import edu.ucsd.spendingtracker.view.SummaryView;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // Data + Repo
        InMemoryDataSource dataSource = new InMemoryDataSource();
        ExpenseRepository repo = new ExpenseRepository(dataSource);

        // Views
        SpendingView spendingView = new SpendingView();
        SummaryView summaryView = new SummaryView();

        // Presenters
        SpendingPresenter spendingPresenter = new SpendingPresenter(spendingView, repo);
        SummaryPresenter summaryPresenter = new SummaryPresenter(summaryView, repo);

        // Manager wires interactions + shows initial screen
        PresenterManager manager = new PresenterManager(stage, "Spending Tracker");
        manager.defineInteractions(spendingPresenter, summaryPresenter);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
