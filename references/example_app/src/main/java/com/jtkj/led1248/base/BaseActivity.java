package com.jtkj.led1248.base;

import android.Manifest;
import android.app.Dialog;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.DisplayMetrics;

import com.jtkj.led1248.CoolLED;
import com.jtkj.led1248.R;
import com.jtkj.led1248.NoticeDialog;
import com.jtkj.led1248.ProgressDialog;
//import com.jtkj.led1248.photoselector.PhotoSelector;
//import com.jtkj.led1248.loading.KProgressHUD;
import com.jtkj.led1248.loading.KProgressHUD;
import com.jtkj.library.commom.logger.CLog;
import com.jtkj.library.fastble.BleManager;
import com.jtkj.library.infrastructure.base.AnalyticsActivity;
import com.jtkj.library.infrastructure.eventbus.EventAgent;
import com.tbruyelle.rxpermissions3.Permission;
import com.tbruyelle.rxpermissions3.RxPermissions;

import java.util.List;
import java.util.Locale;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import io.reactivex.rxjava3.functions.Consumer;
import qiu.niorgai.StatusBarCompat;

public abstract class BaseActivity extends AnalyticsActivity {
    public static final String TAG = BaseActivity.class.getSimpleName();
    public static final String LANGUAGE_INDEX = "LANGUAGE_INDEX";

    private Dialog mDialog;
    private String mCurrentLanguage;
    private String mLanguageCode;
    public static int mLanguageDefault = -1;
    public static int mLanguageChoose = -1;
    public static final int FRANCE = 1;
    public static final int ENGLISH = 0;
    public static final int SPANISH = 2;
    public static final int PORTUGUESE = 3;
    public static final int GERMANY = 4;
    public static final int RUSSIA = 5;
    public static final int ITALY = 6;
    public static final int KOREAN = 7;
    public static final int JAPAN = 8;
    public static final int CHINESE_SIMPLIFY = 9;
    public static final int CHINESE_TRADITION = 10;
    public static final int Vietnam = 11;
    public static final int Thailand = 12;
    private static final int REQUEST_ENABLE_BT = 100;
    private static final int REQUEST_ENABLE_GPS_LOCATION = 101;
    public RxPermissions rxPermissions = new RxPermissions(this);
    protected KProgressHUD mLoadingDialog;
    ProgressDialog mProgressDialog;

    RxPermissions mRxPermissions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLanguage();
        StatusBarCompat.setStatusBarColor(this, CoolLED.getInstance().color(R.color.color_202020));
        registerReceiver(mReceiver, makeBleStatusChangeFilter());
        mRxPermissions = new RxPermissions(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        setLanguage();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        releaseDialog();
        unregisterReceiver(mReceiver);
    }

    public String getLanguageCode() {
        return mLanguageCode;
    }

    public void changeAppLanguage(int index) {
        Configuration config = getResources().getConfiguration();
        DisplayMetrics dm = getResources().getDisplayMetrics();
        switch (index) {
            case ENGLISH:
                config.locale = new Locale("en");
                mCurrentLanguage = getResources().getString(R.string.english);
                mLanguageCode = "en";
                break;
            case CHINESE_SIMPLIFY:
                mCurrentLanguage = getResources().getString(R.string.chinese_simplify);
                config.locale = new Locale("zh", "CN");
                mLanguageCode = "zh-CN";
                break;
            case CHINESE_TRADITION:
                mCurrentLanguage = getResources().getString(R.string.chinese_tradition);
                config.locale = new Locale("zh", "TW");
                mLanguageCode = "zh-TW";
                break;
            case SPANISH:
                mCurrentLanguage = getResources().getString(R.string.spanish);
                config.locale = new Locale("es");
                mLanguageCode = "es";
                break;
            case PORTUGUESE:
                mCurrentLanguage = getResources().getString(R.string.portuguese);
                config.locale = new Locale("pt");
                mLanguageCode = "pt";
                break;
            case GERMANY:
                mCurrentLanguage = getResources().getString(R.string.germany);
                config.locale = new Locale("de");
                mLanguageCode = "de";
                break;
            case JAPAN:
                mCurrentLanguage = getResources().getString(R.string.japan);
                config.locale = new Locale("ja");
                mLanguageCode = "ja";
                break;
            case KOREAN:
                mCurrentLanguage = getResources().getString(R.string.korea);
                config.locale = new Locale("ko");
                mLanguageCode = "ko";
                break;
            case RUSSIA:
                mCurrentLanguage = getResources().getString(R.string.russia);
                config.locale = new Locale("ru");
                mLanguageCode = "ru";
                break;
            case FRANCE:
                mCurrentLanguage = getResources().getString(R.string.france);
                config.locale = new Locale("fr");
                mLanguageCode = "fr";
                break;
            case ITALY:
                mCurrentLanguage = getResources().getString(R.string.italy);
                config.locale = new Locale("it");
                mLanguageCode = "it";
                break;
            case Vietnam:
                mCurrentLanguage = getResources().getString(R.string.vietnam);
                config.locale = new Locale("vi");
                mLanguageCode = "vi";
                break;
            case Thailand:
                mCurrentLanguage = getResources().getString(R.string.thailand);
                config.locale = new Locale("th");
                mLanguageCode = "th";
                break;

        }
        getResources().updateConfiguration(config, dm);
    }

