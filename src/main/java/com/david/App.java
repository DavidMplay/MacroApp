package com.david;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;

import java.io.IOException;

import com.david.Elements.MacroInput;
import com.david.Elements.NumericInput;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        MacroInput protein = new MacroInput("Protein");
        MacroInput carbs = new MacroInput("Carbs");
        MacroInput fats = new MacroInput("Fats");
        GridPane gridpane = new GridPane();
        gridpane.add(protein, 0, 1);
        gridpane.add(carbs, 0, 2);
        gridpane.add(fats, 0, 3);

        Scene scene = new Scene(gridpane, 800, 600);

        stage.setTitle("My Application");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}