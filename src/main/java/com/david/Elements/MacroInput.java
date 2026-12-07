
package com.david.Elements;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MacroInput extends VBox {

    private NumericInput inputField;

    public MacroInput(String macroType) {

        Label label = new Label(macroType);
        inputField = new NumericInput();

        getChildren().addAll(label, inputField);
    }

    public NumericInput getNumberInput() {
        return inputField;
    }
}
