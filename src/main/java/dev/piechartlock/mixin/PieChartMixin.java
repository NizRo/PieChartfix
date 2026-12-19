package dev.piechartlock.mixin;

import dev.piechartlock.ProfilerPathRules;
import net.minecraft.client.gui.hud.debug.chart.PieChart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PieChart.class)
public abstract class PieChartMixin {

    @Shadow
    private String currentPath;

    @Inject(
        method = "select",
        at = @At("HEAD"),
        cancellable = true
    )
    private void piechartlock$blockLockedBranches(
            int index,
            CallbackInfo ci
    ) {
        // 0 is reserved for returning to the parent category.
        // Only block positive indexes in the protected branches.
        if (index > 0 && ProfilerPathRules.isLockedSubtree(this.currentPath)) {
            ci.cancel();
        }
    }
}
