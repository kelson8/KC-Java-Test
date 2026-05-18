package net.kelsoncraft;

import org.tomlj.Toml;
import org.tomlj.TomlParseResult;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import static net.kelsoncraft.TomlFile.readTomlFile;
import static net.kelsoncraft.Util.getCurrentDirectory;
import static net.kelsoncraft.Util.print;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        // Read from the toml file for testing.
        print(readTomlFile("test.toml", "test.key"));


    }
}