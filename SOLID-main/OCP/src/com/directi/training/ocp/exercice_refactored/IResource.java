package com.directi.training.ocp.exercice_refactored;

// Defines the common contract for any allocatable resource.
// This interface makes the high-level ResourceAllocator closed for modification.
public interface IResource 
{
    /**
     * Allocates a resource and returns its unique ID.
     */
    int allocate();

    /**
     * Frees a previously allocated resource.
     */
    void free(int resourceId);
}