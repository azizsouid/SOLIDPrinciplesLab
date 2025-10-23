package com.directi.training.dip.exercice_refactored;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

// Low-Level Detail: Implements IDataWriter for file system access.
public class FileWriter implements IDataWriter
{
    private final String _fileName;

    public FileWriter(String fileName)
    {
        _fileName = fileName;
    }

    @Override
    public void write(String data) throws IOException
    {
        Files.write(Paths.get(_fileName), data.getBytes());
    }
}
