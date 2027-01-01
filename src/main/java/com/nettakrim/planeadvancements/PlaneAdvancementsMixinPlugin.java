package com.nettakrim.planeadvancements;

import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;

public class PlaneAdvancementsMixinPlugin implements IMixinConfigPlugin {
    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.contains("Advancement")) {
            return switch (CompatMode.getCompatMode()) {
                case BETTER -> mixinClassName.startsWith("com.nettakrim.planeadvancements.mixin.Better");
                case PAGINATED -> mixinClassName.startsWith("com.nettakrim.planeadvancements.mixin.Paginated");
                default -> mixinClassName.startsWith("com.nettakrim.planeadvancements.mixin.Advancement");
            };
        }
        return true;
    }
}
