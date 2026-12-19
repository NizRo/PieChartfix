package dev.piechartlock.mixin;

import dev.piechartlock.ProfilerPathRules;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.debug.chart.PieChart;
import net.minecraft.client.input.KeyInput;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Input-level fallback: stop number-row and numpad 1-5 before Keyboard can
 * forward them to the profiler chart while one of the locked branches is open.
 */
@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
    @Shadow
    @Final
    private MinecraftClient client;

    @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
    private void piechartlock$blockNumberKeysInLockedBranches(
            long window, int action, KeyInput input, CallbackInfo ci
    ) {
        if (action == GLFW.GLFW_RELEASE || !this.client.options.debugProfilerEnabled) {
            return;
        }

        int key = input.key();
        boolean numberOneToFive = (key >= GLFW.GLFW_KEY_1 && key <= GLFW.GLFW_KEY_5)
                || (key >= GLFW.GLFW_KEY_KP_1 && key <= GLFW.GLFW_KEY_KP_5);
        if (!numberOneToFive) {
            return;
        }

        PieChart pieChart = this.client.getDebugHud().getPieChart();
        String currentPath = ((PieChartAccessor) pieChart).piechartlock$getCurrentPath();
        if (ProfilerPathRules.isLockedSubtree(currentPath)) {
            ci.cancel();
        }
    }
}
