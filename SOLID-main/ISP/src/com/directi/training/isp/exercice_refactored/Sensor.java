package com.directi.training.isp.exercice_refactored;


import java.util.Random;

// The Sensor now depends only on the IProximityCallback interface.
public class Sensor
{
    // The Sensor now registers an IProximityCallback, not a fat Door.
    public void register(IProximityCallback callback)
    {
        System.out.println("Sensor: Registering for proximity detection.");
        // Simulated sensing loop
        while (true) {
            if (isPersonClose()) {
                callback.proximityCallback();
                break;
            }
            // In a real application, you'd wait or use proper threading/events
            break;
        }
    }

    private boolean isPersonClose()
    {
        return new Random().nextBoolean();
    }
}
