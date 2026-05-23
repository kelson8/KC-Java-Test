package net.kelsoncraft;

import java.util.HashMap;

import static net.kelsoncraft.util.Util.consoleLog;

public class MapTest {

    public void playerHashMapTest() {
        // A hash map probably isn't a good idea to make a command toggle with in Minecraft.
        // These are just for experimenting with.
        HashMap<String, Boolean> godStatus = new HashMap<>();

        godStatus.put("kelson8", true);

        if(godStatus.get("kelson8")) {
            consoleLog("God mode enabled for kelson8");
//            consoleLog(godStatus.get("kelson8"));
        } else {
            consoleLog("God mode disabled for kelson8");
        }

        godStatus.remove("kelson8");
    }

}
