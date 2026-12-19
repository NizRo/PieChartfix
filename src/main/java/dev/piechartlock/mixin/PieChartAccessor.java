package dev.piechartlock.mixin;

import net.minecraft.client.gui.hud.debug.chart.PieChart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PieChart.class)
public interface PieChartAccessor {
    @Accessor("currentPath")
    String piechartlock$getCurrentPath();
}
