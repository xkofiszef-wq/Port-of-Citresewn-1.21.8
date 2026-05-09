package shcm.shsupercm.fabric.citresewn.mixin;

import net.minecraft.class_2960;
import net.minecraft.class_7654;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_7654.class)
public class ResourceFinderMixin {

    @Shadow @Final private String fileExtension;

    @Inject(method = "toResourcePath", cancellable = true, at =
    @At("HEAD"))
    private void citresewn$forceAbsoluteTextureIdentifier(class_2960 id, CallbackInfoReturnable<class_2960> cir) {
        if (id.method_12832().endsWith(".png") && this.fileExtension.equals(".png"))
            cir.setReturnValue(id);
    }
}
