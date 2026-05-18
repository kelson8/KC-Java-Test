package net.kelsoncraft;

public class Util {

    /**
     * Basic function to print text to the console, I may rename this function later.
     * @param text The text to print.
     */
    public static void print(String text) {
        System.out.println("[KC-Test]: " + text);
    }

    /**
     * Get the current program directory.
     * <a href="https://stackoverflow.com/questions/4871051/how-to-get-the-current-working-directory-in-java">Get Working Directory In Java</a>
     * @return The current program directory.
     */
    public static String getCurrentDirectory() {
//        h
        return System.getProperty("user.dir");
    }
}
