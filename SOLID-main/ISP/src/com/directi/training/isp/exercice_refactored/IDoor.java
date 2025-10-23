package com.directi.training.isp.exercice_refactored;


// Segregated Interface 1: Basic Door Operations
// All doors should implement this interface.
public interface IDoor
{
    void lock();

    void unlock();

    void open();

    void close();
}
