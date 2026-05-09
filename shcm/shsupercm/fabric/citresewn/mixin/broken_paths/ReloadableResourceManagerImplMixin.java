package shcm.shsupercm.fabric.citresewn.mixin.broken_paths;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import shcm.shsupercm.fabric.citresewn.CITResewn;
import shcm.shsupercm.fabric.citresewn.config.BrokenPaths;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.class_3262;
import net.minecraft.class_3264;
import net.minecraft.class_3304;
import net.minecraft.class_3902;
import net.minecraft.class_4011;

import static shcm.shsupercm.fabric.citresewn.config.BrokenPaths.processingBrokenPaths;

/**
 * Starts/Stops broken paths logic.
 * @see BrokenPaths
 * @see IdentifierMixin
 */
@Mixin(class_3304.class)
public class ReloadableResourceManagerImplMixin {
    @Shadow @Final private class_3264 type;

    @Inject(method = "reload", at = @At("RETURN"))
    public void citresewn$brokenpaths$onReload(Executor prepareExecutor, Executor applyExecutor, CompletableFuture<class_3902> initialStage, List<class_3262> packs, CallbackInfoReturnable<class_4011> cir) {
        if (processingBrokenPaths = this.type == class_3264.field_14188) {
            CITResewn.LOG.error("[citresewn] Caution! Broken paths is enabled!");
            cir.getReturnValue().method_18364().thenRun(() -> processingBrokenPaths = false);
        }
    }
}
