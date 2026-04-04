package net.kayn.apothic_extensions.client;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "apothic_extensions", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AffixCodexRenderHandler {

    @SubscribeEvent
    public static void onScreenRender(ScreenEvent.Render.Post event) {
        if (!(event.getScreen() instanceof AbstractContainerScreen<?> screen)) return;

        AffixCodexGui codex = CodexScreenStore.get(screen);
        if (codex != null && codex.isOpen()) {
            codex.render(event.getGuiGraphics(), event.getMouseX(), event.getMouseY(), event.getPartialTick());
            codex.renderLateTooltip(event.getGuiGraphics(), event.getMouseX(), event.getMouseY());
        }
    }
}