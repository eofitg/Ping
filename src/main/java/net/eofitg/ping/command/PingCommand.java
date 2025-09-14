package net.eofitg.ping.command;

import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;

public class PingCommand extends CommandBase {

    private static final Minecraft mc = Minecraft.getMinecraft();

    @Override
    public String getCommandName() {
        return "ping";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/ping";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length != 0) {
            sender.addChatMessage(new ChatComponentText("§eUsage: " + getCommandUsage(sender)));
            return;
        }
        if (!(sender instanceof EntityPlayer)) {
            sender.addChatMessage(new ChatComponentText("§cOnly real player can do /ping command!"));
            return;
        }

        sender.addChatMessage(new ChatComponentText("§aYour current ping is: §r§o" + getPingMessage()));
    }

    private static String getPingMessage() {
        String msg = "N/A";
        NetworkPlayerInfo playerInfo = getPlayerInfo();
        if (playerInfo != null)
            msg = playerInfo.getResponseTime() + "ms";

        return msg;
    }

    private static NetworkPlayerInfo getPlayerInfo() {
        if (mc.getNetHandler() != null && mc.thePlayer != null)
            return mc.getNetHandler().getPlayerInfo(mc.thePlayer.getUniqueID());
        return null;
    }

}
