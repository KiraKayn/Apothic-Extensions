package net.kayn.apothic_extensions.client;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

import java.util.Map;
import java.util.WeakHashMap;

public final class CodexScreenStore {
    private static final Map<AbstractContainerScreen<?>, AffixCodexGui> MAP = new WeakHashMap<>();

    private CodexScreenStore() {}

    public static void put(AbstractContainerScreen<?> screen, AffixCodexGui codex) {
        MAP.put(screen, codex);
    }

    public static AffixCodexGui get(AbstractContainerScreen<?> screen) {
        return MAP.get(screen);
    }
}