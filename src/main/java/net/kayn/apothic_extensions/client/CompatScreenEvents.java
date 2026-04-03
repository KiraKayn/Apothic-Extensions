package net.kayn.apothic_extensions.client;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CompatScreenEvents {

    private static final String ANCIENT = "com.ianm1647.ancientreforging.screen.AncientReforgingScreen";
    private static final String ESOTERIC = "com.mira.esotericreforging.screen.EsotericReforgingScreen";

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof AbstractContainerScreen<?> screen)) return;
        String name = screen.getClass().getName();

        boolean isAncient  = name.equals(ANCIENT)  && ModList.get().isLoaded("ancientreforging");
        boolean isEsoteric = name.equals(ESOTERIC) && ModList.get().isLoaded("esotericreforging");

        if (isAncient || isEsoteric) {
            AffixCodexGui codex = new AffixCodexGui(screen);
            event.addListener(codex);
            event.addListener(codex.toggleBtn);
        }
    }
}