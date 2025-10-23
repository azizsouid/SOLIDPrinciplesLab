package com.directi.training.lsp.exercice_refactored;

// The Pool now depends only on the IQuackable abstraction.
public class Pool
{
    public void run()
    {
        Duck donaldDuck = new Duck();
        ElectronicDuck electricDuck = new ElectronicDuck();

        // The pool can now safely treat both as IQuackable
        quack(donaldDuck, electricDuck);
        // Note: The Pool does not need to know or call turnOn() on the ElectronicDuck

        System.out.println("--- Turning on electronic duck ---");
        electricDuck.turnOn();
        quack(donaldDuck, electricDuck);

        swim(donaldDuck, electricDuck);
    }

    // Now accepts any IQuackable
    private void quack(IQuackable... quackables)
    {
        for (IQuackable quackable : quackables) {
            quackable.quack();
        }
    }

    // Now accepts any IQuackable
    private void swim(IQuackable... quackables)
    {
        for (IQuackable quackable : quackables) {
            quackable.swim();
        }
    }

    public static void main(String[] args)
    {
        Pool pool = new Pool();
        pool.run();
    }
}
