package edu.ucsd.spendingtracker.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class SummaryView extends BorderPane {
    private final Button backButton = new Button("Back to Expenses");
    private final Text totalText = new Text("$0.00");

    public SummaryView() {
        setPadding(new Insets(0, 25, 0, 25));
        setStyle("-fx-background-color: #FFFFFF;");

        Text title = new Text("Total Spending");
        title.setStyle("-fx-font-size: 36; -fx-font-weight: bold;");

        totalText.setStyle(
            "-fx-font-size: 48;" +
            "-fx-font-weight: bold;" +
            "-fx-fill: #2e7d32;"   
        );

        backButton.setPrefWidth(140);

        VBox box = new VBox(18, title, totalText, backButton);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(40, 0, 0, 0));

        setCenter(box);
    }

    public Button getBackButton() {
        return backButton;
    }

    public void setTotal(double total) {
        totalText.setText("$" + String.format("%.2f", total));
    }
}
