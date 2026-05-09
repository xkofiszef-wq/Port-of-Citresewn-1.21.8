package shcm.shsupercm.fabric.citresewn.mixin;

import net.minecraft.class_2960;
import net.minecraft.class_4724;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(class_4724.class_7774.class)
public abstract class AtlasPreparationMixin {

    @ModifyVariable(method = "getSprite", argsOnly = true, at = @At("HEAD"))
    private class_2960 citresewn$unwrapTexturePaths(class_2960 id) {
        if (id.method_12832().endsWith(".png")) {
            id = id.method_45134(path -> path.substring(0, path.length() - 4));

            if (id.method_12832().startsWith("textures/"))
                id = id.method_45134(path -> path.substring(9));
        }
        return id;
    }
}
