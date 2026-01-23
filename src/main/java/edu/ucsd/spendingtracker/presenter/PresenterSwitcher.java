package edu.ucsd.spendingtracker.presenter;

import javafx.stage.Stage;

public class PresenterSwitcher {
    private final Stage stage;
    private final String appTitle;

    public PresenterSwitcher(Stage stage, String appTitle) {
        this.stage = stage;
        this.appTitle = appTitle;
    }

    public void switchTo(AbstractPresenter<?> presenter) {
        stage.setTitle(appTitle + " - " + presenter.getViewTitle());
        stage.setScene(presenter.getView());
        stage.show();
    }
}
