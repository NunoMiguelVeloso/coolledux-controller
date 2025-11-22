/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.graphics.Color
 */
package com.jtlkj.sdktools;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

public class ColorUtils {
    public static List<String> getColorDataWithColorWithRGB444Transfer(int colorValue) {
        ArrayList<String> result = new ArrayList<String>();
        int red = ColorUtils.rgb444Transfer(Color.red((int)colorValue));
        int green = ColorUtils.rgb444Transfer(Color.green((int)colorValue));
        int blue = ColorUtils.rgb444Transfer(Color.blue((int)colorValue));
        result.add(Integer.toHexString(0) + Integer.toHexString(red));
        result.add(Integer.toHexString(green) + Integer.toHexString(blue));
        return result;
    }

    public static int rgb444Transfer(int value) {
        int result = 0;
        result = value >= 238 ? 15 : (value <= 30 ? 0 : (value - 30) / 15 + 1);
        return result;
    }

    public static List<String> getColorDataWithColor(int colorValue) {
        ArrayList<String> result = new ArrayList<String>();
        int red = Color.red((int)colorValue) / 16;
        int green = Color.green((int)colorValue) / 16;
        int blue = Color.blue((int)colorValue) / 16;
        result.add(Integer.toHexString(0) + Integer.toHexString(red));
        result.add(Integer.toHexString(green) + Integer.toHexString(blue));
        return result;
    }
}

