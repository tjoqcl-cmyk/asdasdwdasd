package com.example.pvphelper;

import com.example.pvphelper.hud.HitTimingHud;
import com.example.pvphelper.hud.PingOffsetHud;
import com.example.pvphelper.network.NettyOptimizer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = PvPHelperMod.MODID, version = PvPHelperMod.VERSION, clientSideOnly = true)
public class PvPHelperMod {
    public static final String MODID = "pvphelper";
    public static final String VERSION = "1.0.0";

    @EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new NettyOptimizer());
        MinecraftForge.EVENT_BUS.register(new HitTimingHud());
        MinecraftForge.EVENT_BUS.register(new PingOffsetHud());
    }
}
