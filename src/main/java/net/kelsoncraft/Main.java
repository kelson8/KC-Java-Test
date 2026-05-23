package net.kelsoncraft;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.kelsoncraft.player.test.NumberTesting;
//import net.kelsoncraft.player.test.PlayerBackpack;

import static net.kelsoncraft.util.Util.consoleLog;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws CommandSyntaxException {

        TomlFile tomlFile = new TomlFile();
        MapTest mapTest = new MapTest();
        MiscUtil miscUtil = new MiscUtil();
        NumberTesting numberTesting = new NumberTesting();

        String tomlFileToRead = "test.toml";
        String tomlKey = "test.key";
        String newTomlValue = "NewTestFromFile";

//        mapTest.playerHashMapTest();


        // Experimental testing
//        PlayerBackpack playerBackpack = new PlayerBackpack();
//        String[] backpackContents = {"minecraft:diamond x1", "minecraft:emerald x2"};
//        playerBackpack.displayBackpackContents(backpackContents);



        // Strips this number down to just 2.22
        String numbersResult = " " + miscUtil.truncateNumbers(2.22222234234234);
//        consoleLog(numbersResult);

        numberTesting.logNumberTesting();

//        BrigadierTest brigadierTest = new  BrigadierTest();
//        brigadierTest.brigadierTest();

        // Read from the toml file for testing.
//        consoleLog(tomlFile.readTomlFile(tomlFileToRead, tomlKey));
//        tomlFile.writeTomlFile(tomlFileToRead, tomlKey, newTomlValue);
    }
}