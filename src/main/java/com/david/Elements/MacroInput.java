package com.david.Elements;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MacroInput extends VBox {
    public MacroInput(String MacroType) {
        Label label = new Label(MacroType);
        NumericInput inputField = new NumericInput();

        getChildren().addAll(label, inputField);
    }
}
