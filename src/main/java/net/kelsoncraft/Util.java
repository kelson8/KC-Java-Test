package net.kelsoncraft;

public class Util {

    public static void print(String text) {
        System.out.println("[KC-Test]: " + text);
    }

    public static String getCurrentDirectory() {
//        https://stackoverflow.com/questions/4871051/how-to-get-the-current-working-directory-in-java
        return System.getProperty("user.dir");
    }
}
