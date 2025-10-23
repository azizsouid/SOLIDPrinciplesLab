package com.directi.training.isp.exercice_refactored;

// TimedDoor implements IDoor and only ITimeoutCallback, removing the forced dependency on proximityCallback.
public class TimedDoor implements IDoor, ITimeoutCallback
{
    private static final int TIME_OUT = 100;
    private boolean _locked;
    private boolean _opened;

    public TimedDoor(Timer timer)
    {
        // Register itself as an ITimeoutCallback
        timer.register(TIME_OUT, this);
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
    public void timeOutCallback()
    {
        // Actual implementation logic
        System.out.println("Timed Door: Timeout occurred, locking door.");
        _locked = true;
    }
}
