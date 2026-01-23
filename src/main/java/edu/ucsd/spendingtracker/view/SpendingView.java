package edu.ucsd.spendingtracker.view;

import edu.ucsd.spendingtracker.model.Category;
import edu.ucsd.spendingtracker.model.Expense;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.List;

public class SpendingView extends BorderPane {
    private final Button summaryButton = new Button("View Summary");
    private final VBox listContainer = new VBox(12);

    public SpendingView() {
        setPadding(new Insets(0, 25, 0, 25));
        setStyle("-fx-background-color: #FFFFFF;");

        Text title = new Text("Spending Tracker");
        title.setStyle("-fx-font-size: 36; -fx-font-weight: bold;");

        summaryButton.setPrefWidth(140);

        VBox headerBox = new VBox(10, title, summaryButton);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.setPadding(new Insets(20, 0, 10, 0));

        ScrollPane scroller = new ScrollPane(listContainer);
        scroller.setFitToWidth(true);
        scroller.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-viewport-fill: #FFFFFF;" +
                "-fx-background: #FFFFFF;" +
                "-fx-border-color: transparent;"
        );

        setTop(headerBox);
        setCenter(scroller);
    }

    public Button getSummaryButton() {
        return summaryButton;
    }

    public void setExpenses(List<Expense> expenses) {
        List<Node> rows = new ArrayList<>();
        for (int i = 0; i < expenses.size(); i++) {
            rows.add(makeRow(i + 1, expenses.get(i)));
        }
        listContainer.getChildren().setAll(rows);
    }

    private HBox makeRow(int idx, Expense exp) {
        Category cat = exp.getCategory();

        HBox row = new HBox(12);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(14, 16, 14, 16));
        row.setStyle(
                "-fx-background-color: " + cat.color + ";" +
                "-fx-background-radius: 10px;" +
                "-fx-border-radius: 10px;"
        );

        Label index = new Label(idx + ".");
        index.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #333333;");
        index.setMinWidth(40);

        Label name = new Label(exp.getName());
        name.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #333333;");
        HBox.setHgrow(name, Priority.ALWAYS);
        name.setMaxWidth(Double.MAX_VALUE);

        Label category = new Label("[" + cat.name() + "]");
        category.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #4F4F4F;");
        category.setMinWidth(150);
        category.setAlignment(Pos.CENTER);

        Label amount = new Label("$" + String.format("%.2f", exp.getAmount()));
        amount.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #333333;");
        amount.setMinWidth(120);
        amount.setAlignment(Pos.CENTER_RIGHT);

        row.getChildren().addAll(index, name, category, amount);
        return row;
    }
}
