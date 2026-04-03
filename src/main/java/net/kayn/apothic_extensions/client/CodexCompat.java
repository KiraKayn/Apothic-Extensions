package net.kayn.apothic_extensions.client;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraftforge.fml.ModList;

public final class CodexCompat {
    private CodexCompat() {}

    public static boolean shouldAttach(AbstractContainerScreen<?> screen) {
        String cn = screen.getClass().getName();

        return cn.equals("dev.shadowsoffire.apotheosis.adventure.affix.reforging.ReforgingScreen")
                || (ModList.get().isLoaded("ancientreforging")
                && cn.equals("com.ianm1647.ancientreforging.screen.AncientReforgingScreen"))
                || (ModList.get().isLoaded("esotericreforging")
                && cn.equals("com.mira.esotericreforging.screen.EsotericReforgingScreen"));
    }
}