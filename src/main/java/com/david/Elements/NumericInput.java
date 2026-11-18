package com.david.Elements;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

public class NumericInput extends TextField {

    public NumericInput() {
        setTextFormatter(new TextFormatter<String>(change -> {
            if (change.getControlNewText().matches("\\d*")) {
                return change;
            }
            return null;
        }));
    }

}
