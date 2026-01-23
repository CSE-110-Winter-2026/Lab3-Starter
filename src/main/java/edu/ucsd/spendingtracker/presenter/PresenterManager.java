package edu.ucsd.spendingtracker.presenter;

import javafx.stage.Stage;


public class PresenterManager {
    public void defineInteractions(Stage stage, String appName, 
        SpendingPresenter spendingPresenter, 
        SummaryPresenter summaryPresenter) { 
        PresenterSwitcher switcher = new PresenterSwitcher(stage, appName);

        spendingPresenter.setOnShowSummary(() -> {
            summaryPresenter.refresh();
            switcher.switchIo(summaryPresenter);
        });

        summaryPresenter.setOnBack(() -> {
            switcher.switchIo(spendingPresenter);
        });

        switcher.switchIo(spendingPresenter);
        }
}
