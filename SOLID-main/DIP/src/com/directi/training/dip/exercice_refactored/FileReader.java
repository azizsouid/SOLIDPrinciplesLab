package com.directi.training.dip.exercice_refactored;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Collectors;

// Low-Level Detail: Implements IDataReader for file system access.
public class FileReader implements IDataReader
{
    private final String _fileName;

    public FileReader(String fileName)
    {
        _fileName = fileName;
    }

    @Override
    public String read() throws IOException
    {
        // Reads all lines and joins them into a single string
        return Files.lines(Paths.get(_fileName)).collect(Collectors.joining("\n"));
    }
}
