package com.directi.training.ocp.exercice_refactored;


// Concrete implementation for Space Slots.
// This class extends functionality by implementing IResource.
public class SpaceSlotResource implements IResource
{
    private int _nextFreeSpaceSlotId = 5001;

    @Override
    public int allocate()
    {
        int id = findFreeSpaceSlot();
        markSpaceSlotBusy(id);
        System.out.println("SpaceSlotResource: Allocated space slot with ID " + id);
        return id;
    }

    @Override
    public void free(int resourceId)
    {
        markSpaceSlotFree(resourceId);
        System.out.println("SpaceSlotResource: Freed space slot with ID " + resourceId);
    }

    // Low-level details specific to space slot management
    private int findFreeSpaceSlot()
    {
        // Dummy logic: In a real app, this would query the inventory system
        return _nextFreeSpaceSlotId++;
    }

    private void markSpaceSlotBusy(int resourceId)
    {
        // Dummy logic: Mark the space slot as occupied
    }

    private void markSpaceSlotFree(int resourceId)
    {
        // Dummy logic: Mark the space slot as available
    }
}
