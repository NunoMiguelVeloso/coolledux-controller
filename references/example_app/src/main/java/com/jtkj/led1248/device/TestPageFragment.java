package com.jtkj.led1248.device;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.jtkj.led1248.BuildConfig;
import com.jtkj.led1248.CoolLED;
import com.jtkj.led1248.R;
import com.jtkj.led1248.adapter.BaseAdapter;
import com.jtkj.led1248.base.BaseFragment;
import com.jtkj.led1248.databinding.RotateShowItemBinding;
import com.jtkj.led1248.databinding.TestPageFragmentBinding;
import com.jtlkj.sdktools.BorderMode;
import com.jtlkj.sdktools.BorderType;
import com.jtlkj.sdktools.CreateDataUtils;
import com.jtlkj.sdktools.FullColorType;
import com.jtlkj.sdktools.ImageUtils;
import com.jtlkj.sdktools.Jotus;
import com.jtlkj.sdktools.SdkLog;
import com.jtlkj.sdktools.TextShowMode;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * yfxiong
 * 时间    5/15/25 16:44
 * 文件    cooled1248
 * 描述
 */
public class TestPageFragment extends BaseFragment implements Jotus.ResponseListener, Jotus.SendDataListener {
    private static final String TAG = TestPageFragment.class.getSimpleName();

