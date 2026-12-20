package com.example.pvphelper.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HitTimingHud {

    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onRenderOverlay(RenderGameOverlayEvent.Text event) {
        if (mc.objectMouseOver != null && mc.objectMouseOver.entityHit != null) {
            Entity target = mc.objectMouseOver.entityHit;
            if (target instanceof EntityLivingBase) {
                EntityLivingBase living = (EntityLivingBase) target;
                FontRenderer fr = mc.fontRendererObj;

                String status = (living.hurtTime == 0) ? "\u00a7aREADY" : "\u00a7cWAIT (" + living.hurtTime + ")";
                fr.drawStringWithShadow(status, 10, 10, 0xFFFFFF);
            }
        }
    }
}
