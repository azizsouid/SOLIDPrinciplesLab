package com.directi.training.dip.exercice_refactored;

import java.io.IOException;

// Abstraction: Defines the contract for reading data from any source.
// High-level modules (like EncodingModule) depend on this.
public interface IDataReader
{
    String read() throws IOException;
}
