package net.kayn.apothic_extensions;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(ApothicExtensions.MOD_ID)
public class ApothicExtensions {

    public static final String MOD_ID = "apothic_extensions";

    public ApothicExtensions(IEventBus modBus, ModContainer modContainer) {
        modBus.addListener(this::commonSetup);

        ApothicExtensionsConfig.register(modContainer);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }
}
