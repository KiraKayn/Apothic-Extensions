package net.kayn.apothic_extensions;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public class ApothicExtensionsConfig {

    public static ModConfigSpec.IntValue CODEX_BUTTON_X;
    public static ModConfigSpec.IntValue CODEX_BUTTON_Y;

    public static final ModConfigSpec CONFIG;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.push("codex_button");
        CODEX_BUTTON_X = builder.defineInRange("x_offset", 158, 0, 500);
        CODEX_BUTTON_Y = builder.defineInRange("y_offset", 8, 0, 500);
        builder.pop();
        CONFIG = builder.build();
    }

    public static void register(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, CONFIG);
    }
}
