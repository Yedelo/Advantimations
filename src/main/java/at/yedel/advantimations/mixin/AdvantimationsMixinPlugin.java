package at.yedel.advantimations.mixin;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;



public class AdvantimationsMixinPlugin implements IMixinConfigPlugin {
    private static String[] disabledMixins = {};

    static {
        String disabledMixinsProperty = System.getProperty("advantimations.disable");
        if (disabledMixinsProperty != null) {
            disabledMixins = disabledMixinsProperty.split(",");
        }
    }

    private final Logger LOGGER = LogManager.getLogger();

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        for (String disabledMixin : disabledMixins) {
            if (mixinClassName.contains(disabledMixin)) {
                LOGGER.warn("Skipping {} on system property", disabledMixin);
                return false;
            }
        }
        return true;
    }

    @Override public void onLoad(String mixinPackage) {}
    @Override public String getRefMapperConfig() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public List<String> getMixins() { return null; }
}
