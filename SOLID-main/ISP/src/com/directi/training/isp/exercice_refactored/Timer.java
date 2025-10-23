package com.directi.training.isp.exercice_refactored;


import java.util.TimerTask;

// The Timer now depends only on the ITimeoutCallback interface.
public class Timer
{
    public void register(long timeOut, final ITimeoutCallback callback)
    {
        System.out.println("Timer: Registering timeout for " + timeOut + "ms.");
        java.util.Timer timerUtility = new java.util.Timer();
        timerUtility.schedule(new TimerTask()
        {
            @Override
            public void run()
            {
                callback.timeOutCallback();
            }
        }, timeOut);
    }
}

