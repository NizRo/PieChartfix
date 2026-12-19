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
     * Minecraft passes non-negative indices for number keys 1-9. The 0 key uses
     * a negative index to navigate to the parent, so preserve that behavior.
     */
    @Inject(method = "select", at = @At("HEAD"), cancellable = true)
    private void piechartlock$stopDeeperNavigation(int index, CallbackInfo ci) {
        if (index >= 0 && ProfilerPathRules.isLockedNode(this.currentPath)) {
            ci.cancel();
        }
    }
}
