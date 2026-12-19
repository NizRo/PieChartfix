package dev.piechartlock;

import java.util.Locale;

/**
 * Matches the two profiler nodes where deeper Pie Chart navigation should stop.
 * Minecraft profiler paths commonly use dots; slashes are accepted as well.
 */
public final class ProfilerPathRules {
    private ProfilerPathRules() {
    }

    public static boolean isLockedNode(String currentPath) {
        if (currentPath == null || currentPath.isBlank()) {
            return false;
        }

        String normalized = currentPath
                .toLowerCase(Locale.ROOT)
                .replace('\\', '/')
                .replace('.', '/');

        while (normalized.contains("//")) {
            normalized = normalized.replace("//", "/");
        }

        return normalized.equals("root/tick/blockentities")
                || normalized.equals("tick/blockentities")
                || normalized.equals("root/tick/entities")
                || normalized.equals("tick/entities");
    }
}
