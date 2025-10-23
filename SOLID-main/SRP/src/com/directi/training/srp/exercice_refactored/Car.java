package com.directi.training.srp.exercice_refactored;

// RESPONSIBILITY: Data structure for a Car.
// (Already compliant with SRP, as it only holds car properties.)
public class Car
{
    private final String _id;
    private final String _model;
    private final String _brand;

    public Car(String id, String model, String brand)
    {
        _id = id;
        _model = model;
        _brand = brand;
    }

    public String getId()
    {
        return _id;
    }

    public String getModel()
    {
        return _model;
    }

    public String getBrand()
    {
        return _brand;
    }
}
