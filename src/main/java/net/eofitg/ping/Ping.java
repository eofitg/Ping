package net.eofitg.ping;

import net.eofitg.ping.command.PingCommand;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
        modid = "ping",
        name = "Ping",
        version = "1.0",
        acceptedMinecraftVersions = "[1.8.9]"
)
public class Ping {

    @Mod.EventHandler
    public void init(FMLInitializationEvent e) {
        ClientCommandHandler.instance.registerCommand(new PingCommand());
    }

}
