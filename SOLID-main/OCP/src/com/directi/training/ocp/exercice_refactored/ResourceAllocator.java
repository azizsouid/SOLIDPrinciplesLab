package com.directi.training.ocp.exercice_refactored;


// High-level module: Now depends only on the IResource abstraction.
// It is "closed" because if a new resource is added (e.g., MachineSlotResource),
// this class does not need to change.
public class ResourceAllocator
{
    public int allocate(IResource resource)
    {
        // The allocator doesn't know *how* the allocation happens, only that it can
        // delegate the action to an object implementing IResource.
        return resource.allocate();
    }

    public void free(IResource resource, int resourceId)
    {
        // The allocator doesn't know *how* the freeing happens, only that it can
        // delegate the action to an object implementing IResource.
        resource.free(resourceId);
    }
}

