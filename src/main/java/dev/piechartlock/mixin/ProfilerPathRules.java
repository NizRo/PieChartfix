package dev.piechartlock;

import java.util.Locale;

/**
 * Checks whether the current profiler path is at, or below, one of the two
 * profiler branches that should not be navigable.
 */
public final class ProfilerPathRules {
    private ProfilerPathRules() {
    }

    public static boolean isLockedSubtree(String currentPath) {
        if (currentPath == null || currentPath.isBlank()) {
            return false;
        }

        // Profiler paths may be dotted or slash-separated. Split on all
        // punctuation so suffixes such as minecraft:piglin do not matter.
        String[] parts = currentPath.toLowerCase(Locale.ROOT).split("[^a-z0-9]+");
        for (int i = 0; i + 1 < parts.length; i++) {
            if ("tick".equals(parts[i])
                    && ("entities".equals(parts[i + 1])
                    || "blockentities".equals(parts[i + 1]))) {
                return true;
            }
        }
        return false;
    }
}
