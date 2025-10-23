package com.directi.training.ocp.exercice_refactored;


// Concrete implementation for Time Slots.
// This class extends functionality by implementing IResource.
public class TimeSlotResource implements IResource
{
    private int _nextFreeTimeSlotId = 101;

    @Override
    public int allocate()
    {
        int id = findFreeTimeSlot();
        markTimeSlotBusy(id);
        System.out.println("TimeSlotResource: Allocated time slot with ID " + id);
        return id;
    }

    @Override
    public void free(int resourceId)
    {
        markTimeSlotFree(resourceId);
        System.out.println("TimeSlotResource: Freed time slot with ID " + resourceId);
    }

    // Low-level details specific to time slot management
    private int findFreeTimeSlot()
    {
        // Dummy logic: In a real app, this would query the system for an available slot
        return _nextFreeTimeSlotId++;
    }

    private void markTimeSlotBusy(int resourceId)
    {
        // Dummy logic: Mark the slot as busy in the system's schedule
    }

    private void markTimeSlotFree(int resourceId)
    {
        // Dummy logic: Mark the slot as free in the system's schedule
    }
}
