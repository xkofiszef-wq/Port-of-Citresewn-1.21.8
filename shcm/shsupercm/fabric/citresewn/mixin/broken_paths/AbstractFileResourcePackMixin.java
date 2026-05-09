package shcm.shsupercm.fabric.citresewn.mixin.broken_paths;

import net.minecraft.class_151;
import net.minecraft.class_3255;
import net.minecraft.class_3262;
import net.minecraft.class_3264;
import net.minecraft.class_3270;
import net.minecraft.class_3272;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import shcm.shsupercm.fabric.citresewn.config.BrokenPaths;

/**
 * Adds a resourcepack compatibility error message when broken paths are enabled and are detected in a pack.
 * @see BrokenPaths
 * @see ResourcePackCompatibilityMixin
 */
@Mixin(class_3255.class)
public abstract class AbstractFileResourcePackMixin implements class_3262 {

    @SuppressWarnings({"unchecked"})
    @Inject(method = "parseMetadata(Lnet/minecraft/resource/metadata/ResourceMetadataReader;)Ljava/lang/Object;", cancellable = true, at = @At("RETURN"))
    public <T extends class_3272> void citresewn$brokenpaths$parseMetadata(class_3270<T> metaReader, CallbackInfoReturnable<T> cir) {
        if (cir.getReturnValue() != null) try {
            for (String namespace : method_14406(class_3264.field_14188)) {
                method_14408(class_3264.field_14188, namespace, "", (identifier, inputStreamInputSupplier) -> {
                });
            }
        } catch (class_151 e) {
            cir.setReturnValue((T) new class_3272(cir.getReturnValue()./*? >=1.20.4 {*/comp_1580()/*?} else {*//*getDescription()*//*?}*/, Integer.MAX_VALUE - 53/*? >=1.20.4 {*/, cir.getReturnValue().comp_1582()/*?}*/));
        } catch (Exception ignored) { }
    }
}