    TestPageFragmentBinding mBinding;
    MainActivity mMainActivity;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mMainActivity = (MainActivity) getActivity();
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mMainActivity = null;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        mBinding = TestPageFragmentBinding.inflate(inflater, container, false);
        return mBinding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView();
    }

    private void initView() {
        SdkLog.setIsDebug(BuildConfig.DEBUG);
        Jotus.getInstance().setResponseListener(this);
        Jotus.getInstance().setSendDataListener(this);
        Jotus.getInstance().init(CoolLED.getInstance());
        ImageUtils.initialize(CoolLED.getInstance());
        CreateDataUtils.getInstance().init(CoolLED.getInstance());

        mBinding.deviceIbt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMainActivity.switchDeviceFragment();
            }
        });

        mBinding.cb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                turnOnOrOffTest(isChecked);
            }
        });

        mBinding.passwordVerifyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String password = mBinding.passwordVerifyEt.getText().toString().trim();
                verifyPasswordTest(password);
            }
        });

        mBinding.passwordSetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String password = mBinding.passwordSetEt.getText().toString().trim();
                setPasswordTest(password);
            }
        });

        Glide.with(CoolLED.getInstance()).load(R.drawable.ic_dynamic_text_bg_2_test).into(mBinding.animationIv);
        mBinding.sendAnimationBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendAnimationTest();
            }
        });

        mBinding.graffitiIv.setBackgroundResource(R.drawable.ic_graffiti_test_image_test);
        mBinding.sendGraffitiBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendGraffitiTest();
            }
        });

        mBinding.customTextColorTestBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendCustomTextColorTest();
            }
        });


        mBinding.colorfulTextColorTestBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendColorfulTextColorTest();

            }
        });

        mBinding.multiProgramTestBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMultiProgramTest();
            }
        });

        mBinding.getDeviceinfoTestBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getDeviceInfoTest();
            }
        });


        mBinding.brightSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                mBinding.brightnessTv.setText(": " + (progress));
                setBrightTest(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        RotateShowAdapter mAdapter = new RotateShowAdapter(getActivity());
        mBinding.lv.setAdapter(mAdapter);
        mAdapter.addData(new RotateShowItem("No flip", 0));
        mAdapter.addData(new RotateShowItem("XY-Flip", 1));
        mAdapter.addData(new RotateShowItem("X-Flip", 2));
        mAdapter.addData(new RotateShowItem("Y-Flip", 3));
        mBinding.lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                mAdapter.setSelectedIndex(position);
                setFlipTest(mAdapter.getItem(position).action);
            }
        });
    }

    @Override
    public void sendData(byte[] data) {
        DeviceManager.getInstance().sendDataToDevice(data);
    }

    @Override
    public void onSendProgress(float progress) {
        DecimalFormat decimalFormat = new DecimalFormat("##%");
        String result = decimalFormat.format(progress);
        showLoading(result, true, true);
    }

    @Override
    public void onSendSuccess(Jotus.ActionResponse response) {
        if (response.getType() == Jotus.ActionResponse.VERIFY_PASSWORD) {
            if (response.isSuccess) {
                Toast.makeText(mMainActivity, "verify password success", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(mMainActivity, "verify password failed", Toast.LENGTH_SHORT).show();
            }
        } else if (response.getType() == Jotus.ActionResponse.SET_PASSWORD) {
            if (response.isSuccess) {
                Toast.makeText(mMainActivity, "set password success", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(mMainActivity, "set password failed", Toast.LENGTH_SHORT).show();
            }
        } else if (response.getType() == Jotus.ActionResponse.TURN_ON_DEVICE) {
            if (response.isSuccess) {
                Toast.makeText(mMainActivity, "turn on device success", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(mMainActivity, "turn on device failed", Toast.LENGTH_SHORT).show();
            }
        } else if (response.getType() == Jotus.ActionResponse.TURN_OFF_DEVICE) {
            if (response.isSuccess) {
                Toast.makeText(mMainActivity, "turn off device success", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(mMainActivity, "turn off device failed", Toast.LENGTH_SHORT).show();
            }
        } else if (response.getType() == Jotus.ActionResponse.SET_BRIGHTNESS) {
            if (response.isSuccess) {
                Toast.makeText(mMainActivity, "set  bright success", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(mMainActivity, "set  bright failed", Toast.LENGTH_SHORT).show();
            }
        } else if (response.getType() == Jotus.ActionResponse.SET_FLIP) {
            if (response.isSuccess) {
                Toast.makeText(mMainActivity, "set  flip success", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(mMainActivity, "set  flip failed", Toast.LENGTH_SHORT).show();
            }
        } else if (response.getType() == Jotus.ActionResponse.SEND_PROGRAM) {
            dismissLoading();
            if (response.isSuccess) {
                Toast.makeText(mMainActivity, "send program success", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(mMainActivity, "send program failed", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onSendFailed(int errorCode, Exception exception) {
        Toast.makeText(mMainActivity, "send program failed", Toast.LENGTH_SHORT).show();
    }

    private void turnOnOrOffTest(boolean isOn) {
        Jotus.getInstance().setDeviceState(isOn);
    }

    private void verifyPasswordTest(String password) {
        Jotus.getInstance().verifyPassword(password);
    }

    private void setPasswordTest(String password) {
        Jotus.getInstance().setPassword(password);
    }

    private void setBrightTest(int bright) {
        Jotus.getInstance().setBrightNess(bright);
    }

    private void setFlipTest(int value) {
        Jotus.getInstance().setFlip(value);
    }

    private void getDeviceInfoTest() {
        Jotus.getInstance().getDeviceInfo(new Jotus.DeviceInfoListener() {
            @Override
            public void onSuccess(Jotus.DeviceInfo info) {
//                Toast.makeText(mMainActivity, info.toString(), Toast.LENGTH_SHORT).show();
                showTipsDialog(info.toString());
            }

            @Override
            public void onFailed(int errorCode, Exception exception) {

                Toast.makeText(mMainActivity, "getDeviceInfo failed", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void sendAnimationTest() {
        showLoading(CoolLED.getInstance().string(R.string.sending), true, true);
        Jotus.getInstance().startSetProgram();
        Jotus.getInstance().setProGifImage(R.drawable.ic_dynamic_text_bg_2_test, 0, 0, DeviceManager.DEVICE_COLUMN, DeviceManager.DEVICE_ROW);
        Jotus.getInstance().finishSetProgram();
    }

    private void sendGraffitiTest() {
        showLoading(CoolLED.getInstance().string(R.string.sending), true, true);
        Jotus.getInstance().startSetProgram();
        Jotus.getInstance().setProStaticImage(R.drawable.ic_graffiti_test_image_test, 0, 0, DeviceManager.DEVICE_COLUMN, DeviceManager.DEVICE_ROW, 200, 2, TextShowMode.LEFT_CONTINUE);
        Jotus.getInstance().finishSetProgram();
    }

    private void sendCustomTextColorTest() {
        showLoading(CoolLED.getInstance().string(R.string.sending), true, true);
        Jotus.getInstance().startSetProgram();
        List<Jotus.TextItemInfo> textItemInfos = new ArrayList<>();
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "H", Color.RED));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "e", Color.GREEN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "l", Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "l", Color.WHITE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "o", Color.YELLOW));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, ",", Color.CYAN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "W", Color.WHITE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "o", Color.GREEN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "r", Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "l", Color.RED));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "d", Color.GREEN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "!", Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.EMOJI, R.drawable.emoji_fc_32_test0, null, Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.EMOJI, R.drawable.emoji_fc_32_test1, null, Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.EMOJI, R.drawable.emoji_fc_32_test2, null, Color.BLUE));
        Jotus.getInstance().setProTextWithDiyColor(textItemInfos,
                0,
                0,
                DeviceManager.DEVICE_COLUMN,
                DeviceManager.DEVICE_ROW,
                1,
                TextShowMode.LEFT_CONTINUE,
                255,
                2,
                DeviceManager.DEVICE_COLUMN,
                DeviceManager.DEVICE_ROW,
                true,
                0,
                BorderType.BORDER_TYPE_1,
                BorderMode.BORDER_MODE_1,
                127);

        Jotus.getInstance().finishSetProgram();
    }

    private void sendColorfulTextColorTest() {
        showLoading(CoolLED.getInstance().string(R.string.sending), true, true);
        Jotus.getInstance().startSetProgram();
        List<Jotus.TextItemInfo> textItemInfos = new ArrayList<>();
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "H", Color.RED));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "e", Color.GREEN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "l", Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "l", Color.WHITE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "o", Color.YELLOW));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, ",", Color.CYAN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "W", Color.WHITE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "o", Color.GREEN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "r", Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "l", Color.RED));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "d", Color.GREEN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "!", Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.EMOJI, R.drawable.emoji_fc_32_test0, null, Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.EMOJI, R.drawable.emoji_fc_32_test1, null, Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.EMOJI, R.drawable.emoji_fc_32_test2, null, Color.BLUE));
        Jotus.getInstance().setProTextWithFullColor(textItemInfos,
                0,
                0,
                DeviceManager.DEVICE_COLUMN,
                DeviceManager.DEVICE_ROW,
                1,
                TextShowMode.LEFT_CONTINUE,
                255,
                2,
                DeviceManager.DEVICE_COLUMN,
                DeviceManager.DEVICE_ROW,
                true,
                0,
                FullColorType.FULL_COLOR_1,
                127,
                BorderType.BORDER_TYPE_1,
                BorderMode.BORDER_MODE_1,
                127);
        Jotus.getInstance().finishSetProgram();
    }

    private void sendMultiProgramTest() {
        showLoading(CoolLED.getInstance().string(R.string.sending), true, true);
        Jotus.getInstance().startSetProgram();
        Jotus.getInstance().setProGifImage(R.drawable.ic_dynamic_text_bg_2_test, 0, 0, DeviceManager.DEVICE_COLUMN, DeviceManager.DEVICE_ROW);
        Jotus.getInstance().setProStaticImage(R.drawable.ic_graffiti_test_image_test, 0, 0, DeviceManager.DEVICE_COLUMN, DeviceManager.DEVICE_ROW, 0, 2, 1);

        List<Jotus.TextItemInfo> textItemInfos = new ArrayList<>();
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "H", Color.RED));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "e", Color.GREEN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "l", Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "l", Color.WHITE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "o", Color.YELLOW));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, ",", Color.CYAN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "W", Color.WHITE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "o", Color.GREEN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "r", Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "l", Color.RED));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "d", Color.GREEN));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.TEXT, -1, "!", Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.EMOJI, R.drawable.emoji_fc_32_test0, null, Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.EMOJI, R.drawable.emoji_fc_32_test1, null, Color.BLUE));
        textItemInfos.add(new Jotus.TextItemInfo(Jotus.TextItemInfo.EMOJI, R.drawable.emoji_fc_32_test2, null, Color.BLUE));
        Jotus.getInstance().setProTextWithDiyColor(textItemInfos,
                0,
                0,
                DeviceManager.DEVICE_COLUMN,
                DeviceManager.DEVICE_ROW,
                1,
                TextShowMode.LEFT_CONTINUE,
                255,
                2,
                DeviceManager.DEVICE_COLUMN,
                DeviceManager.DEVICE_ROW,
                true,
                0,
                BorderType.BORDER_TYPE_1,
                BorderMode.BORDER_MODE_1,
                127);

        Jotus.getInstance().setProTextWithFullColor(textItemInfos,
                0,
                0,
                DeviceManager.DEVICE_COLUMN,
                DeviceManager.DEVICE_ROW,
                1,
                TextShowMode.LEFT_CONTINUE,
                255,
                2,
                DeviceManager.DEVICE_COLUMN,
                DeviceManager.DEVICE_ROW,
                true,
                0,
                FullColorType.FULL_COLOR_1,
                127,
                BorderType.BORDER_TYPE_1,
                BorderMode.BORDER_MODE_1,
                127);

        Jotus.getInstance().finishSetProgram();

    }

    static class RotateShowAdapter extends BaseAdapter<RotateShowItem> {

        public RotateShowAdapter(Context context, List<RotateShowItem> data) {
            super(context, data);
        }

        public RotateShowAdapter(Context context) {
            super(context);
        }

        private int selectedIndex = -1;

        public void setSelectedIndex(int i) {
            selectedIndex = i;
            notifyDataSetChanged();
        }

        @Override
        public View getView(int i, View convertView, ViewGroup parent) {
            RotateShowItemBinding binding;
            if (convertView == null) {
                binding = RotateShowItemBinding.inflate(LayoutInflater.from(parent.getContext()), null, false);
                convertView = binding.getRoot();
                convertView.setTag(binding);
            } else {
                binding = (RotateShowItemBinding) convertView.getTag();
            }
            if (i == selectedIndex) {
                binding.iv.setVisibility(View.VISIBLE);
            } else {
                binding.iv.setVisibility(View.GONE);
            }
            RotateShowItem item = getItem(i);
            binding.tv.setText(item.title);
            return convertView;
        }
    }

    static class RotateShowItem {
        public String title;
        public int action;

        public RotateShowItem(String title, int action) {
            this.title = title;
            this.action = action;
        }
    }

}
