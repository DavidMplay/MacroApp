
package com.david;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import com.david.Elements.CalculateButton;
import com.david.Elements.MacroInput;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        MacroInput protein = new MacroInput("Protein");
        MacroInput carbs = new MacroInput("Carbs");
        MacroInput fats = new MacroInput("Fats");
        MacroInput grams = new MacroInput("Grams");
        TextField result = new TextField();
        result.setEditable(false);
        result.setPromptText("Total Calories");
        CalculateButton calculate = new CalculateButton(result, protein, carbs, fats);
        HBox bottom = new HBox(10);

        bottom.setAlignment(Pos.CENTER_RIGHT);
        bottom.getChildren().addAll(result, calculate);

        GridPane gridpane = new GridPane();

        // Add elements to GridPane
        gridpane.add(protein, 0, 1);
        gridpane.add(carbs, 0, 2);
        gridpane.add(fats, 0, 3);

        gridpane.add(grams, 1, 1);

        // Grid spacing
        gridpane.setPadding(new Insets(10));
        gridpane.setVgap(10);
        gridpane.setHgap(10);

        // Root layout
        BorderPane root = new BorderPane();

        // Put GridPane at the top
        root.setTop(gridpane);

        // Put button at bottom right
        BorderPane.setAlignment(calculate, Pos.BOTTOM_RIGHT);
        root.setBottom(bottom);

        // Add some spacing around the button
        BorderPane.setMargin(calculate, new Insets(10));

        Scene scene = new Scene(root, 800, 600);

        stage.setTitle("My Application");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
