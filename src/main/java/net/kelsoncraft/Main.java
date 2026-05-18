package net.kelsoncraft;

import static net.kelsoncraft.Util.consoleLog;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        TomlFile tomlFile = new TomlFile();

        String tomlFileToRead = "test.toml";
        String tomlKey = "test.key";
        String newTomlValue = "NewTestFromFile";

        // Read from the toml file for testing.
        consoleLog(tomlFile.readTomlFile(tomlFileToRead, tomlKey));
//        tomlFile.writeTomlFile(tomlFileToRead, tomlKey, newTomlValue);
    }
}