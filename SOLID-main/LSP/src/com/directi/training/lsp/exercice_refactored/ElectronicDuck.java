package com.directi.training.lsp.exercice_refactored;

// ElectronicDuck implements both Quackable and Turnable.
// It adheres to LSP by handling its "off" state gracefully, without throwing unexpected exceptions.
public class ElectronicDuck implements IQuackable, ITurnable
{
    private boolean _on = false;

    @Override
    public void quack()
    {
        if (_on) {
            System.out.println("Electronic duck quack...");
        } else {
            // LSP compliant: Instead of throwing a RuntimeException, it handles the failure
            // state gracefully (by printing a message or doing nothing).
            System.out.println("Electronic duck is off and cannot quack.");
        }
    }

    @Override
    public void swim()
    {
        if (_on) {
            System.out.println("Electronic duck swim");
        } else {
            // LSP compliant: Handles the off state gracefully.
            System.out.println("Electronic duck is off and cannot swim.");
        }
    }

    @Override
    public void turnOn()
    {
        _on = true;
        System.out.println("Electronic duck turned on.");
    }

    @Override
    public void turnOff()
    {
        _on = false;
        System.out.println("Electronic duck turned off.");
    }
}