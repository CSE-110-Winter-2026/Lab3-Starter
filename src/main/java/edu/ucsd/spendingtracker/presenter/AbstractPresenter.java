package edu.ucsd.spendingtracker.presenter;

import javafx.scene.Scene;
import javafx.scene.layout.Region;

public abstract class AbstractPresenter<V extends Region> {
    protected final V view;
    protected final Scene scene;

    protected AbstractPresenter(V view) {
        this.view = view;
        this.scene = new Scene(view, 500, 600);
    }

    public Scene getView() {
        return scene;
    }

    public abstract String getViewTitle();
}
