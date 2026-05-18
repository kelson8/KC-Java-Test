package net.kelsoncraft;

import static net.kelsoncraft.TomlFile.readTomlFile;
import static net.kelsoncraft.Util.print;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Read from the toml file for testing.
        print(readTomlFile("test.toml", "test.key"));
    }
}