package com.example.pvphelper.network;

import io.netty.channel.Channel;
import io.netty.channel.ChannelOption;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;

public class NettyOptimizer {

    @SubscribeEvent
    public void onClientConnect(FMLNetworkEvent.ClientConnectedToServerEvent event) {
        try {
            Channel channel = event.manager.channel();
            if (channel != null && channel.config() != null) {
                channel.config().setOption(ChannelOption.TCP_NODELAY, true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
