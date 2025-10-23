package com.directi.training.srp.exercice_refactored;

import java.util.List;

// RESPONSIBILITY: Core Business Logic/Analysis.
// This class is responsible for determining the "best car" based on business rules.
public class CarManager
{
    // The Manager depends on the Repository (Data Access) but doesn't handle the data access itself.
    private final CarRepository _repository;

    public CarManager(CarRepository repository)
    {
        _repository = repository;
    }

    public Car getBestCar()
    {
        List<Car> cars = _repository.getAllCars();
        Car bestCar = null;
        for (Car car : cars) {
            // Business logic for "best car" is based on model comparison
            if (bestCar == null || car.getModel().compareTo(bestCar.getModel()) > 0) {
                bestCar = car;
            }
        }
        return bestCar;
    }
}