    public void setLanguage() {
        mLanguageDefault = CoolLED.getInstance().readInt(LANGUAGE_INDEX, -1);
        if (mLanguageDefault < 0) {
            String language;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
                language = Locale.getDefault(Locale.Category.DISPLAY).getLanguage();
            } else {
                language = Locale.getDefault().getLanguage();
            }
            if (language.equalsIgnoreCase("de")) {
                mLanguageDefault = GERMANY;
                mLanguageCode = "de";
            } else if (language.equalsIgnoreCase("en")) {
                mLanguageDefault = ENGLISH;
                mLanguageCode = "en";
            } else if (language.equalsIgnoreCase("es")) {
                mLanguageDefault = SPANISH;
                mLanguageCode = "es";
            } else if (language.equalsIgnoreCase("pt")) {
                mLanguageDefault = PORTUGUESE;
                mLanguageCode = "pt";
            } else if (language.equalsIgnoreCase("ja")) {
                mLanguageDefault = JAPAN;
                mLanguageCode = "ja";
            } else if (language.equalsIgnoreCase("ko")) {
                mLanguageDefault = KOREAN;
                mLanguageCode = "ko";
            } else if (language.equalsIgnoreCase("ru")) {
                mLanguageDefault = RUSSIA;
                mLanguageCode = "ru";
            } else if (language.equalsIgnoreCase("fr")) {
                mLanguageDefault = FRANCE;
                mLanguageCode = "fr";
            } else if (language.equalsIgnoreCase("it")) {
                mLanguageDefault = ITALY;
                mLanguageCode = "it";
            } else if (language.equalsIgnoreCase("vi")) {
                mLanguageDefault = Vietnam;
                mLanguageCode = "vi";
            } else if (language.equalsIgnoreCase("th")) {
                mLanguageDefault = Thailand;
                mLanguageCode = "th";
            } else if (language.equalsIgnoreCase("zh")) {
                String country = getResources().getConfiguration().locale.getCountry();
                if (country.equalsIgnoreCase("CN")) {
                    mLanguageDefault = CHINESE_SIMPLIFY;
                    mLanguageCode = "zh-CN";
                } else {
                    mLanguageDefault = CHINESE_TRADITION;
                    mLanguageCode = "zh-TW";
                }
            } else {
                mLanguageDefault = ENGLISH;
                mLanguageCode = "en";
            }
        }
        changeAppLanguage(mLanguageDefault);
    }

    public String getCurrentLanguage() {
        return mCurrentLanguage;
    }

    public void chooseLanguage() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        String[] languages = {getResources().getString(R.string.english), getResources().getString(R.string.france),
                getResources().getString(R.string.spanish), getResources().getString(R.string.portuguese),
                getResources().getString(R.string.germany), getResources().getString(R.string.russia),
                getResources().getString(R.string.italy), getResources().getString(R.string.korea),
                getResources().getString(R.string.japan), getResources().getString(R.string.chinese_simplify),
                getResources().getString(R.string.chinese_tradition), getResources().getString(R.string.vietnam),
                getResources().getString(R.string.thailand)};
        mLanguageChoose = mLanguageDefault;
        builder.setSingleChoiceItems(languages, mLanguageDefault,
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        mLanguageChoose = which;
                    }
                });
        builder.setPositiveButton(getResources().getString(R.string.confirm),
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (!(mLanguageChoose == mLanguageDefault)) {
                            askChangeLanguage();
                        }
                    }
                });
        builder.setNegativeButton(getResources().getString(R.string.cancel),
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                });
        builder.show();
    }


    private void askChangeLanguage() {
        showTipsDialog(getResources().getString(R.string.change_language_restart), new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                },
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface arg0, int arg1) {
                        CoolLED.getInstance().savePreference(LANGUAGE_INDEX, mLanguageChoose);
                        setLanguage();
                        EventAgent.post(new ChangeLanguageEvent());
                    }

                }, true);
    }

    ActivityResultLauncher<Intent> openBLeIntent = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (isBleEnable()) {
                        initBleAndLocation();
                    } else {
                        bleNotOpened();
                    }
                }
            });

    ActivityResultLauncher<Intent> openLocationIntent = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (isBleEnable()) {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                            if (isGPSOpen()) {
                                initBleLocationSuccess();
                            } else {
                                gpsNotOpened();
                            }
                        } else {
                            initBleLocationSuccess();
                        }
                    } else {
                        bleNotOpened();
                    }
                }
            });

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case REQUEST_ENABLE_BT:
                if (isBleEnable()) {
                    initBleAndLocation();
                } else {
                    bleNotOpened();
                }
                break;
            case REQUEST_ENABLE_GPS_LOCATION:
                if (isBleEnable()) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        if (isGPSOpen()) {
                            initBleLocationSuccess();
                        } else {
                            gpsNotOpened();
                        }
                    } else {
                        initBleLocationSuccess();
                    }
                } else {
                    bleNotOpened();
                }
                break;
        }
    }

    public void initBleLocationSuccess() {

    }

    public void bleStateOff() {
        initBleAndLocation();
    }

    public void initBleAndLocation() {
        if (!BleManager.getInstance().isSupportBle()) {
            showTipsDialog(getResources().getString(R.string.ble_not_supported),
                    new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface arg0, int arg1) {
                            finish();
                        }
                    });
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED
                    && ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_SCAN) == PackageManager.PERMISSION_GRANTED
                    && ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_ADVERTISE) == PackageManager.PERMISSION_GRANTED) {
            } else {
                getBlePermissions();
                return;
            }

            if (!isBleEnable()) {
                Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
//                startActivityForResult(enableBtIntent, REQUEST_ENABLE_BT);
                openBLeIntent.launch(enableBtIntent);
                return;
            }
            initBleLocationSuccess();

        } else {
            if (!isBleEnable()) {
                Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
//                startActivityForResult(enableBtIntent, REQUEST_ENABLE_BT);
                openBLeIntent.launch(enableBtIntent);
                return;
            }
            if (!isLocationPermissionEnable()) {
                getLocationPermission();
                return;
            }
            checkGPS();
        }
    }

    private void checkGPS() {
        if (isBleEnable()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !isGPSOpen()) {
                new android.app.AlertDialog.Builder(this)
                        .setTitle(getResources().getString(R.string.tip))
                        .setMessage(getResources().getString(R.string.gpsNotifyMsg))
                        .setNegativeButton(getResources().getString(R.string.cancel),
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        finish();
                                    }
                                })
                        .setPositiveButton(getResources().getString(R.string.go_to_set),
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                                        openLocationIntent.launch(intent);
//                                        startActivityForResult(intent, REQUEST_ENABLE_GPS_LOCATION);
                                    }
                                })

                        .setCancelable(false)
                        .show();
            } else {
                initBleLocationSuccess();
            }
        } else {
            bleNotOpened();
        }
    }

    private void bleNotOpened() {
        showTipsDialog(getResources().getString(R.string.bluetooth_not_opened), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                initBleAndLocation();
            }
        }, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        }, false);
    }

    private void gpsNotOpened() {
        showTipsDialog(getResources().getString(R.string.gps_not_opened), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                initBleAndLocation();
            }
        }, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        }, false);
    }

    private boolean isGPSOpen() {
        LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        if (locationManager == null)
            return false;
        return locationManager.isProviderEnabled(android.location.LocationManager.GPS_PROVIDER);
    }

    private boolean isBleEnable() {
        return BleManager.getInstance().isBlueEnable();
    }

    public boolean hasMicPermission() {
        return hasPermissions(Manifest.permission.RECORD_AUDIO);
    }

    public boolean hasImagePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return hasPermissions(Manifest.permission.READ_MEDIA_IMAGES);
        } else {
            return hasPermissions(Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }
    }


    public boolean hasPermissions(@NonNull String... permissions) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return true;
        for (String permission : permissions) {
            if (!hasPermission(permission)) {
                return false;
            }
        }
        return true;
    }

    public boolean hasPermissions(@NonNull List<String> permissions) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return true;
        for (String permission : permissions) {
            if (!hasPermission(permission)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasPermission(String permission) {
        return ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED;
    }

    public boolean isLocationPermissionEnable() {
        return hasPermissions(Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION);
    }

    public void getLocationPermission() {
        showTipsDialog(R.string.location_permission_tips,
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                },
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        rxPermissions.requestEachCombined(Manifest.permission.ACCESS_COARSE_LOCATION,
                                Manifest.permission.ACCESS_FINE_LOCATION).subscribe(new Consumer<Permission>() {
                            @Override
                            public void accept(Permission permission) {
                                if (permission.granted) {
                                    initBleAndLocation();
                                } else if (permission.shouldShowRequestPermissionRationale) {
                                    getLocationPermissionDenied();
                                } else {
                                    CoolLED.toast(CoolLED.getInstance().string(R.string.open_location_permission_in_the_settings));
                                }
                            }
                        });
                    }
                }, false);
    }

    private void getLocationPermissionDenied() {
        showTipsDialog(R.string.location_permission_denied_tips,
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        rxPermissions.requestEachCombined(Manifest.permission.ACCESS_COARSE_LOCATION,
                                Manifest.permission.ACCESS_FINE_LOCATION).subscribe(new Consumer<Permission>() {
                            @Override
                            public void accept(Permission permission) {
                                if (permission.granted) {
                                    initBleAndLocation();
                                } else if (permission.shouldShowRequestPermissionRationale) {
                                    getLocationPermissionDenied();
                                } else {
                                    CoolLED.toast(CoolLED.getInstance().string(R.string.open_location_permission_in_the_settings));
                                }
                            }
                        });
                    }
                }, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                }, false);
    }

    public void getBlePermissions() {
        showTipsDialog(R.string.ask_to_open_ble_permissions,
                new DialogInterface.OnClickListener() {

                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                }, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        rxPermissions.requestEachCombined(Manifest.permission.BLUETOOTH_CONNECT, Manifest.permission.BLUETOOTH_ADVERTISE,
                                Manifest.permission.BLUETOOTH_SCAN).subscribe(new io.reactivex.rxjava3.functions.Consumer<Permission>() {
                            @Override
                            public void accept(Permission permission) {
                                if (permission.granted) {
                                    initBleAndLocation();
                                } else if (permission.shouldShowRequestPermissionRationale) {
                                    getBlePermissionsDenied();
                                } else {
                                    CoolLED.toast(CoolLED.getInstance().string(R.string.please_open_ble_permissions_in_the_settings));
                                }
                            }
                        });
                    }
                }, false);
    }

    public void getBlePermissionsDenied() {
        showTipsDialog(R.string.ask_to_open_ble_permissions_denied,
                new DialogInterface.OnClickListener() {

                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                }, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        rxPermissions.requestEachCombined(Manifest.permission.BLUETOOTH_CONNECT, Manifest.permission.BLUETOOTH_ADVERTISE,
                                Manifest.permission.BLUETOOTH_SCAN).subscribe(new io.reactivex.rxjava3.functions.Consumer<Permission>() {
                            @Override
                            public void accept(Permission permission) {
                                if (permission.granted) {
                                    initBleAndLocation();
                                } else if (permission.shouldShowRequestPermissionRationale) {
                                    getBlePermissionsDenied();
                                } else {
                                    CoolLED.toast(CoolLED.getInstance().string(R.string.please_open_ble_permissions_in_the_settings));
                                }
                            }
                        });
                    }
                }, false);
    }


    public boolean checkAllRequiredPermission() {
        return hasPermissions(Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.RECORD_AUDIO, Manifest.permission.MODIFY_AUDIO_SETTINGS, Manifest.permission.VIBRATE);
    }

    public void getAllRequiredPermission() {
        requestPermission(Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.RECORD_AUDIO, Manifest.permission.MODIFY_AUDIO_SETTINGS, Manifest.permission.VIBRATE);
    }

    private void requestPermission(String... permissions) {
    }


    public void showTipsDialog(String tips) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.tip));
        builder.setMessage(tips);
        builder.setPositiveButton(getResources().getString(R.string.confirm), null);
        mDialog = builder.create();
        mDialog.show();
    }

    public void showTipsDialog(int tips) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.tip));
        builder.setMessage(getResources().getString(tips));
        builder.setPositiveButton(getResources().getString(R.string.confirm), null);
        mDialog = builder.create();
        mDialog.show();
    }

    public void showTipsDialog(String tips, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.tip));
        builder.setMessage(tips);
        builder.setPositiveButton(getResources().getString(R.string.confirm), onClickListener);
        builder.setCancelable(false);
        mDialog = builder.create();
        mDialog.show();
    }

    public void showTipsDialog(int tips, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.tip));
        builder.setMessage(getResources().getString(tips));
        builder.setPositiveButton(getResources().getString(R.string.confirm), onClickListener);
        mDialog = builder.create();
        mDialog.setCancelable(false);
        mDialog.show();
    }

    public void showTipsDialog(String title, String tips, DialogInterface.OnClickListener cancelListener, DialogInterface.OnClickListener confirmListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);
        builder.setMessage(tips);
        builder.setPositiveButton(getResources().getString(R.string.confirm), confirmListener);
        builder.setNegativeButton(getResources().getString(R.string.cancel), cancelListener);
        mDialog = builder.create();
        mDialog.setCancelable(false);
        mDialog.show();
    }

    public void showTipsDialog(int tips, DialogInterface.OnClickListener cancelListener, DialogInterface.OnClickListener confirmListener, boolean cancelable) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.tip));
        builder.setMessage(getResources().getString(tips));
        builder.setPositiveButton(getResources().getString(R.string.confirm), confirmListener);
        builder.setNegativeButton(getResources().getString(R.string.cancel), cancelListener);
        mDialog = builder.create();
        mDialog.setCancelable(cancelable);
        mDialog.show();
    }

    public void showTipsDialog(String tips, DialogInterface.OnClickListener cancelListener, DialogInterface.OnClickListener confirmListener, boolean cancelable) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.tip));
        builder.setMessage(tips);
        builder.setPositiveButton(getResources().getString(R.string.confirm), confirmListener);
        builder.setNegativeButton(getResources().getString(R.string.cancel), cancelListener);
        mDialog = builder.create();
        mDialog.setCancelable(cancelable);
        mDialog.show();

    }

    public void showTipsDialog(String tips, DialogInterface.OnClickListener cancelListener, DialogInterface.OnClickListener confirmListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.tip));
        builder.setMessage(tips);
        builder.setPositiveButton(getResources().getString(R.string.confirm), confirmListener);
        builder.setNegativeButton(getResources().getString(R.string.cancel), cancelListener);
        mDialog = builder.create();
        mDialog.setCancelable(false);
        mDialog.show();
    }

    private void releaseDialog() {
        if (null != mDialog) {
            if (mDialog.isShowing()) {
                mDialog.dismiss();
            }
            mDialog = null;
        }

        if (null != mProgressDialog) {
            if (mProgressDialog.isShowing()) {
                mProgressDialog.dismiss();
            }
            mProgressDialog = null;
        }

        if (null != mLoadingDialog) {
            if (mLoadingDialog.isShowing()) {
                mLoadingDialog.dismiss();
            }
            mLoadingDialog = null;
        }
    }

    private BroadcastReceiver mReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            CLog.i(TAG, "onReceive---------");
            switch (intent.getAction()) {
                case BluetoothAdapter.ACTION_STATE_CHANGED:
                    int blueState = intent.getIntExtra(BluetoothAdapter.EXTRA_STATE, 0);
                    switch (blueState) {
                        case BluetoothAdapter.STATE_OFF:
                            CLog.i(TAG, "onReceive---------STATE_OFF");
                            bleStateOff();
                            break;
                    }
                    break;
            }
        }
    };

    private IntentFilter makeBleStatusChangeFilter() {
        IntentFilter filter = new IntentFilter();
        filter.addAction(BluetoothAdapter.ACTION_STATE_CHANGED);
        return filter;
    }

    public static class ChangeLanguageEvent {

    }

    boolean isProgressDialogCancelable;
    boolean isProgressDialogCancelableOutside;

    protected void showProgressDialog(String messageOne, String messageTwo, boolean cancelable, boolean cancelableOutside) {
        CLog.e(TAG, "showLoading(): " + getClass().getSimpleName());
        isProgressDialogCancelable = cancelable;
        isProgressDialogCancelableOutside = cancelableOutside;
        try {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mProgressDialog == null) {
                        initProgressDialog(messageOne, messageTwo, cancelable, cancelableOutside);
                    } else {
                        if (!mProgressDialog.isShowing()) {
                            CLog.e(TAG, "showLoading() reset loading cancelable: " + cancelable);
                        } else {
                            CLog.e(TAG, "showLoading()>>>messageOne>>> " + messageOne + ">>>messageTwo>>>" + messageTwo);
                            mProgressDialog.sending(messageOne, messageTwo);
                        }
                    }

                    if (!mProgressDialog.isShowing()) {
                        CLog.e(TAG, "showLoading() showDialog");
                        mProgressDialog.show();
                    }
                }
            });
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "showProgressDialog>>>exception>>" + exception.getMessage());
        }
    }

    protected void showProgressDialog(String messageOne, boolean cancelable, boolean cancelableOutside) {
        CLog.e(TAG, "showLoading(): " + getClass().getSimpleName());
        isProgressDialogCancelable = cancelable;
        isProgressDialogCancelableOutside = cancelableOutside;
        try {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mProgressDialog == null) {
                        initProgressDialog(messageOne, cancelable, cancelableOutside);
                    } else {
                        if (!mProgressDialog.isShowing()) {
                            CLog.e(TAG, "showLoading() reset loading cancelable: " + cancelable);
                        } else {
                            CLog.e(TAG, "showLoading()>>>messageOne>>> " + messageOne );
                            mProgressDialog.showContent();
                        }
                    }

                    if (!mProgressDialog.isShowing()) {
                        CLog.e(TAG, "showLoading() showDialog");
                        mProgressDialog.show();
                    }
                }
            });
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "showProgressDialog>>>exception>>" + exception.getMessage());
        }
    }

    protected void hideProgressDialogOverTime() {
        CoolLED.postDelay(new Runnable() {
            @Override
            public void run() {
                dismissProgressDialog();
            }
        }, 6000);
    }

    protected void sending(String messageOne, String messageTwo) {
        CoolLED.removePost();
        try {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mProgressDialog == null) {
                        initProgressDialog(messageOne, messageTwo, isProgressDialogCancelable, isProgressDialogCancelableOutside);
                    }

                    if (!mProgressDialog.isShowing()) {
                        CLog.e(TAG, "showLoading() showDialog");
                        mProgressDialog.show();
                    }
                    mProgressDialog.sending(messageOne, messageTwo);
                }
            });
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "sending>>>exception>>" + exception.getMessage());
        }
    }


    protected void sendSuccess() {
        CoolLED.removePost();
        try {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mProgressDialog == null) {
                        initProgressDialog(null, null, isProgressDialogCancelable, isProgressDialogCancelableOutside);
                    }

                    if (!mProgressDialog.isShowing()) {
                        CLog.e(TAG, "showLoading() showDialog");
                        mProgressDialog.show();
                    }
                    mProgressDialog.sendSuccess();
                }
            });
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "sendSuccess>>>exception>>" + exception.getMessage());
        }
    }

    protected void sendFailed() {
        CoolLED.removePost();
        try {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mProgressDialog == null) {
                        initProgressDialog(null, null, isProgressDialogCancelable, isProgressDialogCancelableOutside);
                    }

                    if (!mProgressDialog.isShowing()) {
                        CLog.e(TAG, "showLoading() showDialog");
                        mProgressDialog.show();
                    }
                    mProgressDialog.sendFailed();
                }
            });
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "sendFailed>>>exception>>" + exception.getMessage());
        }
    }

    protected void dismissProgressDialog() {
        CLog.e(TAG, "dismissLoading(): " + getClass().getSimpleName());
        try {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (null != mProgressDialog) {
                        if (mProgressDialog.isShowing()) {
                            mProgressDialog.dismiss();
                        }
                        mProgressDialog = null;
                    }
                }
            });
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "dismissProgressDialog>>>exception>>" + exception.getMessage());
        }
    }

    private void initProgressDialog(String messageOne, String messageTwo, boolean cancelable, boolean cancelableOutside) {
        CLog.e(TAG, "onFunctionalStart showLoading() cancelable: " + cancelable);
        try {
            Context ctx = this;
            if (ctx != null) {
                mProgressDialog = ProgressDialog.showLoading(ctx, messageOne, messageTwo, cancelable, cancelableOutside);
                mProgressDialog.startSend();
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "initProgressDialog>>>exception>>" + exception.getMessage());
        }
    }

    private void initProgressDialog(String messageOne,  boolean cancelable, boolean cancelableOutside) {
        CLog.e(TAG, "onFunctionalStart showLoading() cancelable: " + cancelable);
        try {
            Context ctx = this;
            if (ctx != null) {
                mProgressDialog = ProgressDialog.showLoading(ctx, messageOne,null, cancelable, cancelableOutside);
                mProgressDialog.showContent();
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "initProgressDialog>>>exception>>" + exception.getMessage());
        }
    }


    protected void showLoading(final String message, final boolean cancelable, final boolean cancelableOutside) {
        CLog.e(TAG, "showLoading(): " + getClass().getSimpleName());
        try {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mLoadingDialog == null) {
                        initLoadingDialog(message, cancelable, cancelableOutside);
                    } else {
                        if (!mLoadingDialog.isShowing()) {
                            CLog.e(TAG, "showLoading() reset loading cancelable: " + cancelable);
                            mLoadingDialog.setCancelableOutside(cancelableOutside);
                            mLoadingDialog.setCancellable(cancelable);
                            mLoadingDialog.setDetailsLabel(message);
                        } else {
                            mLoadingDialog.updateDetailsLabel(message);
                        }
                    }

                    if (!mLoadingDialog.isShowing()) {
                        CLog.e(TAG, "showLoading() showDialog");
                        mLoadingDialog.show();
                    }
                }
            });
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "showLoading>>>exception>>" + exception.getMessage());
        }
    }

    protected void dismissLoading() {
        CLog.e(TAG, "dismissLoading(): " + getClass().getSimpleName());
        try {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mLoadingDialog != null && mLoadingDialog.isShowing()) {
                        mLoadingDialog.dismiss();
                    }
                    mLoadingDialog = null;
                }
            });
        } catch (Exception exception) {
            exception.printStackTrace();
            CLog.i(TAG, "dismissLoading>>>exception>>" + exception.getMessage());
        }
    }

    private void initLoadingDialog(final String message, final boolean cancelable, final boolean cancelableOutside) {
        CLog.e(TAG, "onFunctionalStart showLoading() cancelable: " + cancelable);
        Context ctx = this;
        if (ctx != null) {
            mLoadingDialog = KProgressHUD.create(ctx).setStyle(KProgressHUD.Style.SPIN_INDETERMINATE).setDetailsLabel(message).setCancellable(cancelable).setCancelableOutside(cancelableOutside).setAnimationSpeed(2).setDimAmount(0.5f).show();
        }
    }

    private static final int SINGLE_CODE = 1;//单选
    private static final int LIMIT_CODE = 2;//多选限制数量
    private static final int CROP_CODE = 3;//剪切裁剪
    private static final int UN_LIMITT_CODE = 4;//多选不限制数量

    int mXRatio;
    int mYRatio;
    int mOutputWidth;
    int mOutputHeight;

    private void importImage(int xRatio, int yRatio, int outPutWidth, int outPutHeight) {
        mXRatio = xRatio;
        mYRatio = yRatio;
        mOutputWidth = outPutWidth;
        mOutputHeight = outPutHeight;
//        单选后剪裁 裁剪的话都是针对一张图片所以要设置setSingle(true)
//        PhotoSelector.builder()
//                .setSingle(true)//单选，裁剪都是单选
//                .setCrop(true)//是否裁剪
//                .setXRatio(xRatio)
//                .setYRatio(yRatio)
//                .setOutputWidth(outPutWidth)
//                .setOutputHeight(outPutHeight)
//                .setCropMode(PhotoSelector.CROP_RECTANG)//设置裁剪模式 矩形还是圆形
//                .setStatusBarColor(ContextCompat.getColor(this, R.color.colorAccent))
//                .setToolBarColor(ContextCompat.getColor(this, R.color.colorAccent))
//                .setBottomBarColor(ContextCompat.getColor(this, R.color.colorAccent))
//                .setStatusBarColor(ContextCompat.getColor(this, R.color.colorAccent))
//                .start(this, CROP_CODE);
    }

    public void chooseImage(int xRatio, int yRatio, int outPutWidth, int outPutHeight) {
        mXRatio = xRatio;
        mYRatio = yRatio;
        mOutputWidth = outPutWidth;
        mOutputHeight = outPutHeight;
        if (!hasImagePermission()) {
            getImagePermission(R.string.need_image_permission);
        } else {
            importImage(xRatio, yRatio, outPutWidth, outPutHeight);
        }
    }

    private void getImagePermission(int id) {
        if (!hasImagePermission()) {
            NoticeDialog.showDialog(this, id,
                    null, new NoticeDialog.OnConfirmListener() {
                        @Override
                        public void onConfirmClick(NoticeDialog dialog) {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                CLog.i(TAG, "Build.VERSION.SDK_INT>>>1>>>" + Build.VERSION.SDK_INT);
                                mRxPermissions.requestEachCombined(Manifest.permission.READ_MEDIA_IMAGES).subscribe(new Consumer<Permission>() {
                                    @Override
                                    public void accept(Permission permission) {
                                        if (permission.granted) {
                                            CLog.i(TAG, "Build.VERSION.SDK_INT>>>1>>>importImage");
                                            importImage(mXRatio, mYRatio, mOutputWidth, mOutputHeight);
                                        } else if (permission.shouldShowRequestPermissionRationale) {
                                            getImagePermissionDenied(R.string.need_image_permission_denied);
                                        } else {
                                            CoolLED.toastSafe(CoolLED.getInstance().string(R.string.need_image_permission_denied_tips));
                                        }
                                    }
                                });
                            } else {
                                CLog.i(TAG, "Build.VERSION.SDK_INT>>>2>>>" + Build.VERSION.SDK_INT);
                                mRxPermissions.requestEachCombined(Manifest.permission.READ_EXTERNAL_STORAGE,
                                        Manifest.permission.WRITE_EXTERNAL_STORAGE).subscribe(new Consumer<Permission>() {
                                    @Override
                                    public void accept(Permission permission) {
                                        if (permission.granted) {
                                            CLog.i(TAG, "Build.VERSION.SDK_INT>>>2>>>importImage");
                                            importImage(mXRatio, mYRatio, mOutputWidth, mOutputHeight);
                                        } else if (permission.shouldShowRequestPermissionRationale) {
                                            getImagePermissionDenied(R.string.need_image_permission_denied);
                                        } else {
                                            CoolLED.toastSafe(CoolLED.getInstance().string(R.string.need_image_permission_denied_tips));
                                        }
                                    }
                                });
                            }
                        }
                    }, false);
        } else {
            importImage(mXRatio, mYRatio, mOutputWidth, mOutputHeight);
        }
    }

    private void getImagePermissionDenied(int id) {
        NoticeDialog.showDialog(this, id,
                new NoticeDialog.OnCancelListener() {
                    @Override
                    public void onCancelClick(NoticeDialog dialog) {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            CLog.i(TAG, "Build.VERSION.SDK_INT>>>1>>>" + Build.VERSION.SDK_INT);
                            mRxPermissions.requestEachCombined(Manifest.permission.READ_MEDIA_IMAGES).subscribe(new Consumer<Permission>() {
                                @Override
                                public void accept(Permission permission) {
                                    if (permission.granted) {
                                        CLog.i(TAG, "Build.VERSION.SDK_INT>>>1>>>importImage");
                                        importImage(mXRatio, mYRatio, mOutputWidth, mOutputHeight);
                                    } else if (permission.shouldShowRequestPermissionRationale) {
                                        getImagePermissionDenied(R.string.need_image_permission_denied);
                                    } else {
                                        CoolLED.toastSafe(CoolLED.getInstance().string(R.string.need_image_permission_denied_tips));
                                    }
                                }
                            });
                        } else {
                            CLog.i(TAG, "Build.VERSION.SDK_INT>>>2>>>" + Build.VERSION.SDK_INT);
                            mRxPermissions.requestEachCombined(Manifest.permission.READ_EXTERNAL_STORAGE,
                                    Manifest.permission.WRITE_EXTERNAL_STORAGE).subscribe(new Consumer<Permission>() {
                                @Override
                                public void accept(Permission permission) {
                                    if (permission.granted) {
                                        CLog.i(TAG, "Build.VERSION.SDK_INT>>>2>>>importImage");
                                        importImage(mXRatio, mYRatio, mOutputWidth, mOutputHeight);
                                    } else if (permission.shouldShowRequestPermissionRationale) {
                                        getImagePermissionDenied(R.string.need_image_permission_denied);
                                    } else {
                                        CoolLED.toastSafe(CoolLED.getInstance().string(R.string.need_image_permission_denied_tips));
                                    }
                                }
                            });
                        }
                    }
                }, new NoticeDialog.OnConfirmListener() {
                    @Override
                    public void onConfirmClick(NoticeDialog dialog) {

                    }
                }, false);
    }
}
