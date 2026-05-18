package net.kelsoncraft;

import com.electronwill.nightconfig.core.file.FileConfig;

import java.io.File;
import static net.kelsoncraft.Util.print;



public class TomlFile {

    // https://github.com/tomlj/tomlj
//    public static String readTomlFile(String tomlFile, String tomlValue) throws IOException {
//
//        Path source = Paths.get(tomlFile);
//        TomlParseResult result = Toml.parse(source);
//        result.errors().forEach(error -> System.err.println(error.toString()));
//
//        return result.getString(tomlValue);
//    }

    /**
     * Read from toml file with
     * <a href="https://github.com/TheElectronWill/night-config/wiki/Configurations">Night-Config Toml API</a>
     * @param tomlFile The toml file to read.
     * @param tomlKey The key to read from the toml file.
     * @return The content from the toml file if it exists.
     */
    public static String readTomlFile(String tomlFile, String tomlKey) {
        try {
            File configFile = new File(tomlFile);
            FileConfig config = FileConfig.of(configFile); // Associates the file to the config
// For now, the configuration is empty. We need to read its content:
            config.load(); // Reads the file and populates the config
            return config.get(tomlKey);
        }

        catch (Exception e) {
            print("Error reading config file: " + e.getMessage());
            return "Error reading config file: ";
        }
    }

    /**
     * Write a value to a key in a toml file
     * @param tomlFile The toml file to read.
     * @param tomlKey The key to write a new value to the toml file.
     * @param newValue The new value to write into the key.
     */
    public static void writeTomlFile(String tomlFile, String tomlKey, String newValue) {
        try {
            File configFile = new File(tomlFile);
            FileConfig config = FileConfig.of(configFile); // Associates the file to the config
            config.set(tomlKey, newValue);
            config.save();
            config.close();
        }

        catch (Exception e) {
            print("Error reading config file: " + e.getMessage());
        }
    }

}
