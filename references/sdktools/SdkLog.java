/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  androidx.annotation.NonNull
 */
package com.jtlkj.sdktools;

import android.util.Log;
import androidx.annotation.NonNull;

public class SdkLog {
    public static final int NONE = 0;
    public static final int VERBOSE = 10;
    public static final int DEBUG = 20;
    public static final int INFO = 30;
    public static final int WARN = 40;
    public static final int ERROR = 50;
    public static final int LOG_LEVEL = 50;
    private static boolean isDebug = true;
    static final String TAG = "common";
    private static final int MIN_STACK_OFFSET = 3;

    public static boolean isDebug() {
        return isDebug;
    }

    public static void setIsDebug(boolean debug) {
        isDebug = debug;
    }

    public static void v(@NonNull String tag, String log) {
        if (isDebug) {
            Log.v((String)SdkLog.printTrack(1), (String)(log + " | " + tag));
        }
    }

    public static void v(@NonNull String tag, String log, Throwable t) {
        if (isDebug) {
            Log.v((String)SdkLog.printTrack(1), (String)(log + " | " + tag), (Throwable)t);
        }
    }

    public static void d(@NonNull String tag, String log) {
        if (isDebug) {
            Log.d((String)SdkLog.printTrack(1), (String)(log + " | " + tag));
        }
    }

    public static void d(@NonNull String tag, String log, Throwable t) {
        if (isDebug) {
            Log.d((String)SdkLog.printTrack(1), (String)(log + " | " + tag), (Throwable)t);
        }
    }

    public static void i(@NonNull String tag, Throwable e) {
        if (isDebug) {
            Log.i((String)SdkLog.printTrack(1), (String)((e != null ? e.getMessage() : "Throwable object is null object") + " | " + tag));
        }
    }

    public static void i(@NonNull String tag, String log) {
        if (isDebug) {
            Log.i((String)SdkLog.printTrack(1), (String)(log + " | " + tag));
        }
    }

    public static void i(@NonNull String tag, String log, Throwable t) {
        if (isDebug) {
            Log.i((String)SdkLog.printTrack(1), (String)(log + " | " + tag), (Throwable)t);
        }
    }

    public static void w(@NonNull String tag, String log) {
        if (isDebug) {
            Log.w((String)SdkLog.printTrack(1), (String)(log + " | " + tag));
        }
    }

    public static void w(@NonNull String tag, String log, Throwable t) {
        if (isDebug) {
            Log.w((String)SdkLog.printTrack(1), (String)(log + " | " + tag), (Throwable)t);
        }
    }

    public static void e(@NonNull String tag, String log) {
        if (isDebug) {
            Log.e((String)SdkLog.printTrack(1), (String)(log + " | " + tag));
        }
    }

    public static void e(@NonNull String tag, String log, Throwable t) {
        if (isDebug) {
            Log.e((String)SdkLog.printTrack(1), (String)(log + " | " + tag), (Throwable)t);
        }
    }

    @NonNull
    private static String printTrack(int methodCount) {
        StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        int stackOffset = SdkLog.getStackOffset(trace);
        if (methodCount + stackOffset > trace.length) {
            methodCount = trace.length - stackOffset - 1;
        }
        StringBuilder builder = new StringBuilder();
        String level = "";
        for (int i = methodCount; i > 0; --i) {
            int stackIndex = i + stackOffset;
            if (stackIndex >= trace.length) continue;
            builder.append(level).append("(").append(trace[stackIndex].getFileName()).append(":").append(trace[stackIndex].getLineNumber()).append(")").append(Thread.currentThread().getName());
            level = level + "   ";
        }
        if (builder.length() == 0) {
            builder.append("Unknow Log Message");
        }
        return builder.toString();
    }

    private static int getStackOffset(StackTraceElement[] trace) {
        for (int i = 3; i < trace.length; ++i) {
            StackTraceElement e = trace[i];
            String name = e.getClassName();
            if (name.equals(SdkLog.class.getName())) continue;
            return --i;
        }
        return -1;
    }
}

