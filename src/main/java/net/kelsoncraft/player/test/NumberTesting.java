package net.kelsoncraft.player.test;

import static net.kelsoncraft.util.Util.consoleLog;

public class NumberTesting {

    public enum NumberType {
        MIN,
        MAX,
    }

    public int getMinOrMaxInt(NumberType type) {
        // These are using wrapper classes, I always wondered what the term for these were.
        int intMin = Integer.MIN_VALUE;
        int intMax = Integer.MAX_VALUE;
        switch(type) {
            case MIN -> {
                return intMin;
            }
            case MAX -> {
                return intMax;
            }
            default -> {
                return 0;
            }
        }
    }

    public byte getMinOrMaxByte(NumberType byteType) {
        byte byteMin = Byte.MIN_VALUE;
        byte byteMax = Byte.MAX_VALUE;
        switch (byteType) {
            case MIN -> {
                return byteMin;
            }
            case MAX -> {
                return byteMax;
            }
            default -> {
                return 0;
            }
        }
    }

    /**
     * Get the value ranges, and sizes of number data types.
     */
    public void logNumberTesting() {
        int minInt = getMinOrMaxInt(NumberTesting.NumberType.MIN);
        int maxInt = getMinOrMaxInt(NumberTesting.NumberType.MAX);
        byte minByte = getMinOrMaxByte(NumberTesting.NumberType.MIN);
        byte maxByte = getMinOrMaxByte(NumberTesting.NumberType.MAX);

//        consoleLog("Integer value range (" + minInt + " to " + maxInt + ")");
//        consoleLog("Byte value range (" + minByte + " to " + maxByte + ")");
        consoleLog("Short value range (" + Short.MIN_VALUE + " to " + Short.MAX_VALUE + ")");
        consoleLog("Float value range (" + Float.MIN_VALUE + " to " + Float.MAX_VALUE + ")");
        consoleLog("Long value range (" + Long.MIN_VALUE + " to " + Long.MAX_VALUE + ")");

        // The size in memory for a value can be obtained like this.
//        consoleLog("Size in memory: " + Long.SIZE);
    }

}
