package net.kayn.apothic_extensions.client;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(modid = "apothic_extensions", value = Dist.CLIENT)
public class AffixCodexCompat {

    private static final String ANCIENT = "com.ianm1647.ancientreforging.screen.AncientReforgingScreen";
    private static final String ESOTERIC = "com.mira.esotericreforging.screen.EsotericReforgingScreen";
    private static final String APOTHEOSIS = "dev.shadowsoffire.apotheosis.affix.reforging.ReforgingScreen";

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof AbstractContainerScreen<?> screen)) return;

        String name = screen.getClass().getName();
        boolean isAncient  = name.equals(ANCIENT)  && ModList.get().isLoaded("ancientreforging");
        boolean isEsoteric = name.equals(ESOTERIC) && ModList.get().isLoaded("esotericreforging");
        boolean isApoth = screen.getClass().getName().equals(APOTHEOSIS);

        if (!isApoth && !isAncient && !isEsoteric) return;

        AffixCodexGui codex = new AffixCodexGui(screen);
        CodexScreenStore.put(screen, codex);

        event.addListener(codex);
        event.addListener(codex.toggleBtn);

        if (AffixCodexGui.wasOpen) {
            codex.toggleVisibility();
        }
    }
}
