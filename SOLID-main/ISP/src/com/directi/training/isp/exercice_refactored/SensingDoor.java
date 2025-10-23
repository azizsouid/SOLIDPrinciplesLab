package com.directi.training.isp.exercice_refactored;

// SensingDoor implements IDoor and only IProximityCallback, removing the forced dependency on timeOutCallback.
public class SensingDoor implements IDoor, IProximityCallback
{
    private boolean _locked;
    private boolean _opened;

    public SensingDoor(Sensor sensor)
    {
        // Register itself as an IProximityCallback
        sensor.register(this);
    }

    @Override
    public void lock()
    {
        _locked = true;
    }

    @Override
    public void unlock()
    {
        _locked = false;
    }

    @Override
    public void open()
    {
        if (!_locked) {
            _opened = true;
        }
    }

    @Override
    public void close()
    {
        _opened = false;
    }

    @Override
    public void proximityCallback()
    {
        // Actual implementation logic
        System.out.println("Sensing Door: Proximity detected, opening door.");
        _opened = true;
    }
}
