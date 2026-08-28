package com.ozthe1st.sas.event;

import com.ozthe1st.sas.SASMod;
import com.ozthe1st.sas.networking.ModMessages;
import com.ozthe1st.sas.networking.packet.EyesStatusC2SPacket;
import com.ozthe1st.sas.util.KeyBinding;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class ClientEvents {

    @Mod.EventBusSubscriber(modid = SASMod.MOD_ID, value= Dist.CLIENT)
    public static class ClientForgeEvents {

        @SubscribeEvent
        public static void onKeyRegister(RegisterKeyMappingsEvent event) {
            event.register(KeyBinding.ACTIVATE_KEY);
            event.register(KeyBinding.WHEEL_KEY);
        }

        @SubscribeEvent
        public static void onKeyInput(InputEvent.Key event) {
            if (KeyBinding.ACTIVATE_KEY.consumeClick()) {
                ModMessages.sendToServer(new EyesStatusC2SPacket());
            }
            
        }
    }

    @Mod.EventBusSubscriber(modid = SASMod.MOD_ID, value= Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ClientModBusEvents {
        @SubscribeEvent
        public static void onKeyRegister(RegisterKeyMappingsEvent event) {
            event.register(KeyBinding.ACTIVATE_KEY);
            event.register(KeyBinding.WHEEL_KEY);
        }


    }

}
