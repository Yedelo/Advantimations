package at.yedel.advantimations.mixin;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;



public class AdvantimationsMixinPlugin implements IMixinConfigPlugin {
    private static final String[] disabledMixins;

    static {
        disabledMixins = System.getProperty("advantimations.disable").split(",");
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
}
