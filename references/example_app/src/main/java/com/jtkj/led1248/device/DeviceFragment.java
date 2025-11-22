package com.jtkj.led1248.device;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

import com.jtkj.led1248.CoolLED;
import com.jtkj.led1248.R;
import com.jtkj.led1248.base.BaseFragment;
import com.jtkj.led1248.base.TipsDialog;
import com.jtkj.led1248.databinding.DeviceFragmentBinding;
import com.jtkj.library.commom.logger.CLog;
import com.jtkj.library.commom.tools.VibratorUtil;
import com.jtkj.library.fastble.BleManager;
import com.jtkj.library.fastble.callback.BleRssiCallback;
import com.jtkj.library.fastble.data.BleDevice;
import com.jtkj.library.fastble.data.BleScanState;
import com.jtkj.library.fastble.exception.BleException;
import com.jtkj.library.fastble.scan.BleScanner;
import com.jtkj.library.infrastructure.eventbus.EventAgent;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

public class DeviceFragment extends BaseFragment implements
        AdapterView.OnItemClickListener,
        AdapterView.OnItemLongClickListener,
        SwipeRefreshLayout.OnRefreshListener,
        DeviceAdapter.DeviceClickListener,
        View.OnClickListener {
    private static final String TAG = DeviceFragment.class.getSimpleName();
    DeviceAdapter mAdapter;
    MainActivity mMainActivity;
    DeviceFragmentBinding mBinding;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mMainActivity = (MainActivity) getActivity();
        EventAgent.register(this);
        CLog.i(TAG, "onAttach");
    }

    @Override
    public void onDetach() {
        super.onDetach();
        EventAgent.unregister(this);
        mMainActivity = null;
        CLog.i(TAG, "onDetach");
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        CLog.i(TAG, "onCreateView");
        mBinding = DeviceFragmentBinding.inflate(inflater, container, false);
        return mBinding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CLog.i(TAG, "onViewCreated");
        mBinding.pullRefreshLayout.setColorSchemeResources(android.R.color.holo_blue_bright, android.R.color.holo_green_light, android.R.color.holo_orange_light, android.R.color.holo_red_light);
        mBinding.pullRefreshLayout.setOnRefreshListener(this);
        mAdapter = new DeviceAdapter(getActivity());
        mAdapter.setDeviceClickListener(this);
        mBinding.lv.setAdapter(mAdapter);
        mBinding.lv.setOnItemClickListener(this);
        mBinding.lv.setOnItemLongClickListener(this);

        mBinding.backBtn.setOnClickListener(this);
        mBinding.searchBtn.setOnClickListener(this);
        mBinding.tipBtn.setOnClickListener(this);
        mBinding.contactUsBtn.setOnClickListener(this);

        updateSignal();
    }

    @Override
    public void onResume() {
        super.onResume();
        CLog.i(TAG, "onResume");
        if (null != mBinding.pullRefreshLayout) {
            mBinding.pullRefreshLayout.setRefreshing(true);
        }
        onRefresh();
    }

    @Override
    public void onPause() {
        super.onPause();
        CLog.i(TAG, "onPause");
        if (null != mBinding.pullRefreshLayout) {
            mBinding.pullRefreshLayout.setRefreshing(false);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        releaseDialog();
    }

    private void releaseDialog() {
    }

    @Override
    public void onRefresh() {
        CLog.i(TAG, "onRefresh");
        if (BleScanner.getInstance().getScanState() == BleScanState.STATE_IDLE) {
            DeviceManager.getInstance().startSearchDevice();

            List<DeviceManager.BleDeviceItem> devices = new ArrayList<>();
            for (DeviceManager.BleDeviceItem device : mAdapter.getDataSet()) {
                int state = mAdapter.getDeviceState(device.deviceMac);
                if (state != DeviceAdapter.CONNECT_SUCCESS && state != DeviceAdapter.START_CONNECT
                        && state != DeviceAdapter.PASSWORD_VERIFY_SUCCESS && state != DeviceAdapter.PASSWORD_VERIFY_FAILURE) {
                    devices.add(device);
                }
            }
            if (devices.size() > 0) {
                mAdapter.removeDevices(devices);
            }
        } else {
            if (null != mBinding.pullRefreshLayout) {
                mBinding.pullRefreshLayout.setRefreshing(false);
            }
        }
    }

    private void updateSignal() {
        if (null != mAdapter.getDataSet() && !mAdapter.isEmpty()) {
            for (DeviceManager.BleDeviceItem bleDeviceItem : mAdapter.getDataSet()) {
                if (BleManager.getInstance().isConnected(bleDeviceItem.bleDevice)) {
                    BleManager.getInstance().readRssi(bleDeviceItem.bleDevice, new BleRssiCallback() {
                        @Override
                        public void onRssiFailure(BleException exception) {
                            CLog.i(TAG, "updateSignal device: " + bleDeviceItem.deviceMac + ">>>" + bleDeviceItem.deviceName + ">>>exception>>>" + exception.toString());
                        }

                        @Override
                        public void onRssiSuccess(int rssi) {
                            bleDeviceItem.rssi = rssi;
                            bleDeviceItem.bleDevice.setRssi(rssi);
                            if (null != getActivity()) {
                                getActivity().runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        mAdapter.notifyDataSetChanged();
                                    }
                                });
                            }
                        }
                    });
                }
            }
        }

        if (null != getView()) {
            getView().postDelayed(new Runnable() {
                @Override
                public void run() {
                    updateSignal();
                }
            }, 3000);
        }
    }

    private void checkIsEmpty() {
        if (mAdapter.isEmpty()) {
            mBinding.emptyLayout.setVisibility(View.VISIBLE);
            mBinding.pullRefreshLayout.setVisibility(View.GONE);
        } else {
            mBinding.emptyLayout.setVisibility(View.GONE);
            mBinding.pullRefreshLayout.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onDisconnectClick(DeviceManager.BleDeviceItem bleDevice) {
        DeviceManager.getInstance().disConnectDevice(bleDevice.bleDevice);
        CLog.i(TAG, "onDisconnectClick device: " + bleDevice.deviceMac);
    }


    @Override
    public void onChangePasswordBtnClick(DeviceManager.BleDeviceItem bleDevice) {
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        DeviceManager.BleDeviceItem device = mAdapter.getItem(position);
        String bluetoothAddress = device.deviceMac;

        if (BleManager.getInstance().isConnected(device.bleDevice)) {
            CLog.i(TAG, "the device is already connected>>>>" + bluetoothAddress);
            return;
        }
        if (mAdapter.getDeviceState(bluetoothAddress) == DeviceAdapter.START_CONNECT) {
            CLog.i(TAG, "the device is in CONNECTING_OR_DISCONNECTING>>>>" + bluetoothAddress);
            return;
        }

        checkConnect(device);

    }

    @Override
    public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
        DeviceManager.BleDeviceItem bleDevice = mAdapter.getItem(position);
        String deviceNewName = CoolLED.getInstance().readString(bleDevice.deviceMac, null);
        VibratorUtil.Vibrate(getActivity(), 100);
        String deviceId = bleDevice.deviceMac;
        return true;
    }


    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.back_btn:
                mMainActivity.switchDeviceFragment();
                break;
            case R.id.search_btn:
                if (null != mBinding.pullRefreshLayout) {
                    mBinding.pullRefreshLayout.setRefreshing(true);
                }
                onRefresh();
                break;
            case R.id.tip_btn:
                TipsDialog.showDialog(getActivity(), R.string.device_tip);
                break;
            case R.id.contact_us_btn:
                sendEmail();
                break;
        }
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(final DeviceManager.BleDeviceConnectEvent event) {
        CLog.i(TAG, "onEvent(final BleService.BleDeviceConnectEvent event)>>>" + event.toString());
        switch (event.status) {
            case DeviceManager.BleDeviceConnectEvent.ACTIVE_DISCONNECT:
//                CoolLED.toast(CoolLED.getInstance().string(R.string.active_disconnect));
//                break;
            case DeviceManager.BleDeviceConnectEvent.NOT_ACTIVE_DISCONNECT:
                CoolLED.toast(CoolLED.getInstance().string(R.string.not_active_disconnect));
                releaseDialog();
                BleDevice bleDevice = event.bleDevice;
                CLog.i(TAG, "addBleDevice>>>mac>>>" + bleDevice.getMac() + ">>>name>>>" + bleDevice.getName() + ">>>id>>>" + DeviceManager.getDeviceId(bleDevice) + ">>>disconnect");
                CLog.i(TAG, "connectDevice>>>ACTIVE_DISCONNECTORNOT_ACTIVE_DISCONNECT>>>addresses>>>" + event.bleDevice.getMac() + ">>>name>>> " + event.bleDevice.getName() + " >>>id>>>" + DeviceManager.getDeviceId(event.bleDevice));
                mAdapter.setDeviceState(event.bleDevice.getMac(), DeviceAdapter.CONNECT_FAILURE);
                mAdapter.notifyDataSetChanged();
                DeviceManager.getInstance().startSearchDevice();
                break;
            case DeviceManager.BleDeviceConnectEvent.CONNECT_FAILURE:
                mAdapter.setDeviceState(event.bleDevice.getMac(), DeviceAdapter.CONNECT_FAILURE);
                mAdapter.notifyDataSetChanged();
                CLog.i(TAG, "connectDevice>>>onConnectFail2>>>addresses>>>" + event.bleDevice.getMac() + ">>>name>>>" + event.bleDevice.getName() + " >>>id>>>" + DeviceManager.getDeviceId(event.bleDevice));
                showTipsDialog(R.string.connect_device_failed, true, R.string.contact_us, R.string.cancel,
                        null,
                        new DialogInterface.OnClickListener() {

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                sendEmail();
                            }
                        });
                break;
            case DeviceManager.BleDeviceConnectEvent.CONNECT_SUCCESS:
                mAdapter.setDeviceState(event.bleDevice.getMac(), DeviceAdapter.CONNECT_SUCCESS);
                checkIsDifferentDeviceConnected(event.bleDevice.getMac());
                break;
            case DeviceManager.BleDeviceConnectEvent.START_CONNECT:
                mAdapter.setDeviceState(event.bleDevice.getMac(), DeviceAdapter.START_CONNECT);
                break;
            case DeviceManager.BleDeviceConnectEvent.PASSWORD_VERIFY_SUCCESS:
                CLog.i(TAG, "connectDevice>>>PASSWORD_VERIFY_SUCCESS>>>addresses>>>" + event.bleDevice.getMac() + ">>>name>>> " + event.bleDevice.getName() + " >>>id>>>" + DeviceManager.getDeviceId(event.bleDevice));
                mAdapter.setDeviceState(event.bleDevice.getMac(), DeviceAdapter.PASSWORD_VERIFY_SUCCESS);
                break;
            case DeviceManager.BleDeviceConnectEvent.PASSWORD_VERIFY_FAILURE:
                CLog.i(TAG, "connectDevice>>>PASSWORD_VERIFY_FAILURE>>>addresses>>>" + event.bleDevice.getMac() + ">>>name>>> " + event.bleDevice.getName() + " >>>id>>>" + DeviceManager.getDeviceId(event.bleDevice));
                mAdapter.setDeviceState(event.bleDevice.getMac(), DeviceAdapter.PASSWORD_VERIFY_FAILURE);
                break;
        }

        DeviceManager.getInstance().setBleDeviceItems(mAdapter.getDataSet());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(final DeviceManager.SearchDeviceEvent event) {
        CLog.i(TAG, "onEvent(final BleService.SearchDeviceEvent event)>>>" + event.toString());
        switch (event.status) {
            case DeviceManager.SearchDeviceEvent.SCAN_FINISHED:
                if (null != mBinding.pullRefreshLayout) {
                    mBinding.pullRefreshLayout.setRefreshing(false);
                }
                checkIsEmpty();
                CLog.i(TAG, "onEvent(final BleService.SearchDeviceEvent event)>>>3>>>" + event.toString());
                break;
            case DeviceManager.SearchDeviceEvent.ON_LE_SCAN:
                break;
            case DeviceManager.SearchDeviceEvent.SCANNING:
                if (null != mBinding.pullRefreshLayout) {
                    mBinding.pullRefreshLayout.setRefreshing(false);
                }
                if (TextUtils.isEmpty(event.bleDevice.getName())) {
                    return;
                }
                mAdapter.addDevice(DeviceManager.getBleDeviceItem(event.bleDevice));
                DeviceManager.getInstance().setBleDeviceItems(mAdapter.getDataSet());
                checkIsEmpty();
                CLog.i(TAG, "onEvent(final BleService.SearchDeviceEvent event)>>>1>>>" + event.toString());
                break;
            case DeviceManager.SearchDeviceEvent.START_SEARCH:
                CLog.i(TAG, "onEvent(final BleService.SearchDeviceEvent event)>>>2>>>" + event.toString());
                break;
        }
    }

    private void checkIsDifferentDeviceConnected(String macAddress) {
        DeviceManager.BleDeviceItem srcDevice = null;
        String srcDeviceName = null;
        for (DeviceManager.BleDeviceItem bleDevice : mAdapter.getDataSet()) {
            if (bleDevice.deviceMac.equalsIgnoreCase(macAddress)) {
                srcDeviceName = bleDevice.deviceName;
                srcDevice = bleDevice;
                break;
            }
        }

        if (!TextUtils.isEmpty(srcDeviceName) && srcDeviceName.equalsIgnoreCase(DeviceManager.Cool_LED_UX)) {
            int srcRow = DeviceManager.getDeviceRow(srcDevice.scanRecord);
            int srcColumn = DeviceManager.getDeviceColumn(srcDevice.scanRecord);
            String newSrcDeviceName = srcDevice.deviceName + srcRow + "_" + srcColumn;
            for (DeviceManager.BleDeviceItem bleDevice : mAdapter.getDataSet()) {
                int row = DeviceManager.getDeviceRow(bleDevice.scanRecord);
                int column = DeviceManager.getDeviceColumn(bleDevice.scanRecord);
                String tempDeviceName = bleDevice.deviceName + row + "_" + column;
                if (!newSrcDeviceName.equalsIgnoreCase(tempDeviceName)) {
                    DeviceManager.getInstance().disConnectDevice(bleDevice.bleDevice);
                }
            }
        } else {
            for (DeviceManager.BleDeviceItem bleDevice : mAdapter.getDataSet()) {
                if (!bleDevice.deviceName.equalsIgnoreCase(srcDeviceName)) {
                    DeviceManager.getInstance().disConnectDevice(bleDevice.bleDevice);
                }
            }
        }

    }

    private void checkConnect(DeviceManager.BleDeviceItem srcDevice) {
        String srcDeviceName = srcDevice.deviceName;
        String srcDeviceMacAddress = srcDevice.deviceMac;
        int srcDeviceRow = DeviceManager.getDeviceRow(srcDevice.scanRecord);
        int srcDeviceColumn = DeviceManager.getDeviceColumn(srcDevice.scanRecord);
        String newSrcDeviceName = srcDeviceName + "_" + srcDeviceRow + "_" + srcDeviceColumn;

        DeviceManager.BleDeviceItem connectedDevice = null;
        for (DeviceManager.BleDeviceItem bleDevice : mAdapter.getDataSet()) {
            if (DeviceManager.getInstance().isDeviceConnected(bleDevice.bleDevice)) {
                connectedDevice = bleDevice;
            }
        }

        if (null != connectedDevice) {
            String connectedDeviceName = connectedDevice.deviceName;
            String connectedDeviceMacAddress = connectedDevice.deviceMac;
            int connectedDeviceRow = DeviceManager.getDeviceRow(connectedDevice.scanRecord);
            int connectedDeviceColumn = DeviceManager.getDeviceColumn(connectedDevice.scanRecord);
            String newConnectedDeviceName = connectedDeviceName + "_" + connectedDeviceRow + "_" + connectedDeviceColumn;
            if (newSrcDeviceName.equalsIgnoreCase(newConnectedDeviceName)) {
                if (srcDeviceName.equalsIgnoreCase(DeviceManager.Cool_LED_UX)) {
                    int connectedDeviceNumber = DeviceManager.getInstance().getConnectedDeviceNumber();
                    if (connectedDeviceNumber == 2) {
                        CoolLED.toastSafe(CoolLED.getInstance().string(R.string.connect_two_device_at_most));
                    } else if (connectedDeviceNumber < 2) {
                        DeviceManager.getInstance().connectDevice(srcDevice.bleDevice);
                        mAdapter.setDeviceState(srcDeviceMacAddress, DeviceAdapter.START_CONNECT);
                    }
                } else {
                    DeviceManager.getInstance().connectDevice(srcDevice.bleDevice);
                    mAdapter.setDeviceState(srcDeviceMacAddress, DeviceAdapter.START_CONNECT);
                }
            } else {
                DeviceManager.getInstance().connectDevice(srcDevice.bleDevice);
                mAdapter.setDeviceState(srcDeviceMacAddress, DeviceAdapter.START_CONNECT);
            }
        } else {
            DeviceManager.getInstance().connectDevice(srcDevice.bleDevice);
            mAdapter.setDeviceState(srcDeviceMacAddress, DeviceAdapter.START_CONNECT);
        }
    }

}