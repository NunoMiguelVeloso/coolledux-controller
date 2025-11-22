
package com.jtkj.led1248.crash;

import android.content.Context;

import java.util.Properties;

public interface APPOnCrashListener {

    /**
     * 当系统Crash的时候处理方法，�?��弹出友好提示�?
     *
     * @param context
     */
    void onCrashDialog(Context context);

    /**
     * 处理收集错误信息，一般发送于服务�?
     *
     * @param crashReport 收集错误信息
     */
    void onCrashPost(Properties crashReport);
}
