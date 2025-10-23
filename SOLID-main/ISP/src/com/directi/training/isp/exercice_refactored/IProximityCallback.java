package com.directi.training.isp.exercice_refactored;


// Segregated Interface 3: Sensor/Proximity Callback
// Only doors that interact with the Sensor utility should implement this.
public interface IProximityCallback
{
    void proximityCallback();
}
