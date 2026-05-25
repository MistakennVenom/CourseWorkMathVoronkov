package com.security.sensors;

public class SensorDataValidator {
    public double validateAndAverage(int[] sensorReadings) {
        if (sensorReadings == null || sensorReadings.length == 0) {
            throw new IllegalArgumentException("Empty data");
        }
        double sum = 0;
        for (int i = 0; i < sensorReadings.length; i++) {
            int reading = sensorReadings[i];
            if (reading < 0 || reading > 1023) {
                return -1.0; 
            }
            sum += reading;
        }
        return sum / sensorReadings.length;
    }
}
