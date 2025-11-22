package com.jtkj.led1248;

import com.jtkj.led1248.base.NoticeToast;
import com.jtkj.led1248.device.DeviceManager;
import com.jtkj.library.commom.logger.CLog;
import com.jtkj.library.fastble.BleManager;
import com.jtkj.library.infrastructure.base.BaseApplication;


public class CoolLED extends BaseApplication {

    private static final String TAG = CoolLED.class.getSimpleName();

    @Override
    public void onCreate() {
        super.onCreate();
        CLog.setIsDebug(BuildConfig.DEBUG);
        BleManager.getInstance().init(this);
        DeviceManager.getInstance();
    }

    public static void reportError(String error) {

    }

    public static void reportError(Throwable e) {

    }

    public static void toast(String message) {
        NoticeToast.showCustomToast(CoolLED.getInstance(), message);
    }

    public static void toast(int message) {
        NoticeToast.showCustomToast(CoolLED.getInstance(), message);
    }

    public static void toastSafe(final String message) {
        if (isRunInMainThread()) {
            toast(message);
        } else {
            post(new Runnable() {
                @Override
                public void run() {
                    toast(message);
                }
            });
        }
    }

    public static void toastSafe(final int message) {
        if (isRunInMainThread()) {
            toast(message);
        } else {
            post(new Runnable() {
                @Override
                public void run() {
                    toast(message);
                }
            });
        }
    }
}