
package com.david.Logic;

public class CalorieCalculator {

    public double calculate(double protein, double carbs, double fats) {
        return (protein * 4) + (carbs * 4) + (fats * 9);
    }

}
