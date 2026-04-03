package net.kayn.apothic_extensions.mixin;

import net.kayn.apothic_extensions.client.AffixCodexGui;
import net.kayn.apothic_extensions.client.CodexCompat;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(Screen.class)
public abstract class CompatReforgingInitMixin {

    @Shadow
    protected abstract <T extends GuiEventListener & Renderable & NarratableEntry> T addRenderableWidget(T widget);

    @Unique
    private AffixCodexGui apothic_extensions$codex;

    @Inject(method = "init", at = @At("TAIL"))
    private void apothext$init(CallbackInfo ci) {
        if (!((Object) this instanceof AbstractContainerScreen<?> screen)) return;

        String cn = screen.getClass().getName();
        if (!cn.equals("com.ianm1647.ancientreforging.screen.AncientReforgingScreen")
                && !cn.equals("com.mira.esotericreforging.screen.EsotericReforgingScreen")) return;

        this.apothic_extensions$codex = new AffixCodexGui(screen);

        this.addRenderableWidget(this.apothic_extensions$codex.toggleBtn);
        this.addRenderableWidget(this.apothic_extensions$codex);
    }
}