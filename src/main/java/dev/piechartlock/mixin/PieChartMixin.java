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
     * Pie Chart key 0 returns to the parent node. All other numeric selections
     * are cancelled only while the current node is one of the two target nodes.
     */
    @Inject(method = "select", at = @At("HEAD"), cancellable = true)
    private void piechartlock$stopDeeperNavigation(int index, CallbackInfo ci) {
        if (index != 0 && ProfilerPathRules.isLockedNode(this.currentPath)) {
            ci.cancel();
        }
    }
}
