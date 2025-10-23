package com.directi.training.dip.exercice_refactored;

import java.io.IOException;

// Abstraction: Defines the contract for writing data to any destination.
// High-level modules (like EncodingModule) depend on this.
public interface IDataWriter
{
    void write(String data) throws IOException;
}
