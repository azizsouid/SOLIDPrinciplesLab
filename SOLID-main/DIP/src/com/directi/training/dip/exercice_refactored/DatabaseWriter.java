package com.directi.training.dip.exercice_refactored;


// Low-Level Detail: Implements IDataWriter for database access.
// It acts as an adapter, depending on the concrete MyDatabase.
public class DatabaseWriter implements IDataWriter
{
    private final MyDatabase _database;

    public DatabaseWriter(MyDatabase database)
    {
        _database = database;
    }

    @Override
    public void write(String data)
    {
        // Delegate writing to the concrete database
        int id = _database.write(data);
        System.out.println("DatabaseWriter: Data written successfully with ID " + id);
    }
}
