package com.jtkj.led1248.base;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.NonNull;


import com.jtkj.led1248.R;
import com.jtkj.library.widget.international.AppTextView;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * yfxiong
 * 时间    2020/7/15 16:16
 * 文件    CoolStrip
 * 描述
 */
public class TipsDialog extends Dialog {

    @BindView(R.id.tips_tv)
    AppTextView mTipsTv;
    int tipsId;

    public static void showDialog(Context context, int id) {
        new TipsDialog(context, id).show();
    }

    public TipsDialog(@NonNull Context context, int id) {
        super(context);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        tipsId = id;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.tips_dialog);
        ButterKnife.bind(this);
        initWindowParams();
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        mTipsTv.setTextById(tipsId);
    }

    private void initWindowParams() {
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setGravity(Gravity.CENTER);
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        }
    }
}
