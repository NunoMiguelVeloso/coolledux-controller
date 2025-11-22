package com.jtkj.led1248.device;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;

import com.jtkj.led1248.BuildConfig;
import com.jtkj.led1248.CoolLED;
import com.jtkj.library.commom.logger.CLog;
import com.jtkj.library.fastble.BleManager;
import com.jtkj.library.fastble.callback.BleGattCallback;
import com.jtkj.library.fastble.callback.BleMtuChangedCallback;
import com.jtkj.library.fastble.callback.BleNotifyCallback;
import com.jtkj.library.fastble.callback.BleScanCallback;
import com.jtkj.library.fastble.callback.BleWriteCallback;
import com.jtkj.library.fastble.data.BleDevice;
import com.jtkj.library.fastble.exception.BleException;
import com.jtkj.library.fastble.scan.BleScanRuleConfig;
import com.jtkj.library.infrastructure.eventbus.EventAgent;
import com.jtlkj.sdktools.BaseUtils;
import com.jtlkj.sdktools.Jotus;
import com.jtlkj.sdktools.SendDataUtils;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class DeviceManager {
    private static final String TAG = DeviceManager.class.getSimpleName();

    public static final String CONNECTED_DEVICE_INFO = "CONNECTED_DEVICE_INFO";
    private static final String UUID_CHARACTER = "0000fff1-0000-1000-8000-00805f9b34fb";
    public static final String UUID_SERVICE = "0000fff0-0000-1000-8000-00805f9b34fb";
    private static final int BLE_MTU_MAX_SIZE = 247; // 最大MTU大小
    private static final int BLE_MTU_MIN_SIZE = 23; // 最小MTU大小
    //虽然设置的MTU大小为247，但是为了兼容性，写特征值的分包大小不要大于180
    private static final int BLE_WRITE_CHAR_MAX_SIZE = 180;// 分包写特征值最大值
    private static final int BLE_WRITE_CHAR_MIN_SIZE = 20; // 分包写特征值最小值

    public static final String Cool_LED_UX = "CoolLEDUX";


    /***
     * 单色
     */
    public static final int COOL_LED_SINGLE = 0;
    /***
     * 七彩
     */
    public static final int COOL_LED_SEVEN = 1;
    /***
     * 全彩
     */
    public static final int COOL_LED_COLORFUL = 2;
    public static final String COOL_LED_DEVICE_TYPE_KEY = "COOL_LED_DEVICE_TYPE_KEY";
    public static int COOL_LED_DEVICE_COLOR_TYPE = COOL_LED_SEVEN;

    public static final String DEVICE_COLUMN_KEY = "DEVICE_COLUMN_KEY";
    public static final String DEVICE_NAME_KEY = "DEVICE_NAME_KEY";
    public static final String DEVICE_ROW_KEY = "DEVICE_ROW_KEY";
    public static final String LOCAL_MIC_KEY = "LOCAL_MIC_SUPPORTED_KEY";
    public static final String COOLEDU_LOCAL_MIC_KEY = "COOLEDU_LOCAL_MIC_SUPPORTED_KEY";

    public static int DEVICE_COLUMN = 64;
    public static int DEVICE_ROW = 16;

    public static String DEVICE_NAME;

    private int DeviceVersion = 4;
    private int CoolleduLocalOTAVersion = 4;
    private boolean isCoolleduHardwareNeedForceUpgrade = false;

    public static int CoolleduxRemoteOTAVersion = -1;
    public static int CoolleduxLocalOTAVersion = -1;
    public static boolean isCoolleduxHardwareNeedForceUpgrade = false;
    public static boolean isCoolleduxHardwareUpdateSupported = false;
    public static String Coolledux_REMOTE_OTA_FILE_NAME = "";
    public static String Coolledux_REMOTE_OTA_FILE_URL = "";

    public static boolean isMusic = false;
    private boolean isExit = false;

    private static final int MSG_SEND_MESSAGE = 1000;
    public static final int MSG_CHECK_RESPONSE = 1001;
    private static final int RETRY_FOR_SEND_COOLDEDX_DEVICE_DATA = 1002;
    private static final int RETRY_FOR_START_SEND_PROGRAM = 1003;
    private static final int RETRY_FOR_SEND_PROGRAM = 1004;
    private static final int RETRY_FOR_START_SEND_OTA = 1005;
    private static final int RETRY_FOR_SEND_OTA = 1006;

    private final static int MESSAGE_SEND_OVERTIME = 1000;
    private final static int BLE_OPERATION_INTERNAL = 1000;
    private static final int RESEND_DELAY_TIME = 1000;

    private static final int MAX_RETRY_TIMES_FOR_PACKAGE = 3;
    private static final int MAX_RETRY_TIMES_FOR_ALL = 3;
    private int mMaxRetryTimesForPackage = MAX_RETRY_TIMES_FOR_PACKAGE;
    private int mMaxRetryTimesForAll = MAX_RETRY_TIMES_FOR_ALL;
    private int mSendIndex = 0;
    private boolean isMessageSuccess = false;
    private int mDeviceIndex = 0;

    int mSetBleNotifyTimes = 0;
    public static final int MAX_TIMES_TO_SET_BLE_NOTIFY = 3;

    private DeviceHandler mHandler = new DeviceHandler(this);

    private BlockingQueue<List<String>> mDataStrings = new LinkedBlockingQueue<>();

    public static final String CONNECT_SUCCESS_ADDRESS_KEY = "DeviceManager_CONNECT_SUCCESS_ADDRESS_KEY";
    public static final String DEVICE_PASSWORD_FOR = "DeviceManager_DEVICE_PASSWORD_FOR_>>>";
    public static final String IS_COOLLEDX_EXCEPT_1632_PASSWORD_ENABLE = "DeviceManager_IS_COOLLEDX_EXCEPT_1632_PASSWORD_ENABLE";

    private Map<String, BleDevice> mBleDeviceMap = new HashMap<>();
    private Map<String, Boolean> mSendDataEnableMap = new HashMap<>();
    private Map<String, Boolean> mConnectSuccessMap = new HashMap<>();
    private Map<String, Boolean> mVerifyPasswordMap = new HashMap<>();
    private Map<String, Long> mDeviceConnectTimeMap = new HashMap<>();

    public String mDeviceInfo;

    private BleDevice mDeviceCheckOrSetPassword;
    private static final int MAC_TIMES_TO_CHECK_PASSWORD = 3;
    private String mPasswordToCheck;
    private int mCheckPasswordTimes = 0;
    private int mCheckPasswordKind;

    private String mPasswordToSet;

    public static boolean isMirror = false;
    public static boolean isSwitchOnOff = true;
    public static int mBrightNess = 0;
    public static boolean isLocalMicSupported = false;
    public static boolean isLocalMicOnOff = false;

    public static int mDriveState = -1;

    public static int mRotate;
    public static boolean isShowDeviceId = false;
    public static boolean isRemoteEnable = false;
    public static boolean isRemoteNoiseEnable = false;

    public static volatile DeviceManager mInstance;

    public static DeviceManager getInstance() {
        if (null == mInstance) {
            synchronized (DeviceManager.class) {
                if (null == mInstance) {
                    mInstance = new DeviceManager();
                }
            }
        }
        return mInstance;
    }

    public DeviceManager() {
        init();
    }

    public void init() {
        CLog.i(TAG, "init");
        initBleManager();
    }

    public boolean isDeviceCoolleduHardwareNeedUpgrade() {
        return (CoolleduLocalOTAVersion > DeviceVersion);
    }

    public boolean isDeviceCoooleduNeedHardwareForceUpgrade() {
        return (isCoolleduHardwareNeedForceUpgrade || (DeviceVersion == 0));
    }

    public boolean isDeviceCoolleduxNeedHardwareUpgrade() {
        return (CoolleduxRemoteOTAVersion > CoolleduxLocalOTAVersion) && isCoolleduxHardwareUpdateSupported;
    }

    public boolean isDeviceCoolleduxHardwareUpgradeSupported() {
        return isCoolleduxHardwareUpdateSupported;
    }

    public boolean isDeviceCoooleduxNeedHardwareForceUpgrade() {
        return (isCoolleduxHardwareNeedForceUpgrade || (CoolleduxRemoteOTAVersion == 0));
    }

    public void clearCoolLEDUXOtaLocaInfo() {
        CoolleduxRemoteOTAVersion = -1;
        CoolleduxLocalOTAVersion = -1;
        isCoolleduxHardwareNeedForceUpgrade = false;
        isCoolleduxHardwareUpdateSupported = false;
        Coolledux_REMOTE_OTA_FILE_NAME = "";
        Coolledux_REMOTE_OTA_FILE_URL = "";
    }

    private void initBleManager() {
        BleManager.getInstance()
                .enableLog(BuildConfig.DEBUG)
                .setReConnectCount(5, 1000)
                .setConnectOverTime(5000)
                .setOperateTimeout(5000);
        UUID[] serviceUUIDs = new UUID[1];
        serviceUUIDs[0] = UUID.fromString(UUID_SERVICE);
        String[] names = new String[1];
        names[0] = Cool_LED_UX;

        BleScanRuleConfig scanRuleConfig = new BleScanRuleConfig.Builder()
                .setServiceUuids(serviceUUIDs)       // 只扫描指定的服务的设备，可选
                .setDeviceName(false, names)   // 只扫描指定广播名的设备，可选
                .setAutoConnect(false)               // 连接时的autoConnect参数，可选，默认false
                .setScanTimeOut(3000)                // 扫描超时时间，可选，默认10秒
                .build();
        BleManager.getInstance().initScanRule(scanRuleConfig);
    }

    public void release() {
        CLog.i(TAG, "release");
        exitToClearData();
        mHandler.removeCallbacksAndMessages(null);
        mInstance = null;
        BleManager.getInstance().destroy();
    }

    private void exitToClearData() {
        isExit = true;
        mConnectSuccessMap.clear();
        mSendDataEnableMap.clear();
        mBleDeviceMap.clear();
        mDataStrings.clear();
    }

    private static class DeviceHandler extends Handler {
        WeakReference<DeviceManager> mService;

        public DeviceHandler(DeviceManager service) {
            super(Looper.myLooper());
            mService = new WeakReference<>(service);
        }

        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            DeviceManager deviceManager = mService.get();
            if (null != deviceManager) {
                deviceManager.processMessage(msg);
            }
        }
    }

    private void getDeviceInfo(BleDevice device) {
        String deviceName;
        deviceName = device.getDevice().getName();
        DEVICE_NAME = deviceName;
        if (!TextUtils.isEmpty(deviceName)) {
            CLog.i(TAG, "getDeviceInfo>>>deviceName>>>" + deviceName);
            CoolLED.getInstance().savePreference(DEVICE_NAME_KEY, DEVICE_NAME);
            if (deviceName.equalsIgnoreCase(DeviceManager.Cool_LED_UX)) {
                clearCoolLEDUXOtaLocaInfo();
                COOL_LED_DEVICE_COLOR_TYPE = COOL_LED_COLORFUL;
                DEVICE_ROW = getDeviceRow(device);
                DEVICE_COLUMN = getDeviceColumn(device);
                Jotus.getInstance().setDeviceColumn(DEVICE_COLUMN);
                Jotus.getInstance().setDeviceRow(DEVICE_COLUMN);
            }
        }
    }

    private void setDeviceEnableToSendData(int index) {
        if (mBleDeviceMap.size() > 0 && index < mBleDeviceMap.size()) {
            List<String> addresses = new ArrayList<>();
            for (Map.Entry<String, BleDevice> entry : mBleDeviceMap.entrySet()) {
                addresses.add(entry.getKey());
            }

            for (int i = 0; i < mBleDeviceMap.size(); i++) {
                if (i == index) {
                    mSendDataEnableMap.put(addresses.get(i), true);
                } else {
                    mSendDataEnableMap.put(addresses.get(i), false);
                }
            }
        }
    }

    private void checkMultiDevice(boolean isMultiDeviceFlag) {
        CLog.i(TAG, "checkMultiDevice>>>isMultiDeviceFlag>>>" + isMultiDeviceFlag);
        isMultiDevice = isMultiDeviceFlag;
        List<DeviceManager.BleDeviceItem> bleDeviceItems = getBleDeviceItems();
        mSendDataEnableMap.clear();
        mBleDeviceMap.clear();
        if (isMultiDevice) {
            for (DeviceManager.BleDeviceItem item : bleDeviceItems) {
                boolean isSendEnable = getDeviceSendEnable(item.deviceMac);
                CLog.i(TAG, "checkMultiDevice>>>isSendEnable>>>" + isSendEnable + ">>>deviceMac>>>" + item.deviceMac);
                if (isSendEnable) {
                    mSendDataEnableMap.put(item.deviceMac, true);
                    mBleDeviceMap.put(item.deviceMac, item.bleDevice);
                } else {
                }
            }
        } else {
            for (DeviceManager.BleDeviceItem item : bleDeviceItems) {
                mSendDataEnableMap.put(item.deviceMac, true);
                mBleDeviceMap.put(item.deviceMac, item.bleDevice);
            }
        }
    }

    private Map<String, Boolean> mChooseMultDeviceMap = new HashMap<>();
    boolean isMultiDevice = false;
    List<DeviceManager.BleDeviceItem> mBleDeviceItems;

    public synchronized List<DeviceManager.BleDeviceItem> getBleDeviceItems() {
        List<DeviceManager.BleDeviceItem> connectedDevices = new ArrayList<>();
        if (null != mBleDeviceItems && mBleDeviceItems.size() > 0) {
            for (DeviceManager.BleDeviceItem item : mBleDeviceItems) {
                if (isDeviceConnected(item.bleDevice)) {
                    connectedDevices.add(item);
                }
            }
        }
        return connectedDevices;
    }

    public int getConnectedDeviceNumber() {
        List<DeviceManager.BleDeviceItem> bleDeviceItems = getBleDeviceItems();
        return bleDeviceItems.size();
    }

    public void setBleDeviceItems(List<DeviceManager.BleDeviceItem> bleDeviceItems) {
        mBleDeviceItems = new ArrayList<>();
        mBleDeviceItems.addAll(bleDeviceItems);
    }

    public int getSendEnableDeviceCount() {
        List<DeviceManager.BleDeviceItem> bleDeviceItems = new ArrayList<>();
        if (null != mBleDeviceItems && mBleDeviceItems.size() > 0) {
            for (DeviceManager.BleDeviceItem item : mBleDeviceItems) {
                if (isDeviceConnected(item.bleDevice)) {
                    bleDeviceItems.add(item);
                }
            }
        }
        return bleDeviceItems.size();
    }

    private void setAllDeviceEnableToSendData() {
        List<DeviceManager.BleDeviceItem> bleDeviceItems = getBleDeviceItems();
        mSendDataEnableMap.clear();
        mBleDeviceMap.clear();
        for (DeviceManager.BleDeviceItem item : bleDeviceItems) {
            mSendDataEnableMap.put(item.deviceMac, true);
            mBleDeviceMap.put(item.deviceMac, item.bleDevice);
        }
    }

    private void setOnlyTheDeviceForCheckOrSetPasswordCanSendData(BleDevice device) {
        for (Map.Entry<String, Boolean> entry : mSendDataEnableMap.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(device.getMac())) {
                mSendDataEnableMap.put(entry.getKey(), true);
            } else {
                mSendDataEnableMap.put(entry.getKey(), false);
            }
        }
    }

    public int getDeviceSendEnableNumber() {
        int count = 0;
        List<DeviceManager.BleDeviceItem> bleDeviceItems = getBleDeviceItems();
        if (null != bleDeviceItems && bleDeviceItems.size() > 0) {
            for (DeviceManager.BleDeviceItem item : bleDeviceItems) {
                if (getDeviceSendEnable(item.deviceMac)) {
                    count++;
                }
            }
        }
        return count;
    }

    public boolean getDeviceSendEnable(String macAddress) {
        if (mChooseMultDeviceMap.containsKey(macAddress)) {

        } else {
            mChooseMultDeviceMap.put(macAddress, true);
        }
        return mChooseMultDeviceMap.get(macAddress);
    }

    public void setDeviceSendEnable(String macAddress, boolean isSend, DeviceManager.BleDeviceItem bleDeviceItem) {
        mChooseMultDeviceMap.put(macAddress, isSend);
    }

    public boolean isDeviceConnectedSuccess() {
        List<DeviceManager.BleDeviceItem> bleDeviceItems = getBleDeviceItems();
        if (null != bleDeviceItems && bleDeviceItems.size() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isDeviceConnected(BleDevice bleDevice) {
        return BleManager.getInstance().isConnected(bleDevice);
    }

    public boolean isDeviceConnectedAndPasswordVerifySuccess(BleDevice bleDevice) {
        if (isDeviceConnected(bleDevice)) {
            if (mVerifyPasswordMap.containsKey(bleDevice.getMac()) && mVerifyPasswordMap.get(bleDevice.getMac())) {
                return true;
            }
        }
        return false;
    }

    public boolean isDevicePasswordDefault(BleDevice bleDevice) {
        String password = CoolLED.getInstance().readString(DEVICE_PASSWORD_FOR + bleDevice.getMac(), "000000");
        return password.equalsIgnoreCase("000000");
    }

    public boolean isDevicePasswordVerifySuccess(BleDevice bleDevice) {
        if (mVerifyPasswordMap.containsKey(bleDevice.getMac()) && mVerifyPasswordMap.get(bleDevice.getMac())) {
            return true;
        }
        return false;
    }

    public void disConnectDevice(BleDevice bleDevice) {
        CLog.i(TAG, "disConnectDevice bleDevice: " + bleDevice.toString());
        if (BleManager.getInstance().isConnected(bleDevice)) {
            BleManager.getInstance().disconnect(bleDevice);
        }

        deleteDeviceDisconnectOrConnectFailure(bleDevice);
    }

    private void deleteDeviceDisconnectOrConnectFailure(BleDevice bleDevice) {
        if (mBleDeviceMap.containsKey(bleDevice.getMac())) {
            mBleDeviceMap.remove(bleDevice.getMac());
        }
        if (mSendDataEnableMap.containsKey(bleDevice.getMac())) {
            mSendDataEnableMap.remove(bleDevice.getMac());
        }
        if (mVerifyPasswordMap.containsKey(bleDevice.getMac())) {
            mVerifyPasswordMap.remove(bleDevice.getMac());
        }

        long currentTime = System.currentTimeMillis();
        mDeviceConnectTimeMap.put(bleDevice.getMac(), currentTime);

    }

    private void saveDeviceConnectSuccess(BleDevice bleDevice) {
        mBleDeviceMap.put(bleDevice.getMac(), bleDevice);
        mSendDataEnableMap.put(bleDevice.getMac(), true);
        if (mDeviceConnectTimeMap.containsKey(bleDevice.getMac())) {
            mDeviceConnectTimeMap.remove(bleDevice.getMac());
        }

        long currentTime = System.currentTimeMillis();
        mDeviceConnectTimeMap.put(bleDevice.getMac(), currentTime);

    }

    /***
     * 设备断开之后不能马上进行连接 如果间隔大于1秒可以直接连接 否则要延迟1秒
     * @param bleDevice
     */
    public synchronized void connectDevice(final BleDevice bleDevice) {
        long lastConnectTime = 0;
        if (mDeviceConnectTimeMap.containsKey(bleDevice.getMac())) {
            lastConnectTime = mDeviceConnectTimeMap.get(bleDevice.getMac());
        }

        long currentTime = System.currentTimeMillis();
        if ((currentTime - lastConnectTime) >= BLE_OPERATION_INTERNAL) {
            CLog.i(TAG, "onStartConnect>>" + "1");
            CoolLED.getInstance().getExecutorService().submit(new Runnable() {
                @Override
                public void run() {
                    BleManager.getInstance().connect(bleDevice, new BleGattCallback() {
                        @Override
                        public void onStartConnect() {
                            CLog.i(TAG, "connectDevice>>>onStartConnect>>" + "addresses>>" + bleDevice.getMac() + ">>>name>>>" + bleDevice.getName() + ">>>>id>>>" + getDeviceId(bleDevice));
                            EventAgent.post(new BleDeviceConnectEvent(bleDevice, BleDeviceConnectEvent.START_CONNECT));
                        }

                        @Override
                        public void onConnectFail(BleDevice bleDevice, BleException exception) {
                            CLog.i(TAG, "connectDevice>>>onConnectFail>>" + "addresses>>" + bleDevice.getMac() + ">>>name>>>" + bleDevice.getName() + ">>>>id>>>" + getDeviceId(bleDevice));

                            deleteDeviceDisconnectOrConnectFailure(bleDevice);

                            EventAgent.post(new BleDeviceConnectEvent(bleDevice, BleDeviceConnectEvent.CONNECT_FAILURE));
                        }

                        @Override
                        public void onConnectSuccess(final BleDevice bleDevice, BluetoothGatt gatt, int status) {
                            CLog.i(TAG, "connectDevice>>>onConnectSuccess>>" + "addresses>>" + bleDevice.getMac() + ">>>name>>>" + bleDevice.getName() + ">>>>id>>>" + getDeviceId(bleDevice));
                            saveDeviceConnectSuccess(bleDevice);

                            getDeviceInfo(bleDevice);

                            setMtu(bleDevice);

                            EventAgent.post(new BleDeviceConnectEvent(bleDevice, BleDeviceConnectEvent.CONNECT_SUCCESS));
                            CoolLED.postDelay(new Runnable() {
                                @Override
                                public void run() {
                                    CLog.i(TAG, "connectDevice>>>start>>setBleResponse>>" + "addresses>>" + bleDevice.getMac() + ">>>name>>>" + bleDevice.getName() + ">>>>id>>>" + getDeviceId(bleDevice));
                                    mSetBleNotifyTimes = 0;
                                    /***
                                     * 连接设备成功后不能马上去设置特征值 需要延迟一定的时间 最好是500MS
                                     *这里500ms测试效果最佳 如果失败重新设置 最多设置三次，失败的话就断开设备连接
                                     */
                                    setBleResponse(bleDevice, UUID_SERVICE, UUID_CHARACTER);
                                }
                            }, 400);

                        }


                        @Override
                        public void onDisConnected(boolean isActiveDisConnected, BleDevice bleDevice, BluetoothGatt gatt, int status) {
                            CLog.i(TAG, "connectDevice>>>onDisConnected>>>addresses>>>" + bleDevice.getMac() + ">>>name>>> " + bleDevice.getName() + " >>>id>>>" + getDeviceId(bleDevice) + ">>>isActiveDisConnected>>>" + isActiveDisConnected);
                            if (isActiveDisConnected) {
                                deleteDeviceDisconnectOrConnectFailure(bleDevice);
                                EventAgent.post(new BleDeviceConnectEvent(bleDevice, BleDeviceConnectEvent.ACTIVE_DISCONNECT));
                            } else {
                                EventAgent.post(new BleDeviceConnectEvent(bleDevice, BleDeviceConnectEvent.NOT_ACTIVE_DISCONNECT));
                            }
                        }
                    });
                }
            });
        } else {
            CoolLED.postDelay(new Runnable() {
                @Override
                public void run() {
                    CLog.i(TAG, "onStartConnect>>" + "2");
                    connectDevice(bleDevice);
                }
            }, BLE_OPERATION_INTERNAL);
        }
    }

    public void startSearchDevice() {
        CLog.i(TAG, "startSearchDevice");
        CoolLED.getInstance().getExecutorService().submit(new Runnable() {
            @Override
            public void run() {
                BleManager.getInstance().scan(new BleScanCallback() {
                    @Override
                    public void onScanStarted(boolean success) {
                        CLog.i(TAG, "startSearchDevice onScanStarted>>>>>" + success);
                        EventAgent.post(new SearchDeviceEvent(null, SearchDeviceEvent.START_SEARCH));
                    }

                    @Override
                    public void onLeScan(BleDevice bleDevice) {
//                        SearchDeviceEvent event = new SearchDeviceEvent(bleDevice, SearchDeviceEvent.ON_LE_SCAN);
//                        SdkLog.i(TAG, "startSearchDevice onLeScan>>>>>" + event);
//                        EventAgent.post(event);
                    }

                    @Override
                    public void onScanning(BleDevice bleDevice) {
                        SearchDeviceEvent event = new SearchDeviceEvent(bleDevice, SearchDeviceEvent.SCANNING);
                        CLog.i(TAG, "startSearchDevice onScanning>>>>>" + event);
                        EventAgent.post(event);
                    }

                    @Override
                    public void onScanFinished(List<BleDevice> scanResultList) {
                        SearchDeviceEvent event = new SearchDeviceEvent(null, SearchDeviceEvent.SCAN_FINISHED);
                        CLog.i(TAG, "startSearchDevice onScanFinished>>>>>" + event);
                        EventAgent.post(event);
                    }
                });
            }
        });
    }

    private void setMtu(final BleDevice bleDevice) {
        CLog.i(TAG, "setMtu");
        if (null != bleDevice.getName()) {
            /***
             * CoolLEDM CoolLEDU设备设置MTU
             */
            if (bleDevice.getName().equalsIgnoreCase(DeviceManager.Cool_LED_UX)) {
                BleManager.getInstance().setMtu(bleDevice, BLE_MTU_MAX_SIZE, new BleMtuChangedCallback() {

                    @Override
                    public void onSetMTUFailure(BleException exception) {
                        BleManager.getInstance().setSplitWriteNum(BLE_WRITE_CHAR_MIN_SIZE);
                        CLog.i(TAG, "onSetMTUFailure>>>" + exception.getDescription());
                    }

                    @Override
                    public void onMtuChanged(int mtu) {
                        BleManager.getInstance().setSplitWriteNum(BLE_WRITE_CHAR_MAX_SIZE);
                        CLog.i(TAG, "onMtuChanged>>>" + mtu);
                    }
                });
            } else {
                BleManager.getInstance().setSplitWriteNum(BLE_WRITE_CHAR_MIN_SIZE);
                /***
                 * 非CoolLEDM CoolLEDU 设备不设置MTU
                 */
            }
        } else {
            BleManager.getInstance().setSplitWriteNum(BLE_WRITE_CHAR_MIN_SIZE);
            /***
             * 非CoolLEDM CoolLEDU 设备不设置MTU
             */
        }
    }

    private void setBleResponse(BleDevice bleDevice, String serviceUUID, String characterUUID) {
        CLog.i(TAG, "setBleResponse");
        CoolLED.getInstance().getExecutorService().submit(new Runnable() {
            @Override
            public void run() {
                BleManager.getInstance().notify(bleDevice, serviceUUID, characterUUID, new BleNotifyCallback() {

                    @Override
                    public void onNotifySuccess() {
                        CLog.i(TAG, "connectDevice>>>onNotifySuccess>>>" + "addresses>>" + bleDevice.getMac() + ">>>name>>>" + bleDevice.getName() + ">>>>id>>>" + getDeviceId(bleDevice));
                        mCheckPasswordTimes = 0;
                    }

                    @Override
                    public void onNotifyFailure(BleException exception) {
                        CoolLED.reportError(exception.toString());
                        CLog.i(TAG, "connectDevice>>>onNotifyFailure>>>" + exception);
                        if (mSetBleNotifyTimes >= MAX_TIMES_TO_SET_BLE_NOTIFY) {
                            CLog.i(TAG, "connectDevice>>>onNotifyFailure>>>need to disconnect>>>mSetBleNotifyTimes>>>out of limmit>>>" + mSetBleNotifyTimes);
                            disConnectDevice(bleDevice);
                        } else {
                            mSetBleNotifyTimes++;
                            CLog.i(TAG, "connectDevice>>>onNotifyFailure>>>reset ble response>>>mSetBleNotifyTimes>>>in limmit>>>" + mSetBleNotifyTimes);
                            if (BleManager.getInstance().isConnected(bleDevice)) {
                                setBleResponse(bleDevice, serviceUUID, characterUUID);
                            }
                        }
                    }

                    @Override
                    public void onCharacteristicChanged(byte[] data) {
                        Jotus.getInstance().setReceiveData(data);
                    }
                });
            }
        });
    }

    public void processMessage(Message msg) {
        switch (msg.what) {
            case MSG_SEND_MESSAGE:
                sendDataToDevice();
                break;
        }
    }

    public void sendDataToDevice(byte[] data) {
        addDataStrings(SendDataUtils.byte2hex(data));
    }

    private void addDataStrings(List<String> strings) {
        boolean isEmpty = false;
        if (mDataStrings.isEmpty()) {
            isEmpty = true;
        }
        mDataStrings.offer(strings);
        if (isEmpty) {
            sendDataToDevice();
        }
    }

    private void sendDataToDevice() {
        if (null != mDataStrings && mDataStrings.size() > 0) {
            try {
                List<String> strings = mDataStrings.take();
                for (Map.Entry<String, BleDevice> entry : mBleDeviceMap.entrySet()) {
                    if (mSendDataEnableMap.containsKey(entry.getKey()) && mSendDataEnableMap.get(entry.getKey())) {
                        CLog.i(TAG, "sendingData to blueAddress>>>" + entry.getKey() + ">>>datasize>>>" + strings.size() + ">>>data>>" + strings);
                        BleManager.getInstance().write(entry.getValue(), UUID_SERVICE, UUID_CHARACTER, SendDataUtils.fromListStringToByteArray(strings), true, true, 0, new BleWriteCallback() {
                            @Override
                            public void onWriteSuccess(int current, int total, byte[] justWrite) {
                                CLog.i(TAG, "sendingData>>>onWriteSuccess>>>>address" + entry.getKey() + "write success, current: " + current + " total: " + total);
                            }

                            @Override
                            public void onWriteFailure(BleException exception) {
                                CLog.i(TAG, "sendingData>>onWriteFailure>>>>address" + entry.getKey() + "exception>>>" + exception.toString());
                            }
                        });
                    }
                }

                if (mDataStrings.size() > 0) {
                    mHandler.sendEmptyMessage(MSG_SEND_MESSAGE);
                    CLog.i(TAG, "sendingData continue");
                } else {
//                    mHandler.removeMessages(MSG_SEND_MESSAGE);
                    CLog.i(TAG, "sendingData end");
                }
            } catch (Exception e) {
                CLog.i(TAG, "sendingData>>>DataSendingThread Exception e>>>" + e.getLocalizedMessage());
                CoolLED.reportError(e);
                if (mDataStrings.size() > 0) {
                    mHandler.sendEmptyMessage(MSG_SEND_MESSAGE);
                    CLog.i(TAG, "sendingData continue");
                } else {
//                    mHandler.removeMessages(MSG_SEND_MESSAGE);
                    CLog.i(TAG, "sendingData end");
                }
            }
        }
    }


//    private void clearAllMessages() {
//        mHandler.removeMessages(MSG_CHECK_RESPONSE);
//        mHandler.removeMessages(RETRY_FOR_SEND_COOLDEDX_DEVICE_DATA);
//        mHandler.removeMessages(RETRY_FOR_START_SEND_PROGRAM);
//        mHandler.removeMessages(RETRY_FOR_SEND_PROGRAM);
//        mHandler.removeMessages(RETRY_FOR_START_SEND_OTA);
//        mHandler.removeMessages(RETRY_FOR_SEND_OTA);
//    }

    public static class BleDeviceConnectEvent {
        public static final int START_CONNECT = 1;
        public static final int CONNECT_SUCCESS = 2;
        public static final int CONNECT_FAILURE = 3;
        public static final int ACTIVE_DISCONNECT = 4;
        public static final int PASSWORD_VERIFY_SUCCESS = 5;
        public static final int PASSWORD_VERIFY_FAILURE = 6;
        public static final int NOT_ACTIVE_DISCONNECT = 7;
        public BleDevice bleDevice;
        public int status;

        public BleDeviceConnectEvent(BleDevice bleDevice, int status) {
            this.bleDevice = bleDevice;
            this.status = status;
        }

        @Override
        public String toString() {
            if (null != bleDevice) {
                return "SearchDeviceEvent{" + "bleDevice=" + bleDevice.getName() + ">>>>" + bleDevice.getMac() + ">>>" + bleDevice.getRssi() + ">>>>" + bleDevice.getScanRecord() + "status>>>" + status + '}';
            } else {
                return "SearchDeviceEvent{" + "status>>>" + status + '}';
            }
        }
    }

    public static class SearchDeviceEvent {
        public static final int START_SEARCH = 1;
        public static final int ON_LE_SCAN = 2;
        public static final int SCANNING = 3;
        public static final int SCAN_FINISHED = 4;
        public BleDevice bleDevice;
        public int status;

        public SearchDeviceEvent(BleDevice bleDevice, int status) {
            this.bleDevice = bleDevice;
            this.status = status;
        }

        @Override
        public String toString() {
            if (null != bleDevice) {
                return "SearchDeviceEvent{" + "bleDevice>>>name>>>" + bleDevice.getName() + ">>>>id>>>" + getDeviceId(bleDevice) + ">>>mac>>" + bleDevice.getMac() + ">>>rssi>>>" + bleDevice.getRssi() + ">>>>" + "status>>>" + status + '}';
            } else {
                return "SearchDeviceEvent{" + "status>>>" + status + '}';
            }
        }
    }

    public static class BleDeviceItem {
        public String deviceName;
        public String deviceMac;
        public byte[] scanRecord;
        int rssi;
        BleDevice bleDevice;
        BluetoothDevice bluetoothDevice;

        @Override
        public String toString() {
            return "BleDeviceItem{" + "deviceName='" + deviceName + '\'' + ", deviceMac='" + deviceMac + '\'' + ", scanRecord=" + Arrays.toString(scanRecord) + ", rssi=" + rssi + '}';
        }
    }

    public static int getDeviceColumn(BleDevice device) {
        int column = Integer.parseInt(BaseUtils.getHexStringForInt(0xFF & device.getScanRecord()[18]) + BaseUtils.getHexStringForInt(0xFF & device.getScanRecord()[19]), 16);
        return column;
    }

    public static int getDeviceColumn(byte[] mScanRecord) {
        int column = Integer.parseInt(BaseUtils.getHexStringForInt(0xFF & mScanRecord[18]) + BaseUtils.getHexStringForInt(0xFF & mScanRecord[19]), 16);
        return column;
    }

    public static int getDeviceRow(BleDevice device) {
        int row = Integer.parseInt(BaseUtils.getHexStringForInt(0xFF & device.getScanRecord()[17]), 16);
        return row;
    }

    public static int getDeviceRow(byte[] mScanRecord) {
        int row = Integer.parseInt(BaseUtils.getHexStringForInt(0xFF & mScanRecord[17]), 16);
        return row;
    }

    public static int getDeviceColorTye(BleDevice device) {
        int type = Integer.parseInt(BaseUtils.getHexStringForInt(0xFF & device.getScanRecord()[20]), 16);
        return type;
    }

    public static String getDeviceId(BleDevice device) {
        String id = BaseUtils.getHexStringForInt(0xFF & device.getScanRecord()[10]).toUpperCase() + BaseUtils.getHexStringForInt(0xFF & device.getScanRecord()[9]).toUpperCase();
        return id;
    }

    public static String getDeviceId(byte[] mScanRecord) {
        String id = BaseUtils.getHexStringForInt(0xFF & mScanRecord[10]).toUpperCase() + BaseUtils.getHexStringForInt(0xFF & mScanRecord[9]).toUpperCase();
        return id;
    }

    public static int getDeviceVersion(BleDevice device) {
        int version = Integer.parseInt(BaseUtils.getHexStringForInt(0xFF & device.getScanRecord()[21]), 20);
        return version;
    }

    public static BleDeviceItem getBleDeviceItem(BleDevice bleDevice) {
        BleDeviceItem item = new BleDeviceItem();
        item.deviceMac = bleDevice.getMac();
        item.deviceName = bleDevice.getName();
        item.rssi = bleDevice.getRssi();
        item.scanRecord = bleDevice.getScanRecord();
        item.bleDevice = bleDevice;
        item.bluetoothDevice = bleDevice.getDevice();
        return item;
    }

}