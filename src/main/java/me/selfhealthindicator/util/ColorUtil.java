package me.selfhealthindicator.util;

import net.minecraft.util.Formatting;

public class ColorUtil {
    public static Formatting getColor(float hp) {
        if (hp <= 5.0f) {
            return Formatting.RED;
        }
        if (hp <= 10.0f) {
            return Formatting.GOLD;
        }
        if (hp <= 15.0f) {
            return Formatting.YELLOW;
        }
        if (hp <= 20.0f) {
            return Formatting.GREEN;
        }
        return Formatting.DARK_GREEN;
    }
}
