package net.kelsoncraft.player.test;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

import static com.mojang.brigadier.arguments.IntegerArgumentType.getInteger;
import static com.mojang.brigadier.arguments.IntegerArgumentType.integer;
import static com.mojang.brigadier.builder.LiteralArgumentBuilder.literal;
import static com.mojang.brigadier.builder.RequiredArgumentBuilder.argument;

public class BrigadierTest {

    /**
     * Testing with the Mojang open source
     * <a href="https://github.com/Mojang/brigadier/tree/master">Brigadier</a> tool.
     * I have no idea how to use this in Java, but I might experiment with it a bit later.
     */
    public void brigadierTest() throws CommandSyntaxException {
        CommandDispatcher<Object> dispatcher = new CommandDispatcher<>();

        dispatcher.register(
                literal("test")
                        .then(argument("arg1", integer()))
                        .executes(c -> {
                            System.out.println("arg1 is " + getInteger(c, "arg1"));
                            return 1;
                        })
                        .executes(c -> {
                            System.out.println("Called arg1 with no arguments");
                            return 1;
                        })
                );

        // TODO Figure out how to add arguments to this.
//        dispatcher.execute("test 22", dispatcher);
        dispatcher.execute("test", dispatcher);
    }
}
