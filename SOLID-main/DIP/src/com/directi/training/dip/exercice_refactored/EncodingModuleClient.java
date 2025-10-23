package com.directi.training.dip.exercice_refactored;


import java.io.IOException;

// Client: Responsible for creating and injecting concrete dependencies (Dependency Injection).
public class EncodingModuleClient
{
    public static void main(String[] args) throws IOException
    {
        // Scenario 1: File to File Encoding
        System.out.println("--- Scenario 1: File to File Encoding ---");
        IDataReader fileReader = new FileReader("DIP/src/com/directi/training/dip/exercise/beforeEncryption.txt");
        IDataWriter fileWriter = new FileWriter("DIP/src/com/directi/training/dip/exercise/afterEncryption.txt");
        EncodingModule fileEncodingModule = new EncodingModule(fileReader, fileWriter);
        fileEncodingModule.encode();
        System.out.println("File encoding complete. Output written to afterEncryption.txt");


        // Scenario 2: Network to Database Encoding
        System.out.println("\n--- Scenario 2: Network to Database Encoding ---");
        IDataReader networkReader = new NetworkReader("http://myfirstappwith.appspot.com/index.html");
        MyDatabase database = new MyDatabase();
        IDataWriter databaseWriter = new DatabaseWriter(database);
        EncodingModule networkEncodingModule = new EncodingModule(networkReader, databaseWriter);
        networkEncodingModule.encode();
        System.out.println("Network to Database encoding complete.");
    }
}
