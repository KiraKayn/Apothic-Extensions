package net.kayn.apothic_extensions.client;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "apothic_extensions", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AffixCodexCompat {

    private static final String ANCIENT = "com.ianm1647.ancientreforging.screen.AncientReforgingScreen";
    private static final String ESOTERIC = "com.mira.esotericreforging.screen.EsotericReforgingScreen";
    private static final String APOTHEOSIS = "dev.shadowsoffire.apotheosis.adventure.affix.reforging.ReforgingScreen";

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

    @SubscribeEvent
    public static void onScreenRenderPost(ScreenEvent.Render.Post event) {
        if (!(event.getScreen() instanceof AbstractContainerScreen<?> screen)) return;

        String name = screen.getClass().getName();
        boolean isAncient  = name.equals(ANCIENT)  && ModList.get().isLoaded("ancientreforging");
        boolean isEsoteric = name.equals(ESOTERIC) && ModList.get().isLoaded("esotericreforging");
        boolean isApoth = screen.getClass().getName().equals(APOTHEOSIS);

        if (!isApoth && !isAncient && !isEsoteric) return;

        AffixCodexGui codex = CodexScreenStore.get(screen);
        if (codex != null && codex.isOpen()) {
            codex.renderLateTooltip(event.getGuiGraphics(), event.getMouseX(), event.getMouseY());
        }
    }
}