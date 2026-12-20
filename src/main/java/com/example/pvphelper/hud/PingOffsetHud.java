package com.example.pvphelper.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class PingOffsetHud {

    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onRenderOverlay(RenderGameOverlayEvent.Text event) {
        if (mc.thePlayer == null || mc.getNetHandler() == null) return;

        NetworkPlayerInfo info = mc.getNetHandler().getPlayerInfo(mc.thePlayer.getUniqueID());
        if (info != null) {
            int ping = info.getResponseTime();
            double tickOffset = (ping / 2.0) / 50.0;

            FontRenderer fr = mc.fontRendererObj;
            String text = String.format("\u00a7bPing: \u00a7f%dms \u00a77(%.1f ticks)", ping, tickOffset);
            fr.drawStringWithShadow(text, 10, 22, 0xFFFFFF);
        }
    }
}
