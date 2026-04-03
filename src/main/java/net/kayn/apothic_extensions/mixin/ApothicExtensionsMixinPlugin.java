package net.kayn.apothic_extensions.mixin;

import net.minecraftforge.fml.ModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class ApothicExtensionsMixinPlugin implements IMixinConfigPlugin {

    private static final String ANCIENT_MIXIN = "net.kayn.apothic_extensions.mixin.compat.AncientReforgingMixin";
    private static final String ESOTERIC_MIXIN = "net.kayn.apothic_extensions.mixin.compat.EsotericReforgingMixin";

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.equals(ANCIENT_MIXIN))
            return ModList.get().isLoaded("ancientreforging");
        if (mixinClassName.equals(ESOTERIC_MIXIN))
            return ModList.get().isLoaded("esotericreforging");
        return true;
    }

    @Override public void onLoad(String mixinPackage) {}
    @Override public String getRefMapperConfig() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}