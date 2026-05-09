package shcm.shsupercm.fabric.citresewn.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import shcm.shsupercm.fabric.citresewn.cit.ActiveCITs;

import java.util.Map;
import net.minecraft.class_1088;
import net.minecraft.class_310;
import net.minecraft.class_324;
import net.minecraft.class_3300;
import net.minecraft.class_3695;

/**
 * Initializes the (re)loading of active cits in the resource manager.
 * @see ActiveCITs
 */
@Mixin(class_1088.class)
public class ModelLoaderMixin {
    /**
     * @see ActiveCITs#load(class_3300, class_3695)
     */
    @Inject(method = "<init>", at =
    @At(value = "INVOKE", ordinal = 0, target = "Lnet/minecraft/util/profiler/Profiler;push(Ljava/lang/String;)V"))
    private void citresewn$loadCITs(class_324 blockColors, class_3695 profiler, Map jsonUnbakedModels, Map blockStates, CallbackInfo ci) {
        profiler.method_15396("citresewn:reloading_cits");
        ActiveCITs.load(class_310.method_1551().method_1478(), profiler);
        profiler.method_15407();
    }
}
