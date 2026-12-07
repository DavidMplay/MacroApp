package com.david.Elements;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import com.david.Logic.CalorieCalculator;

public class CalculateButton extends Button {

    private CalorieCalculator calculator;

    public CalculateButton(TextField resultLabel, MacroInput protein, MacroInput carbs, MacroInput fats) {

        super("Calculate");

        calculator = new CalorieCalculator();

        setOnAction(event -> {
            double protVal = Double.parseDouble(protein.getNumberInput().getText());
            double carbval = Double.parseDouble(carbs.getNumberInput().getText());
            double fatVal = Double.parseDouble(fats.getNumberInput().getText());

            double result = calculator.calculate(protVal, carbval, fatVal);

            resultLabel.setText("Calories: " + result);

        });
    }

}
