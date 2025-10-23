package com.directi.training.dip.exercice_refactored;

import java.io.IOException;
import java.util.Base64;

// High-Level Module: Now depends ONLY on abstractions (IDataReader and IDataWriter).
// The encoding logic is decoupled from I/O specifics.
public class EncodingModule
{
    private final IDataReader _reader;
    private final IDataWriter _writer;

    // Dependency Injection via constructor
    public EncodingModule(IDataReader reader, IDataWriter writer)
    {
        _reader = reader;
        _writer = writer;
    }

    // Single, generic encode method using the injected dependencies
    public void encode() throws IOException
    {
        System.out.println("EncodingModule: Reading data via abstraction...");
        String inputString = _reader.read();

        // Core business logic (encoding) remains here
        String encodedString = Base64.getEncoder().encodeToString(inputString.getBytes());
        
        System.out.println("EncodingModule: Writing data via abstraction...");
        _writer.write(encodedString);
    }
}
