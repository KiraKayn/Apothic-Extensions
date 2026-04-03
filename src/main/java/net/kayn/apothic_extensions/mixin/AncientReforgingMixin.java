package net.kayn.apothic_extensions.mixin;

import net.kayn.apothic_extensions.client.AffixCodexGui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.ianm1647.ancientreforging.screen.AncientReforgingScreen", remap = false)
public class AncientReforgingMixin {

    @Inject(method = "render", at = @At("TAIL"), remap = false)
    private void apothext$renderCodexTooltip(GuiGraphics gfx, int mouseX, int mouseY, float pt, CallbackInfo ci) {
        AbstractContainerScreen<?> self = (AbstractContainerScreen<?>)(Object)this;
        for (var child : self.children()) {
            if (child instanceof AffixCodexGui codex && codex.isOpen()) {
                codex.renderLateTooltip(gfx, mouseX, mouseY);
                break;
            }
        }
    }
}