package com.directi.training.dip.exercice_refactored;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

// Low-Level Detail: Implements IDataReader for network access.
public class NetworkReader implements IDataReader
{
    private final String _url;

    public NetworkReader(String url)
    {
        _url = url;
    }

    @Override
    public String read() throws IOException
    {
        URL url = new URL(_url);
        try (InputStream in = url.openStream();
             BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
            
            StringBuilder inputString = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                inputString.append(line).append("\n");
            }
            return inputString.toString().trim(); 
        }
    }
}
