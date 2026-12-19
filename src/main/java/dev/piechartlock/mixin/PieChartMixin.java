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

    /**
     * Final guard inside the chart itself. Positive indexes select entries;
     * the negative index used by vanilla for "go to parent" is left untouched.
     */
    @Inject(method = "select", at = @At("HEAD"), cancellable = true)
    private void piechartlock$blockLockedBranches(int index, CallbackInfo ci) {
        if (index >= 0 && ProfilerPathRules.isLockedSubtree(this.currentPath)) {
            ci.cancel();
        }
    }
}
