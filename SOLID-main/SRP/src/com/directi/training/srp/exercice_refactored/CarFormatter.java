package com.directi.training.srp.exercice_refactored;

import java.util.List;

// RESPONSIBILITY: Presentation and Formatting.
// This class is responsible for converting Car data into a displayable string format.
public class CarFormatter
{
    public String getCarsNames(List<Car> cars)
    {
        StringBuilder sb = new StringBuilder();
        for (Car car : cars) {
            sb.append(car.getBrand());
            sb.append(" ");
            sb.append(car.getModel());
            sb.append(", ");
        }
        // Remove the trailing ", " if content exists
        if (sb.length() > 2) {
            return sb.substring(0, sb.length() - 2);
        }
        return "";
    }
}
 
