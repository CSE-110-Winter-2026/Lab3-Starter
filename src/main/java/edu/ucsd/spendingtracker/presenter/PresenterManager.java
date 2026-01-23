package edu.ucsd.spendingtracker.presenter;

import javafx.stage.Stage;

public class PresenterManager {
    private final Stage stage;
    private final String appTitle;

    public PresenterManager(Stage stage, String appTitle) {
        this.stage = stage;
        this.appTitle = appTitle;
    }

    public void defineInteractions(SpendingPresenter spendingPresenter, SummaryPresenter summaryPresenter) {
        PresenterSwitcher switcher = new PresenterSwitcher(stage, appTitle);

        spendingPresenter.setOnShowSummary(() -> {
            summaryPresenter.refresh();
            switcher.switchTo(summaryPresenter);
        });

        summaryPresenter.setOnBack(() -> switcher.switchTo(spendingPresenter));

        // initial screen
        switcher.switchTo(spendingPresenter);
    }
}
