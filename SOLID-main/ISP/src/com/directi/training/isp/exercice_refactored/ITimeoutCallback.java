package com.directi.training.isp.exercice_refactored;


// Segregated Interface 2: Timer/Timeout Callback
// Only doors that interact with the Timer utility should implement this.
public interface ITimeoutCallback
{
    void timeOutCallback();
}
