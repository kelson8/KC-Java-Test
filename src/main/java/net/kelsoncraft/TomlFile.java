package net.kelsoncraft;

import com.electronwill.nightconfig.core.file.FileConfig;
import org.tomlj.Toml;
import org.tomlj.TomlParseResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import static net.kelsoncraft.Util.print;

// https://github.com/tomlj/tomlj

public class TomlFile {

//    public static String readTomlFile(String tomlFile, String tomlValue) throws IOException {
//
//        Path source = Paths.get(tomlFile);
//        TomlParseResult result = Toml.parse(source);
//        result.errors().forEach(error -> System.err.println(error.toString()));
//
//        return result.getString(tomlValue);
//    }

    public static String readTomlFile(String tomlFile, String tomlValue) {
        try {
            File configFile = new File(tomlFile);
            FileConfig config = FileConfig.of(configFile); // Associates the file to the config
// For now, the configuration is empty. We need to read its content:
            config.load(); // Reads the file and populates the config
            return config.get(tomlValue);
        }

        catch (Exception e) {
            print("Error reading config file: " + e.getMessage());
            return "Error reading config file: ";
        }
    }

}
