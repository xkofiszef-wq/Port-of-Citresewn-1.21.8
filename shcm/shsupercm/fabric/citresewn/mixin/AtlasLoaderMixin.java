package shcm.shsupercm.fabric.citresewn.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import shcm.shsupercm.fabric.citresewn.pack.PackParser;

import java.util.List;
import java.util.Map;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_7654;
import net.minecraft.class_7947;
import net.minecraft.class_7948;
import net.minecraft.class_7951;

@Mixin(class_7947.class)
public class AtlasLoaderMixin {
    @Shadow @Final private List<class_7948> sources;

    @Inject(method = "of", at = @At("RETURN"), cancellable = true)
    private static void citresewn$atlasSource(class_3300 resourceManager, class_2960 id, CallbackInfoReturnable<class_7947> cir) {
        if (id.method_12832().equals("blocks") && id.method_12836().equals("minecraft")) {
            ((AtlasLoaderMixin) (Object) cir.getReturnValue()).sources.add(new class_7948() {
                @Override
                public void method_47673(class_3300 resourceManager, class_7949 regions) {
                    for (String root : PackParser.ROOTS) {
                        class_7654 resourceFinder = new class_7654(root + "/cit", ".png");
                        for (Map.Entry<class_2960, class_3298> entry : resourceFinder.method_45113(resourceManager).entrySet())
                            regions.method_47674(resourceFinder.method_45115(entry.getKey()).method_45138(root + "/cit/"), entry.getValue());
                    }
                }

                @Override
                public class_7951 method_47672() {
                    return null;
                }
            });
        }
    }
}
