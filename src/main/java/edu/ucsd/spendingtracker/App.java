package edu.ucsd.spendingtracker;

import java.util.List;

import edu.ucsd.spendingtracker.datasource.InMemoryDataSource;
import edu.ucsd.spendingtracker.model.Category;
import edu.ucsd.spendingtracker.model.Expense;
import edu.ucsd.spendingtracker.presenter.AppPresenter;
import edu.ucsd.spendingtracker.repository.ExpenseRepository;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

class ExpenseRow extends HBox {

    private final Label index;
    private final Label expenseName;
    private final Label categoryLabel;
    private final Label amountLabel;

    ExpenseRow(int idx, String name, Category cat, double amount) {
        this.setPrefSize(500, 40);
        this.setPadding(new Insets(5, 10, 5, 10));
        this.setAlignment(Pos.CENTER_LEFT);
        this.setSpacing(10);

        // Apply the category color to the entire row
        this.setStyle(
            "-fx-background-color: " + cat.color + ";"
                + " -fx-border-color: #D3D3D3;"
                + " -fx-border-width: 0 0 1 0;"
                + " -fx-font-weight: bold;"
                + " -fx-border-radius: 5px;"
                + " -fx-background-radius: 5px;"
        );

        index = new Label(idx + ".");
        index.setPrefWidth(30);

        expenseName = new Label(name);
        expenseName.setPrefWidth(220);

        categoryLabel = new Label("[" + cat.name() + "]");
        categoryLabel.setPrefWidth(120);
        categoryLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: #555555;");

        amountLabel = new Label("$" + String.format("%.2f", amount));
        amountLabel.setPrefWidth(80);
        amountLabel.setTextAlignment(TextAlignment.RIGHT);

        this.getChildren().addAll(index, expenseName, categoryLabel, amountLabel);
    }
}

class ExpenseList extends VBox {

    ExpenseList(List<Expense> expenses) {
        this.setSpacing(5);
        this.setPrefSize(500, 560);
        this.setStyle("-fx-background-color: #FFFFFF;");
        setExpenses(expenses);
    }

    public void setExpenses(List<Expense> expenses) {
        this.getChildren().clear();
        int idx = 1;
        for (Expense e : expenses) {
            this.getChildren().add(
                new ExpenseRow(idx++, e.getName(), e.getCategory(), e.getAmount())
            );
        }
    }
}

class Header extends HBox {
    Header() {
        this.setPrefSize(500, 80);
        this.setStyle("-fx-background-color: #FFFFFF;");

        VBox container = new VBox();
        Text titleText = new Text("Spending Tracker");
        titleText.setStyle("-fx-font-weight: bold; -fx-font-size: 24;");

        container.getChildren().addAll(titleText);
        container.setAlignment(Pos.CENTER);

        this.getChildren().add(container);
        this.setAlignment(Pos.CENTER);
    }
}

class AppFrame extends BorderPane {

    private final Header header;
    private final ExpenseList expenseList;

    AppFrame() {
        header = new Header();

        // ---- MVP wiring: DataSource -> Repository -> Presenter -> View ----
        InMemoryDataSource ds = new InMemoryDataSource();
        ExpenseRepository repo = new ExpenseRepository(ds);
        AppPresenter presenter = new AppPresenter(repo);

        // If your repository method name differs, change this line accordingly:
        // e.g., presenter.findAllExpenses() or repo.findAll()
        List<Expense> expenses = presenter.getExpenses();
        // ------------------------------------------------------------------

        expenseList = new ExpenseList(expenses);

        ScrollPane scroller = new ScrollPane(expenseList);
        scroller.setFitToWidth(true);
        scroller.setFitToHeight(true);

        // Remove default ScrollPane border
        scroller.setStyle(
            "-fx-background-color: transparent;"
                + " -fx-viewport-fill: #FFFFFF;"
                + " -fx-background: #FFFFFF;"
                + " -fx-border-color: transparent;"
        );

        // Frame background + padding
        this.setStyle("-fx-background-color: #FFFFFF;");
        this.setPadding(new Insets(0, 25, 0, 25));

        this.setTop(header);
        this.setCenter(scroller);

        HBox emptyFooter = new HBox();
        emptyFooter.setPrefHeight(30);
        this.setBottom(emptyFooter);
    }
}

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        AppFrame root = new AppFrame();

        primaryStage.setTitle("Spending Tracker");
        primaryStage.setScene(new Scene(root, 500, 600));
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
