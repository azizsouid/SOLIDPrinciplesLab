package com.directi.training.lsp.exercice_refactored;

// Defines the contract for any object that can be "quacked" and "swum"
// This interface allows for substitution without throwing unexpected exceptions.
public interface IQuackable
{
    void quack();
    void swim();
}

