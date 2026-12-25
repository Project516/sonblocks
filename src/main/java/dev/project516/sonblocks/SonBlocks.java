package dev.project516.sonblocks;

import dev.project516.sonblocks.util.RegistryHandler;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(SonBlocks.MOD_ID)
public class SonBlocks {
    public static final String MOD_ID = "sonblocks";

    public SonBlocks(IEventBus modEventBus) {
        RegistryHandler.register(modEventBus);
    }
}
