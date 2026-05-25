package com.security.sensors;

import org.junit.Test;
import org.junit.Assert;

public class SensorDataValidatorTest {
    private final SensorDataValidator validator = new SensorDataValidator();
    private static final double DELTA = 0.01;

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyDataThrowsException() {
        validator.validateAndAverage(new int[]{});
    }

    @Test
    public void testSingleValidReading() {
        Assert.assertEquals(500.0, validator.validateAndAverage(new int[]{500}), DELTA);
    }

    @Test
    public void testOutliersReturnsError() {
        Assert.assertEquals(-1.0, validator.validateAndAverage(new int[]{1500}), DELTA);
    }

    @Test
    public void testMultipleReadingsAverage() {
        Assert.assertEquals(511.66, validator.validateAndAverage(new int[]{512, 1023, 0}), DELTA);
    }
}
