package net.kelsoncraft.util;

public class Util {

    /**
     * Basic function to print text to the console, I may rename this function later.
     * @param text The text to print.
     */
    public static void consoleLog(String text) {
        System.out.println(Messages.logPrefix + text);
    }

    /**
     * Get the current program directory.
     * <a href="https://stackoverflow.com/questions/4871051/how-to-get-the-current-working-directory-in-java">Get Working Directory In Java</a>
     * @return The current program directory.
     */
    public String getCurrentDirectory() {
        return System.getProperty("user.dir");
    }
}
