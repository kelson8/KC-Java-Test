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
     * @param tomlValue The value to read from the toml file.
     * @return The content from the toml file if it exists.
     */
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
