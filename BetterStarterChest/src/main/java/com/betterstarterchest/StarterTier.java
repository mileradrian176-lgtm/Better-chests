package com.betterstarterchest;

public enum StarterTier {
    NORMAL("Normal"),
    BETTER("Better"),
    BEST("Best");

    /** The tier picked on the Create World screen (used by the next new world). */
    public static StarterTier selected = NORMAL;

    public final String label;

    StarterTier(String label) {
        this.label = label;
    }

    public StarterTier next() {
        StarterTier[] all = values();
        return all[(ordinal() + 1) % all.length];
    }
}
