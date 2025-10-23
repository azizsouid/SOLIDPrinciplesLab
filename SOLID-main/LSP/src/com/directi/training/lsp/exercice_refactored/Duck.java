package com.directi.training.lsp.exercice_refactored;

// Natural Duck implements the basic quackable behavior.
public class Duck implements IQuackable
{
    @Override
    public void quack()
    {
        System.out.println("Quack...");
    }

    @Override
    public void swim()
    {
        System.out.println("Swim...");
    }
}