/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  android.text.TextUtils
 */
package com.jtlkj.sdktools;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.jtlkj.sdktools.BaseUtils;
import com.jtlkj.sdktools.ImageUtils;
import com.jtlkj.sdktools.SdkLog;
import com.jtlkj.sdktools.SendDataUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Jotus {
    private static final String TAG = Jotus.class.getSimpleName();
    public static volatile Jotus mInstance;
    Context mContext;
    public static int CoolleduxRemoteOTAVersion;
    public static int CoolleduxLocalOTAVersion;
    public static boolean isCoolleduxHardwareNeedForceUpgrade;
    public static boolean isCoolleduxHardwareUpdateSupported;
    public static String Coolledux_REMOTE_OTA_FILE_NAME;
    public static String Coolledux_REMOTE_OTA_FILE_URL;
    private static final int MAX_RETRY_TIMES_FOR_PACKAGE = 3;
    private static final int MAX_RETRY_TIMES_FOR_ALL = 3;
    private int mMaxRetryTimesForPackage = 3;
    private int mMaxRetryTimesForAll = 3;
    private int mSendIndex = 0;
    private boolean isMessageSuccess = false;
    private int mDeviceIndex = 0;
    public int mDeviceColumn = 64;
    public int mDeviceRow = 16;
    List<CoolleduxProgram> mCoolleduxProgramList;
    int mCoolleduxProgramIndex;
    int mCoolleduxProgramCount;
    SendDataUtils.DataResult mCoolleduxDataResult;
    List<List<String>> mCoolleduxProgramData = new ArrayList<List<String>>();
    SendDataListener mSendDataListener;
    ResponseListener mResponseListener;
    DeviceInfoListener mDeviceInfoListener;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Jotus getInstance() {
        if (null != mInstance) return mInstance;
        Class<Jotus> clazz = Jotus.class;
        synchronized (Jotus.class) {
            if (null != mInstance) return mInstance;
            mInstance = new Jotus();
            // ** MonitorExit[var0] (shouldn't be in output)
            return mInstance;
        }
    }

    public void init(Context context) {
        this.mContext = context;
    }

    public void setDeviceColumn(int column) {
        this.mDeviceColumn = column;
    }

    public void setDeviceRow(int row) {
        this.mDeviceRow = row;
    }

    public int getDeviceColumn() {
        return this.mDeviceColumn;
    }

    public int getDeviceRow() {
        return this.mDeviceRow;
    }

    public void setSendDataListener(SendDataListener listener) {
        this.mSendDataListener = listener;
    }

    public void setResponseListener(ResponseListener listener) {
        this.mResponseListener = listener;
    }

    public void setReceiveData(byte[] data) {
        List<String> strings;
        List<String> results;
        if (!TextUtils.isEmpty((CharSequence)SendDataUtils.bytesToHexString(data)) && null != (results = SendDataUtils.recoverData(strings = Arrays.asList(SendDataUtils.byteArraysToStringArrays(data)))) && results.size() > 0) {
            this.checkCoolLEDUXMessages(results);
        }
    }

    public void startSetProgram() {
        this.mCoolleduxProgramList = new ArrayList<CoolleduxProgram>();
    }

    public void addProgram(CoolleduxProgram program) {
        this.mCoolleduxProgramList.add(program);
    }

    public void finishSetProgram() {
        this.mCoolleduxProgramCount = this.mCoolleduxProgramList.size();
        this.mSendIndex = 0;
        this.mCoolleduxProgramIndex = 0;
        this.sendCoolleduxStartSendProgramData(this.mCoolleduxProgramList, this.mCoolleduxProgramIndex, this.mCoolleduxProgramCount);
    }

    public float getProgress(float progress) {
        float result = 0.0f;
        float tempResult = 0.0f;
        for (int i = 0; i < this.mCoolleduxProgramIndex; ++i) {
            tempResult += 1.0f;
        }
        result = (tempResult += progress) / (float)this.mCoolleduxProgramCount;
        return result;
    }

    public void setProGifImage(String locationUrl, int startRow, int startColumn, int showWidth, int showHeight) {
    }

    public void setProGifImage(int imageId, int startRow, int startColumn, int showWidth, int showHeight) {
        CoolleduxProgram program = new CoolleduxProgram();
        program.programType = 2;
        program.combinePrograms = new ArrayList<CoolleduxCombineProgram>();
        CoolleduxAnimationCombineProgram animationCombineProgram = new CoolleduxAnimationCombineProgram();
        animationCombineProgram.animationItem = new CoolleduxAnimationItem();
        animationCombineProgram.animationItem.animationProgramContent = new CoolleduxAnimationProgramContent();
        animationCombineProgram.animationItem.animationProgramContent.startRow = startRow;
        animationCombineProgram.animationItem.animationProgramContent.startColumn = startColumn;
        animationCombineProgram.animationItem.animationProgramContent.showWidth = showWidth;
        animationCombineProgram.animationItem.animationProgramContent.showHeight = showHeight;
        ImageUtils.DecoderAnimationItem decoderAnimationItem = ImageUtils.getAnimationItemWithColumnRow(imageId, showWidth, showHeight);
        animationCombineProgram.animationItem.animationProgramContent.speed = decoderAnimationItem.speed;
        animationCombineProgram.animationItem.animationProgramContent.listDrawItems = decoderAnimationItem.listDrawItems;
        program.combinePrograms.add(animationCombineProgram);
        this.addProgram(program);
    }

    public void setProStaticImage(int imageId, int startRow, int startColumn, int showWidth, int showHeight, int showSpeed, int stayTime, int mode) {
        CoolleduxProgram program = new CoolleduxProgram();
        program.programType = 1;
        program.combinePrograms = new ArrayList<CoolleduxCombineProgram>();
        CoolleduxGraffitiCombineProgram graffitiCombineProgram = new CoolleduxGraffitiCombineProgram();
        graffitiCombineProgram.graffitiItem = new CoolleduxGraffitiItem();
        graffitiCombineProgram.graffitiItem.graffitiProgramContent = new CoolleduxGraffitiProgramContent();
        graffitiCombineProgram.graffitiItem.graffitiProgramContent.startRow = startRow;
        graffitiCombineProgram.graffitiItem.graffitiProgramContent.startColumn = startColumn;
        graffitiCombineProgram.graffitiItem.graffitiProgramContent.showWidth = showWidth;
        graffitiCombineProgram.graffitiItem.graffitiProgramContent.showHeight = showHeight;
        graffitiCombineProgram.graffitiItem.graffitiProgramContent.mode = mode;
        graffitiCombineProgram.graffitiItem.graffitiProgramContent.speed = showSpeed;
        graffitiCombineProgram.graffitiItem.graffitiProgramContent.stayTime = stayTime;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        Bitmap bitmap = BitmapFactory.decodeResource((Resources)this.mContext.getResources(), (int)imageId, (BitmapFactory.Options)options);
        if (bitmap.getWidth() == showWidth && bitmap.getHeight() == showHeight) {
            graffitiCombineProgram.graffitiItem.graffitiProgramContent.drawItems = ImageUtils.getDrawItemsFromBitmap(bitmap);
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
        } else {
            Bitmap resultBitmapTemp = ImageUtils.resizeBitmapWithAspectRatio(bitmap, showWidth, showHeight);
            Bitmap resultBitmap = ImageUtils.getScaledBitmapWithColumnRow(resultBitmapTemp, showWidth, showHeight);
            graffitiCombineProgram.graffitiItem.graffitiProgramContent.drawItems = ImageUtils.getDrawItemsFromBitmap(resultBitmap);
            if (resultBitmapTemp != null && !resultBitmapTemp.isRecycled()) {
                resultBitmapTemp.recycle();
            }
            if (resultBitmap != null && !resultBitmap.isRecycled()) {
                resultBitmap.recycle();
            }
        }
        program.combinePrograms.add(graffitiCombineProgram);
        this.addProgram(program);
    }

    public void setProTextWithDiyColor(List<TextItemInfo> textItemInfos, int startRow, int startColumn, int showWidth, int showHeight, int textSpacing, int mode, int showSpeed, int stayTime, int movingSpacing, int textSize, boolean isBold, int rotate, int borderType, int borderMode, int borderSpeed) {
        ArrayList<BaseUtils.TextEmojiItem> textEmojis = new ArrayList<BaseUtils.TextEmojiItem>();
        for (TextItemInfo textItemInfo : textItemInfos) {
            BaseUtils.TextEmojiItem textEmojiItem = new BaseUtils.TextEmojiItem();
            if (textItemInfo.textType == 1) {
                textEmojiItem.text = textItemInfo.text;
                textEmojiItem.isText = true;
                textEmojiItem.color = textItemInfo.color;
                textEmojiItem.textSize = textSize;
                textEmojiItem.isBold = isBold;
                textEmojiItem.rotate = rotate;
            } else if (textItemInfo.textType == 2) {
                textEmojiItem.text = textItemInfo.text;
                textEmojiItem.imageId = textItemInfo.emojiImageId;
                textEmojiItem.isText = false;
                textEmojiItem.textSize = textSize;
                textEmojiItem.isBold = isBold;
                textEmojiItem.rotate = rotate;
            }
            textEmojis.add(textEmojiItem);
        }
        BaseUtils.TextEmojiItems textEmojiItems = new BaseUtils.TextEmojiItems();
        textEmojiItems.textEmojiItems = textEmojis;
        textEmojiItems.isBold = isBold;
        textEmojiItems.rotate = rotate;
        CoolleduxTextContentProgramContent mTextContentProgramContent = new CoolleduxTextContentProgramContent();
        mTextContentProgramContent.mode = mode;
        mTextContentProgramContent.textRotate = rotate;
        mTextContentProgramContent.isTextBold = isBold;
        mTextContentProgramContent.speed = showSpeed;
        mTextContentProgramContent.stayTime = stayTime;
        mTextContentProgramContent.moveSpace = movingSpacing;
        mTextContentProgramContent.startRow = startRow;
        mTextContentProgramContent.startColumn = startColumn;
        mTextContentProgramContent.showHeight = showHeight;
        mTextContentProgramContent.showWidth = showWidth;
        mTextContentProgramContent.textSize = textSize;
        mTextContentProgramContent.textSpacing = textSpacing;
        mTextContentProgramContent.textEmojiItems = textEmojiItems;
        CoolleduxTextCustomColorProgramContent mTextCustomColorProgramContent = new CoolleduxTextCustomColorProgramContent();
        mTextCustomColorProgramContent.textEmojiItems = textEmojiItems;
        mTextCustomColorProgramContent.mode = mTextContentProgramContent.mode;
        mTextCustomColorProgramContent.startColumn = mTextContentProgramContent.startColumn;
        mTextCustomColorProgramContent.startRow = mTextContentProgramContent.startRow;
        mTextCustomColorProgramContent.showHeight = mTextContentProgramContent.showHeight;
        mTextCustomColorProgramContent.showWidth = mTextContentProgramContent.showWidth;
        mTextCustomColorProgramContent.stayTime = mTextContentProgramContent.stayTime;
        mTextCustomColorProgramContent.speed = mTextContentProgramContent.speed;
        mTextCustomColorProgramContent.isAutoTextSize = mTextContentProgramContent.isAutoTextSize;
        mTextCustomColorProgramContent.textSize = mTextContentProgramContent.textSize;
        mTextCustomColorProgramContent.textSpacing = mTextContentProgramContent.textSpacing;
        mTextCustomColorProgramContent.moveSpace = mTextContentProgramContent.moveSpace;
        CoolleduxFrameProgramContent mFrameItem = null;
        if (borderType > 0) {
            mFrameItem = new CoolleduxFrameProgramContent();
            mFrameItem.frameType = borderType;
            mFrameItem.frameShowType = borderMode;
            mFrameItem.speed = borderSpeed;
            mFrameItem.startRow = startRow;
            mFrameItem.startColumn = startColumn;
            mFrameItem.showHeight = showHeight;
            mFrameItem.showWidth = showWidth;
        }
        CoolleduxTextCombineProgram mTextCombineProgram = new CoolleduxTextCombineProgram();
        mTextCombineProgram.textItem = new CoolleduxTextItem();
        if (null != mTextCustomColorProgramContent) {
            mTextCombineProgram.textItem.textCustomColorProgramContent = mTextCustomColorProgramContent;
        }
        if (null != mTextContentProgramContent) {
            mTextCombineProgram.textItem.textContentProgramContent = mTextContentProgramContent;
        }
        if (null != mFrameItem) {
            mTextCombineProgram.textItem.frameItem = mFrameItem;
        }
        CoolleduxProgram program = new CoolleduxProgram();
        program.combinePrograms = new ArrayList<CoolleduxCombineProgram>();
        program.combinePrograms.add(mTextCombineProgram);
        this.addProgram(program);
    }

    public void setProTextWithFullColor(List<TextItemInfo> textItemInfos, int startRow, int startColumn, int showWidth, int showHeight, int textSpacing, int mode, int showSpeed, int stayTime, int movingSpacing, int textSize, boolean isBold, int rotate, int colorfulType, int colorfulSpeed, int borderType, int borderMode, int borderSpeed) {
        ArrayList<BaseUtils.TextEmojiItem> textEmojis = new ArrayList<BaseUtils.TextEmojiItem>();
        for (TextItemInfo textItemInfo : textItemInfos) {
            BaseUtils.TextEmojiItem textEmojiItem = new BaseUtils.TextEmojiItem();
            if (textItemInfo.textType == 1) {
                textEmojiItem.text = textItemInfo.text;
                textEmojiItem.isText = true;
                textEmojiItem.color = textItemInfo.color;
                textEmojiItem.textSize = textSize;
                textEmojiItem.isBold = isBold;
                textEmojiItem.rotate = rotate;
            } else if (textItemInfo.textType == 2) {
                textEmojiItem.text = textItemInfo.text;
                textEmojiItem.imageId = textItemInfo.emojiImageId;
                textEmojiItem.isText = false;
                textEmojiItem.textSize = textSize;
                textEmojiItem.isBold = isBold;
                textEmojiItem.rotate = rotate;
            }
            textEmojis.add(textEmojiItem);
        }
        BaseUtils.TextEmojiItems textEmojiItems = new BaseUtils.TextEmojiItems();
        textEmojiItems.textEmojiItems = textEmojis;
        textEmojiItems.isBold = isBold;
        textEmojiItems.rotate = rotate;
        CoolleduxTextContentProgramContent mTextContentProgramContent = new CoolleduxTextContentProgramContent();
        mTextContentProgramContent.mode = mode;
        mTextContentProgramContent.textRotate = rotate;
        mTextContentProgramContent.isTextBold = isBold;
        mTextContentProgramContent.speed = showSpeed;
        mTextContentProgramContent.stayTime = stayTime;
        mTextContentProgramContent.moveSpace = movingSpacing;
        mTextContentProgramContent.startRow = startRow;
        mTextContentProgramContent.startColumn = startColumn;
        mTextContentProgramContent.showHeight = showHeight;
        mTextContentProgramContent.showWidth = showWidth;
        mTextContentProgramContent.textSize = textSize;
        mTextContentProgramContent.textSpacing = textSpacing;
        mTextContentProgramContent.textEmojiItems = textEmojiItems;
        CoolleduxTextAutoColorProgramContent mTextAutoColorProgramContent = new CoolleduxTextAutoColorProgramContent();
        mTextAutoColorProgramContent.autoColorType = colorfulType;
        mTextAutoColorProgramContent.speed = colorfulSpeed;
        mTextAutoColorProgramContent.startRow = mTextContentProgramContent.startRow;
        mTextAutoColorProgramContent.startColumn = mTextContentProgramContent.startColumn;
        mTextAutoColorProgramContent.showHeight = mTextContentProgramContent.showHeight;
        mTextAutoColorProgramContent.showWidth = mTextContentProgramContent.showWidth;
        CoolleduxFrameProgramContent mFrameItem = null;
        if (borderType > 0) {
            mFrameItem = new CoolleduxFrameProgramContent();
            mFrameItem.frameType = borderType;
            mFrameItem.frameShowType = borderMode;
            mFrameItem.speed = borderSpeed;
            mFrameItem.startRow = startRow;
            mFrameItem.startColumn = startColumn;
            mFrameItem.showHeight = showHeight;
            mFrameItem.showWidth = showWidth;
        }
        CoolleduxTextCombineProgram mTextCombineProgram = new CoolleduxTextCombineProgram();
        mTextCombineProgram.textItem = new CoolleduxTextItem();
        if (null != mTextAutoColorProgramContent) {
            mTextCombineProgram.textItem.textAutoColorProgramContent = mTextAutoColorProgramContent;
        }
        if (null != mTextContentProgramContent) {
            mTextCombineProgram.textItem.textContentProgramContent = mTextContentProgramContent;
        }
        if (null != mFrameItem) {
            mTextCombineProgram.textItem.frameItem = mFrameItem;
        }
        CoolleduxProgram program = new CoolleduxProgram();
        program.combinePrograms = new ArrayList<CoolleduxCombineProgram>();
        program.combinePrograms.add(mTextCombineProgram);
        this.addProgram(program);
    }

    private void checkCoolLEDUXMessages(List<String> results) {
        int response;
        SdkLog.i(TAG, "checkCoolLEDUXMessages>>>" + results);
        int actionTypeValue = Integer.parseInt(results.get(0), 16);
        try {
            if (actionTypeValue == Integer.parseInt("02", 16)) {
                response = Integer.parseInt(results.get(1), 16);
                if (response == 0) {
                    SdkLog.i(TAG, "response == 0>>>send startCoolleduxProgramData>>>(response == 0need send from 0 package)>>>mSendIndex>>>" + this.mSendIndex + ">>>mCoolleduxProgramIndex>>>" + this.mCoolleduxProgramIndex);
                    this.mMaxRetryTimesForPackage = 3;
                    this.mMaxRetryTimesForAll = 3;
                    this.sendCooleduxProgramData(this.mSendIndex);
                } else if (response == 1) {
                    float progress;
                    SdkLog.i(TAG, "response == 1>>>sendCoolleduxProgramData>>>(response == 1 no need send from package)>>>mSendIndex>>>" + this.mSendIndex + ">>>mCoolleduxProgramIndex>>>" + this.mCoolleduxProgramIndex);
                    if (this.mCoolleduxProgramIndex == this.mCoolleduxProgramCount - 1) {
                        SdkLog.i(TAG, "send to not the last device (mDeviceIndex /= (mSendDataEnableMap.size() - 1))>>>(response == 1)");
                        progress = 1.0f;
                        this.updateSendProgramProgress(this.getProgress(progress));
                        this.mMaxRetryTimesForPackage = 3;
                        this.mMaxRetryTimesForAll = 3;
                        this.isMessageSuccess = true;
                        ++this.mDeviceIndex;
                        this.mCoolleduxProgramIndex = 0;
                        this.mSendIndex = 0;
                        this.isMessageSuccess = false;
                        this.sendProgramSuccess(true);
                        SdkLog.i(TAG, "sendingData to the next device from 0 program and 0 package>>>mSendIndex>>> " + this.mSendIndex + ">>>mCoolleduxProgramIndex>>>" + this.mCoolleduxProgramIndex);
                    } else {
                        SdkLog.i(TAG, "mCoolleduxProgramIndex /= (mCoolleduxProgramCount - 1)>>>sendNextProgramData");
                        progress = 1.0f;
                        this.updateSendProgramProgress(this.getProgress(progress));
                        this.mMaxRetryTimesForPackage = 3;
                        this.mMaxRetryTimesForAll = 3;
                        this.isMessageSuccess = true;
                        this.mSendIndex = 0;
                        ++this.mCoolleduxProgramIndex;
                        this.isMessageSuccess = false;
                        SdkLog.i(TAG, "sendingData from next program>>>SendIndex>>>" + this.mSendIndex);
                        this.sendCoolleduxStartSendProgramData(this.mCoolleduxProgramList, this.mCoolleduxProgramIndex, this.mCoolleduxProgramCount);
                    }
                }
            }
        }
        catch (Exception exception) {
            this.sendProgramError(-1, exception);
        }
        try {
            if (actionTypeValue == Integer.parseInt("03", 16)) {
                response = Integer.parseInt(results.get(4), 16);
                String indexString = results.get(2) + results.get(3);
                this.mSendIndex = Integer.parseInt(indexString, 16);
                SdkLog.i(TAG, "response>>>" + response + ">>>mSendIndex>>>" + this.mSendIndex);
                if (response == 0) {
                    float progress;
                    SdkLog.i(TAG, "mSendIndex>>>" + this.mSendIndex + ">>>mCoolleduxProgramData.size()>>>" + this.mCoolleduxProgramData.size() + ">>>mCoolleduxProgramIndex>>>" + this.mCoolleduxProgramIndex + ">>>mCoolleduxProgramCount>>>" + this.mCoolleduxProgramCount);
                    if (this.mSendIndex == this.mCoolleduxProgramData.size() - 1) {
                        SdkLog.i(TAG, "send data to the last package success>>>(mSendIndex == (mCoolleduxProgramData.size() - 1))>>" + (this.mCoolleduxProgramData.size() - 1));
                        if (this.mCoolleduxProgramIndex == this.mCoolleduxProgramCount - 1) {
                            SdkLog.i(TAG, "send to not the  last device (mDeviceIndex /= (mSendDataEnableMap.size() - 1))");
                            progress = 1.0f;
                            this.updateSendProgramProgress(this.getProgress(progress));
                            this.isMessageSuccess = true;
                            this.mMaxRetryTimesForPackage = 3;
                            this.mMaxRetryTimesForAll = 3;
                            ++this.mDeviceIndex;
                            this.mCoolleduxProgramIndex = 0;
                            this.mSendIndex = 0;
                            this.isMessageSuccess = true;
                            this.sendProgramSuccess(true);
                            SdkLog.i(TAG, "send data to the next device from 0 program and 0 package>>>mSendIndex>>> " + this.mSendIndex + ">>>mCoolleduxProgramIndex>>>" + this.mCoolleduxProgramIndex);
                        } else {
                            progress = 1.0f;
                            this.updateSendProgramProgress(this.getProgress(progress));
                            SdkLog.i(TAG, "send data to  not  the last program (mCoolleduxProgramIndex /= (mCoolleduxProgramCount - 1)))");
                            this.mMaxRetryTimesForPackage = 3;
                            this.mMaxRetryTimesForAll = 3;
                            ++this.mCoolleduxProgramIndex;
                            this.mSendIndex = 0;
                            SdkLog.i(TAG, "sendingData to the next program from 0package>>>mSendIndex>>> " + this.mSendIndex + ">>>mCoolleduxProgramIndex>>>" + this.mCoolleduxProgramIndex);
                            this.sendCoolleduxStartSendProgramData(this.mCoolleduxProgramList, this.mCoolleduxProgramIndex, this.mCoolleduxProgramCount);
                        }
                    } else {
                        progress = (float)(this.mSendIndex + 1) / (float)this.mCoolleduxProgramData.size();
                        this.updateSendProgramProgress(this.getProgress(progress));
                        SdkLog.i(TAG, "sendingData>>>continue to send from the next package>>>mSendIndex>>>" + this.mSendIndex + ">>>mCoolleduxProgramIndex>>>" + this.mCoolleduxProgramIndex);
                        this.mMaxRetryTimesForPackage = 3;
                        this.mMaxRetryTimesForAll = 3;
                        ++this.mSendIndex;
                        this.sendCooleduxProgramData(this.mSendIndex);
                    }
                } else if (response == 1) {
                    SdkLog.i(TAG, "response == 1>>>DEVICE_SEND_SEND_ERROR>>>checkRetryTimesSendProgramDataForCoolLEDUX>>>1");
                    this.sendProgramError(response, null);
                } else if (response == 2) {
                    SdkLog.i(TAG, "response == 2>>>DEVICE_ERROR");
                    this.sendProgramError(response, null);
                } else if (response == 3) {
                    SdkLog.i(TAG, "response == 3>>>DATA_ERROR");
                    this.sendProgramError(response, null);
                } else {
                    SdkLog.i(TAG, "response ==" + response + ">>>DEVICE_SEND_UNKNOWN_ERROR");
                    this.sendProgramError(response, null);
                }
            }
        }
        catch (Exception exception) {
            this.sendProgramError(-1, exception);
        }
        try {
            if (actionTypeValue == Integer.parseInt("0d", 16)) {
                int responseValue = Integer.parseInt(results.get(1), 16);
                ActionResponse actionResponse = new ActionResponse();
                actionResponse.type = ActionResponse.VERIFY_PASSWORD;
                if (responseValue == 0) {
                    actionResponse.isSuccess = true;
                    SdkLog.i(TAG, "VerifyPassword>>success>>>");
                } else {
                    actionResponse.isSuccess = false;
                    SdkLog.i(TAG, "VerifyPassword>>failure>>>");
                }
                if (null != this.mResponseListener) {
                    this.mResponseListener.onSendSuccess(actionResponse);
                }
            } else if (actionTypeValue == Integer.parseInt("0e", 16)) {
                int responseValue = Integer.parseInt(results.get(1), 16);
                ActionResponse actionResponse = new ActionResponse();
                actionResponse.type = ActionResponse.SET_PASSWORD;
                if (responseValue == 0) {
                    actionResponse.isSuccess = true;
                    SdkLog.i(TAG, "SetPassword>>success>>>");
                } else {
                    actionResponse.isSuccess = false;
                    SdkLog.i(TAG, "SetPassword>>failure>>>");
                }
                if (null != this.mResponseListener) {
                    this.mResponseListener.onSendSuccess(actionResponse);
                }
            } else if (actionTypeValue == Integer.parseInt("04", 16)) {
                SdkLog.i(TAG, "setBright>>success>>>");
                int brightNess = Integer.parseInt(results.get(1), 16);
                ActionResponse actionResponse = new ActionResponse();
                actionResponse.type = ActionResponse.SET_BRIGHTNESS;
                actionResponse.isSuccess = true;
                if (null != this.mResponseListener) {
                    this.mResponseListener.onSendSuccess(actionResponse);
                }
            } else if (actionTypeValue == Integer.parseInt("05", 16)) {
                SdkLog.i(TAG, "turnOnOrTurnOffDevice>>success>>>");
                int switchResult = Integer.parseInt(results.get(1), 16);
                boolean isSwitchOnOff = false;
                if (switchResult == 0) {
                    isSwitchOnOff = false;
                } else if (switchResult == 1) {
                    isSwitchOnOff = true;
                }
                ActionResponse actionResponse = new ActionResponse();
                actionResponse.type = isSwitchOnOff ? ActionResponse.TURN_ON_DEVICE : ActionResponse.TURN_OFF_DEVICE;
                actionResponse.isSuccess = true;
                if (null != this.mResponseListener) {
                    SdkLog.i(TAG, "turnOnOrTurnOffDevice>>not  null>>>");
                    this.mResponseListener.onSendSuccess(actionResponse);
                } else {
                    SdkLog.i(TAG, "turnOnOrTurnOffDevice>>null>>>");
                }
            } else if (actionTypeValue == Integer.parseInt("0c", 16)) {
                SdkLog.i(TAG, "setFLip>>success>>>");
                int flip = Integer.parseInt(results.get(1), 16);
                ActionResponse actionResponse = new ActionResponse();
                actionResponse.type = ActionResponse.SET_FLIP;
                actionResponse.isSuccess = true;
                if (null != this.mResponseListener) {
                    this.mResponseListener.onSendSuccess(actionResponse);
                }
            } else if (actionTypeValue == Integer.parseInt("1f", 16)) {
                int switchState = Integer.parseInt(results.get(1), 16);
                int brightNess = Integer.parseInt(results.get(2), 16);
                int flip = Integer.parseInt(results.get(3), 16);
                int localMicSupported = Integer.parseInt(results.get(4), 16);
                int localMicOnOff = Integer.parseInt(results.get(5), 16);
                int localMicMode = Integer.parseInt(results.get(6), 16);
                int showDeviceId = Integer.parseInt(results.get(7), 16);
                int maxProgramNumber = Integer.parseInt(results.get(8), 16);
                int remoteEnable = Integer.parseInt(results.get(9), 16);
                DeviceInfo deviceInfo = new DeviceInfo();
                deviceInfo.switchState = switchState;
                deviceInfo.brightNess = brightNess;
                deviceInfo.flip = flip;
                deviceInfo.localMicSupported = localMicSupported;
                deviceInfo.localMicOnOff = localMicOnOff;
                deviceInfo.localMicMode = localMicMode;
                deviceInfo.showDeviceId = showDeviceId;
                deviceInfo.maxProgramNumber = maxProgramNumber;
                deviceInfo.remoteEnable = remoteEnable;
                if (null != this.mDeviceInfoListener) {
                    this.mDeviceInfoListener.onSuccess(deviceInfo);
                }
            }
        }
        catch (Exception exception) {
            SdkLog.i(TAG, "exception>>>" + exception.getMessage());
        }
    }

    public void sendCoolleduxStartSendProgramData(List<CoolleduxProgram> coolleduxProgramList, int coolleduxProgramIndex, int coolleduxProgramCount) {
        SdkLog.i(TAG, "sendCoolleduxStartSendProgramData>>>coolleduxProgramIndex>>>" + coolleduxProgramIndex + "coolleduxProgramCount>>>" + coolleduxProgramCount);
        this.isMessageSuccess = false;
        this.mMaxRetryTimesForAll = 3;
        this.mMaxRetryTimesForPackage = 3;
        this.mCoolleduxProgramIndex = coolleduxProgramIndex;
        this.mCoolleduxDataResult = SendDataUtils.getDataResult(coolleduxProgramList.get(coolleduxProgramIndex), coolleduxProgramIndex, coolleduxProgramCount);
        if (null == this.mCoolleduxDataResult) {
            return;
        }
        if (null != this.mCoolleduxDataResult.beginDataForProgram && null != this.mCoolleduxDataResult.dataForProgram) {
            this.mCoolleduxProgramData.clear();
            this.mCoolleduxProgramData.addAll(this.mCoolleduxDataResult.dataForProgram);
            SdkLog.i(TAG, "sendCoolleduxStartSendProgramData>>>mCoolleduxProgramData size>>>" + this.mCoolleduxProgramData.size() + ">>>mCoolleduxDataResult.beginDataForProgram>>>" + this.mCoolleduxDataResult.beginDataForProgram.toString());
            this.sendData(this.mCoolleduxDataResult.beginDataForProgram);
        } else {
            SdkLog.i(TAG, "sendCoolleduxStartSendProgramData>>error>>>");
        }
    }

    private void sendCooleduxProgramData(int sendIndex) {
        SdkLog.i(TAG, "sendCooleduxProgramData>>>sendIndex>>>" + sendIndex);
        if (sendIndex < this.mCoolleduxProgramData.size()) {
            SdkLog.i(TAG, "sendCooleduxProgramData>>>coolleduxProgram index>>>" + sendIndex + ">>>mCoolleduxProgramData size>>>" + this.mCoolleduxProgramData.size());
            SdkLog.i(TAG, "sendCooleduxProgramData>>>sendIndex>>>" + sendIndex + ">>>mCoolleduxProgramData package data>>>" + this.mCoolleduxProgramData.get(sendIndex).toString());
            this.sendData(this.mCoolleduxProgramData.get(sendIndex));
        }
    }

    public void verifyPassword(String password) {
        List<String> data = SendDataUtils.getCheckPasswordData(password);
        this.sendData(data);
    }

    public void setPassword(String password) {
        List<String> data = SendDataUtils.getSetPasswordData(password);
        this.sendData(data);
    }

    public void setDeviceState(boolean isTurnOn) {
        if (isTurnOn) {
            this.turnOn();
        } else {
            this.turnOff();
        }
    }

    public void turnOn() {
        List<String> data = SendDataUtils.getSwitchData(true);
        this.sendData(data);
    }

    public void turnOff() {
        List<String> data = SendDataUtils.getSwitchData(false);
        this.sendData(data);
    }

    public void setBrightNess(int value) {
        List<String> data = SendDataUtils.getSetBrightness(value);
        this.sendData(data);
    }

    public void setFlip(int value) {
        List<String> data = SendDataUtils.setRotate(value);
        this.sendData(data);
    }

    public void getDeviceInfo(DeviceInfoListener listener) {
        this.mDeviceInfoListener = listener;
        List<String> data = SendDataUtils.getDeviceInfo();
        this.sendData(data);
    }

    public void sendData(List<String> data) {
        if (null != this.mSendDataListener) {
            this.mSendDataListener.sendData(SendDataUtils.fromListStringToByteArray(data));
        }
    }

    public void sendProgramError(int errorCode, Exception exception) {
        if (null != this.mResponseListener) {
            this.mResponseListener.onSendFailed(errorCode, exception);
        }
    }

    public void sendProgramSuccess(boolean isSuccess) {
        if (null != this.mResponseListener) {
            ActionResponse actionResponse = new ActionResponse();
            actionResponse.type = ActionResponse.SEND_PROGRAM;
            actionResponse.isSuccess = isSuccess;
            this.mResponseListener.onSendSuccess(actionResponse);
        }
    }

    public void updateSendProgramProgress(float progress) {
        if (null != this.mResponseListener) {
            this.mResponseListener.onSendProgress(progress);
        }
    }

    static {
        CoolleduxRemoteOTAVersion = -1;
        CoolleduxLocalOTAVersion = -1;
        isCoolleduxHardwareNeedForceUpgrade = false;
        isCoolleduxHardwareUpdateSupported = false;
        Coolledux_REMOTE_OTA_FILE_NAME = "";
        Coolledux_REMOTE_OTA_FILE_URL = "";
    }

    public static interface SendDataListener {
        public void sendData(byte[] var1);
    }

    public static interface ResponseListener {
        public void onSendProgress(float var1);

        public void onSendSuccess(ActionResponse var1);

        public void onSendFailed(int var1, Exception var2);
    }

    public static class CoolleduxProgram
    implements Serializable,
    Comparable<CoolleduxProgram> {
        private static final long serialVersionUID = 1730194530135713354L;
        public int programType = 3;
        public int selectedNumber = -1;
        public boolean isSelected = false;
        public String title;
        public List<CoolleduxCombineProgram> combinePrograms;
        public int templateType;
        public int showCount = 1;

        public int getContentNumber() {
            int contentNumber = 0;
            for (CoolleduxCombineProgram combineProgram : this.combinePrograms) {
                contentNumber += combineProgram.getContentNumber();
            }
            return contentNumber;
        }

        public CoolleduxProgram copy() {
            CoolleduxProgram outer = null;
            try {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ObjectOutputStream oos = new ObjectOutputStream(baos);
                oos.writeObject(this);
                ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
                ObjectInputStream ois = new ObjectInputStream(bais);
                outer = (CoolleduxProgram)ois.readObject();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            return outer;
        }

        public String toString() {
            return "CoolleduxProgram{title='" + this.title + '\'' + ", combinePrograms=" + this.combinePrograms + ", contentNumber=" + this.getContentNumber() + ", templateType=" + this.templateType + ", showCount=" + this.showCount + '}';
        }

        @Override
        public int compareTo(CoolleduxProgram program) {
            return this.selectedNumber - program.selectedNumber;
        }
    }

    public static abstract class CoolleduxCombineProgram {
        public static final int GRAFFITI = 1;
        public static final int ANIMATION = 2;
        public static final int TEXT = 3;
        public static final int FRAME = 4;
        public static final int TEXT_PATTERN = 5;
        public static final int DATE = 6;
        public static final int CLOCK = 7;
        public static final int TIMECOUNT = 8;
        public static final int SCOREBOARD = 10;
        public static final int TIMER_SWITCH = 11;
        public static final int ALARM_CLOCK = 12;
        public static final int REMINDER = 13;
        public static final int DYNAMIC_TEXT = 14;

        public abstract int getType();

        public abstract int getContentNumber();
    }

    public static class CoolleduxAnimationCombineProgram
    extends CoolleduxCombineProgram
    implements Serializable {
        private static final long serialVersionUID = 9185672770969462747L;
        public CoolleduxAnimationItem animationItem;
        public String locationImageUrl;

        @Override
        public int getContentNumber() {
            return this.animationItem.getContentNumber();
        }

        @Override
        public int getType() {
            return 2;
        }

        public String toString() {
            return "CoolleduxAnimationCombineProgram{animationItem=" + this.animationItem + ", contentNumber=" + this.getContentNumber() + ", type=" + this.getType() + '}';
        }
    }

    public static class CoolleduxAnimationItem
    implements Serializable {
        private static final long serialVersionUID = 7110186157270359080L;
        public CoolleduxAnimationProgramContent animationProgramContent;

        public int getContentNumber() {
            return 1;
        }

        public String toString() {
            return "CoolleduxAnimationItem{animationProgramContent=" + this.animationProgramContent + ", contentNumber=" + this.getContentNumber() + '}';
        }
    }

    public static class CoolleduxAnimationProgramContent
    implements Serializable {
        private static final long serialVersionUID = 784323015131679398L;
        public int layerType = 1;
        public int startRow = 0;
        public int startColumn = 0;
        public int showHeight = 16;
        public int showWidth = 96;
        public int speed = 1000;
        public List<List<BaseUtils.DrawItem>> listDrawItems;
        public List<Integer> delays;

        public String toString() {
            return "CoolleduxAnimationProgramContent{layerType=" + this.layerType + ", startRow=" + this.startRow + ", startColumn=" + this.startColumn + ", showHeight=" + this.showHeight + ", showWidth=" + this.showWidth + ", speed=" + this.speed + ", listDrawItems=" + this.listDrawItems + '}';
        }
    }

    public static class CoolleduxGraffitiCombineProgram
    extends CoolleduxCombineProgram
    implements Serializable {
        private static final long serialVersionUID = -3107167226692447184L;
        public CoolleduxGraffitiItem graffitiItem;
        public String locationImageUrl;

        @Override
        public int getContentNumber() {
            return this.graffitiItem.getContentNumber();
        }

        @Override
        public int getType() {
            return 1;
        }

        public String toString() {
            return "CoolleduxGraffitiCombineProgram{graffitiItem=" + this.graffitiItem + ", contentNumber=" + this.getContentNumber() + ", type=" + this.getType() + '}';
        }
    }

    public static class CoolleduxGraffitiItem
    implements Serializable {
        private static final long serialVersionUID = -9073817119958897155L;
        public CoolleduxGraffitiProgramContent graffitiProgramContent;

        public int getContentNumber() {
            return 1;
        }

        public String toString() {
            return "CoolleduxGraffitiItem{graffitiProgramContent=" + this.graffitiProgramContent + ", contentNumber=" + this.getContentNumber() + '}';
        }
    }

    public static class CoolleduxGraffitiProgramContent
    implements Serializable {
        private static final long serialVersionUID = -1388590370974086898L;
        public int layerType = 1;
        public int startRow = 0;
        public int startColumn = 0;
        public int showHeight = 16;
        public int showWidth = 96;
        public int mode = 2;
        public int speed = 255;
        public int stayTime = 3;
        public List<BaseUtils.DrawItem> drawItems;

        public String toString() {
            return "CoolleduxGraffitiProgramContent{layerType=" + this.layerType + ", startRow=" + this.startRow + ", startColumn=" + this.startColumn + ", showHeight=" + this.showHeight + ", showWidth=" + this.showWidth + ", mode=" + this.mode + ", speed=" + this.speed + ", stayTime=" + this.stayTime + ", listDrawItems=" + this.drawItems + '}';
        }
    }

    public static class TextItemInfo {
        public static final int TEXT = 1;
        public static final int EMOJI = 2;
        public int textType;
        public int emojiImageId;
        public String text;
        public int color = -65536;

        public TextItemInfo(int textType, int emojiImageId, String text, int color) {
            this.textType = textType;
            this.emojiImageId = emojiImageId;
            this.text = text;
            this.color = color;
        }
    }

    public static class CoolleduxTextContentProgramContent
    implements Serializable {
        private static final long serialVersionUID = 463919237986032151L;
        public String content;
        public int layerType = 1;
        public int startRow = 0;
        public int startColumn = 0;
        public int showHeight = 32;
        public int showWidth = 128;
        public int mode = 2;
        public int speed = 255;
        public int stayTime = 3;
        public int moveSpace;
        public boolean isTextBold = true;
        public int textRotate = 0;
        public boolean isAutoTextSize = true;
        public int textSize = 32;
        public int textSpacing = 1;
        public BaseUtils.TextEmojiItems textEmojiItems;

        public String toString() {
            return "CoolleduxTextContentProgramContent{content='" + this.content + '\'' + ", layerType=" + this.layerType + ", startRow=" + this.startRow + ", startColumn=" + this.startColumn + ", showHeight=" + this.showHeight + ", showWidth=" + this.showWidth + ", mode=" + this.mode + ", showCount=" + this.speed + ", stayTime=" + this.stayTime + ", isTextBold=" + this.isTextBold + ", textRotate=" + this.textRotate + ", isAutoTextSize=" + this.isAutoTextSize + ", textSize=" + this.textSize + ", textSpacing=" + this.textSpacing + '}';
        }

        public CoolleduxTextContentProgramContent copy() {
            CoolleduxTextContentProgramContent outer = null;
            try {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ObjectOutputStream oos = new ObjectOutputStream(baos);
                oos.writeObject(this);
                ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
                ObjectInputStream ois = new ObjectInputStream(bais);
                outer = (CoolleduxTextContentProgramContent)ois.readObject();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            return outer;
        }
    }

    public static class CoolleduxTextCustomColorProgramContent
    implements Serializable {
        private static final long serialVersionUID = 1398649730561307279L;
        public String content;
        public int startRow = 0;
        public int startColumn = 0;
        public int showHeight = 32;
        public int showWidth = 128;
        public int moveSpace;
        public int mode = 2;
        public int speed = 255;
        public int stayTime = 3;
        public int textNumber;
        public boolean isAutoTextSize;
        public int textSize = 32;
        public int textSpacing = 1;
        public BaseUtils.TextEmojiItems textEmojiItems;

        public String toString() {
            return "CoolleduxTextCustomColorProgramContent{content='" + this.content + '\'' + ", startRow=" + this.startRow + ", startColumn=" + this.startColumn + ", showHeight=" + this.showHeight + ", showWidth=" + this.showWidth + ", mode=" + this.mode + ", speed=" + this.speed + ", stayTime=" + this.stayTime + ", textNumber=" + this.textNumber + ", isAutoTextSize=" + this.isAutoTextSize + ", textSize=" + this.textSize + ", textSpacing=" + this.textSpacing + ", textEmojiItems=" + this.textEmojiItems + '}';
        }

        public CoolleduxTextCustomColorProgramContent copy() {
            CoolleduxTextCustomColorProgramContent outer = null;
            try {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ObjectOutputStream oos = new ObjectOutputStream(baos);
                oos.writeObject(this);
                ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
                ObjectInputStream ois = new ObjectInputStream(bais);
                outer = (CoolleduxTextCustomColorProgramContent)ois.readObject();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            return outer;
        }
    }

    public static class CoolleduxFrameProgramContent
    implements Serializable {
        private static final long serialVersionUID = -8553303658490814418L;
        public int layerType = 1;
        public int startRow = 0;
        public int startColumn = 0;
        public int showHeight = 32;
        public int showWidth = 128;
        public int speed = 255;
        public int height = 1;
        public int frameType = 1;
        public int frameShowType = 3;

        public String toString() {
            return "CoolleduxFrameProgramContent{layerType=" + this.layerType + ", startRow=" + this.startRow + ", startColumn=" + this.startColumn + ", showHeight=" + this.showHeight + ", showWidth=" + this.showWidth + ", speed=" + this.speed + ", height=" + this.height + ", frameType=" + this.frameType + ", frameShowType=" + this.frameShowType + '}';
        }

        public CoolleduxFrameProgramContent copy() {
            CoolleduxFrameProgramContent outer = null;
            try {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ObjectOutputStream oos = new ObjectOutputStream(baos);
                oos.writeObject(this);
                ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
                ObjectInputStream ois = new ObjectInputStream(bais);
                outer = (CoolleduxFrameProgramContent)ois.readObject();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            return outer;
        }
    }

    public static class CoolleduxTextCombineProgram
    extends CoolleduxCombineProgram
    implements Serializable {
        private static final long serialVersionUID = 8301060353544018089L;
        public CoolleduxTextItem textItem;
        public int locationIndex;
        public String locationImageUrl;

        @Override
        public int getContentNumber() {
            return this.textItem.getContentNumber();
        }

        @Override
        public int getType() {
            return 3;
        }

        public String toString() {
            return "CoolleduxTextCombineProgram{, textItem=" + this.textItem + ", contentNumber=" + this.getContentNumber() + ", type=" + this.getType() + ", locationIndex=" + this.locationIndex + '}';
        }
    }

    public static class CoolleduxTextItem
    implements Serializable {
        private static final long serialVersionUID = 4141145953076390093L;
        public CoolleduxTextAutoColorProgramContent textAutoColorProgramContent;
        public CoolleduxTextCustomColorProgramContent textCustomColorProgramContent;
        public CoolleduxTextContentProgramContent textContentProgramContent;
        public CoolleduxFrameProgramContent frameItem;

        public int getContentNumber() {
            if (null == this.frameItem) {
                return 2;
            }
            return 3;
        }

        public String toString() {
            return "CoolleduxTextItem{textAutoColorProgramContent=" + this.textAutoColorProgramContent + ", textCustomColorProgramContent=" + this.textCustomColorProgramContent + ", textContentProgramContent=" + this.textContentProgramContent + ", frameItem=" + this.frameItem + '}';
        }
    }

    public static class CoolleduxTextAutoColorProgramContent
    implements Serializable {
        private static final long serialVersionUID = -934481447650852910L;
        public int startRow = 0;
        public int startColumn = 0;
        public int showHeight = 32;
        public int showWidth = 128;
        public int autoTextColorType = 0;
        public int speed = 230;
        public int orientation = 0;
        public int autoColorType = 1;

        public String toString() {
            return "CoolleduxTextAutoColorProgramContent{startRow=" + this.startRow + ", startColumn=" + this.startColumn + ", showHeight=" + this.showHeight + ", showWidth=" + this.showWidth + ", autoTextColorType=" + this.autoTextColorType + ", speed=" + this.speed + ", orientation=" + this.orientation + ", autoColorType=" + this.autoColorType + '}';
        }

        public CoolleduxTextAutoColorProgramContent copy() {
            CoolleduxTextAutoColorProgramContent outer = null;
            try {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ObjectOutputStream oos = new ObjectOutputStream(baos);
                oos.writeObject(this);
                ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
                ObjectInputStream ois = new ObjectInputStream(bais);
                outer = (CoolleduxTextAutoColorProgramContent)ois.readObject();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            return outer;
        }
    }

    public static class ActionResponse {
        public static int VERIFY_PASSWORD = 0;
        public static int SET_PASSWORD = 1;
        public static int TURN_ON_DEVICE = 2;
        public static int TURN_OFF_DEVICE = 3;
        public static int SET_BRIGHTNESS = 4;
        public static int SET_FLIP = 5;
        public static int SEND_PROGRAM = 6;
        public int type;
        public boolean isSuccess;

        public int getType() {
            return this.type;
        }
    }

    public static class DeviceInfo {
        int switchState;
        int brightNess;
        int flip;
        int localMicSupported;
        int localMicOnOff;
        public int localMicMode;
        public int showDeviceId;
        public int remoteEnable;
        public int maxProgramNumber;

        public String toString() {
            return "DeviceInfo{switchState=" + this.switchState + ", brightNess=" + this.brightNess + ", flip=" + this.flip + ", localMicSupported=" + this.localMicSupported + ", localMicOnOff=" + this.localMicOnOff + ", localMicMode=" + this.localMicMode + ", showDeviceId=" + this.showDeviceId + ", remoteEnable=" + this.remoteEnable + ", maxProgramNumber=" + this.maxProgramNumber + '}';
        }
    }

    public static interface DeviceInfoListener {
        public void onSuccess(DeviceInfo var1);

        public void onFailed(int var1, Exception var2);
    }

    public static class TimerSwitchItem
    implements Serializable {
        private static final long serialVersionUID = -6534458121620424861L;
        public boolean enable = true;
        public int hour;
        public int minute;
        public boolean isMondayOn;
        public boolean isTuesdayOn;
        public boolean isWednesdayOn;
        public boolean isThursdayOn;
        public boolean isFridayOn;
        public boolean isSaturdayOn;
        public boolean isSundayOn;
        public boolean isNever = true;
        public boolean isSetDeviceOn = true;

        public String toString() {
            return "TimerSwitchItem{enable=" + this.enable + ", hour=" + this.hour + ", minute=" + this.minute + ", isMondayOn=" + this.isMondayOn + ", isTuesdayOn=" + this.isTuesdayOn + ", isWednesdayOn=" + this.isWednesdayOn + ", isThursdayOn=" + this.isThursdayOn + ", isFridayOn=" + this.isFridayOn + ", isSaturdayOn=" + this.isSaturdayOn + ", isSundayOn=" + this.isSundayOn + ", isNever=" + this.isNever + ", isSetDeviceOn=" + this.isSetDeviceOn + '}';
        }
    }

    public static class CoolleduxScorBoardProgramContent
    implements Serializable {
        private static final long serialVersionUID = 627171215517501640L;
        public int layerType = 0;
        public int scoreNumHeight = 1;
        public int scoreNumWidth = 1;
        public int scoreHostColor;
        public int scoreHostStartColumn;
        public int scoreHostStartRow;
        public int scoreHostHeight;
        public int scoreHostWidth;
        public int scoreVisitColor;
        public int scoreVisitStartColumn;
        public int scoreVisitStartRow;
        public int scoreVisitHeight;
        public int scoreVisitWidth;
        public int scoreTotalNumHeight = 0;
        public int scoreTotalNumWidth = 0;
        public int scoreTotalHostColor;
        public int scoreTotalHostStartColumn;
        public int scoreTotalHostStartRow;
        public int scoreTotalHostHeight;
        public int scoreTotalHostWidth;
        public int scoreTotalVisitColor;
        public int scoreTotalVisitStartColumn;
        public int scoreTotalVisitStartRow;
        public int scoreTotalVisitHeight;
        public int scoreTotalVisitWidth;
        public int timeNumHeight = 0;
        public int timeNumWidth = 0;
        public int minuteColor;
        public int minuteStartColumn;
        public int minuteStartRow;
        public int minuteHeight;
        public int minuteWidth;
        public int spaceMinuteColor;
        public int spaceMinuteStartColumn;
        public int spaceMinuteStartRow;
        public int spaceMinuteHeight;
        public int spaceMinuteWidth;
        public int secondsColor;
        public int secondsStartColumn;
        public int secondsStartRow;
        public int secondsHeight;
        public int secondsWidth;
    }

    public static class CoolleduxTimeCountProgramContent
    implements Serializable {
        private static final long serialVersionUID = 535461439676841021L;
        public int layerType = 1;
        public int timeCountMode = 1;
        public int numHeight = 1;
        public int numWidth = 1;
        public int showTime = 10;
        public int hourColor;
        public int hourStartColumn;
        public int hourStartRow;
        public int hourHeight;
        public int hourWidth;
        public int spaceHourColor;
        public int spaceHourStartColumn;
        public int spaceHourStartRow;
        public int spaceHourHeight;
        public int spaceHourWidth;
        public int minuteColor;
        public int minuteStartColumn;
        public int minuteStartRow;
        public int minuteHeight;
        public int minuteWidth;
        public int spaceMinuteColor;
        public int spaceMinuteStartColumn;
        public int spaceMinuteStartRow;
        public int spaceMinuteHeight;
        public int spaceMinuteWidth;
        public int secondsColor;
        public int secondsStartColumn;
        public int secondsStartRow;
        public int secondsHeight;
        public int secondsWidth;
    }

    public static class CoolleduxDateProgramContent
    implements Serializable {
        private static final long serialVersionUID = 8544187689391916350L;
        public int layerType = 1;
        public int monthFlag = 0;
        public int showTime = 5;
        public int numHeight = 1;
        public int numWidth = 1;
        public int yearNumHeight = 1;
        public int yearNumWidth = 1;
        public int yearColor;
        public int yearStartColumn;
        public int yearStartRow;
        public int yearHeight;
        public int yearWidth;
        public boolean showSpaceYear = false;
        public int spaceYearColor;
        public int spaceYearStartColumn;
        public int spaceYearStartRow;
        public int spaceYearHeight;
        public int spaceYearWidth;
        public int monthColor;
        public int monthStartColumn;
        public int monthStartRow;
        public int monthHeight;
        public int monthWidth;
        public boolean showSpaceMonth = true;
        public int spaceMonthColor;
        public int spaceMonthStartColumn;
        public int spaceMonthStartRow;
        public int spaceMonthHeight;
        public int spaceMonthWidth;
        public int dayColor;
        public int dayStartColumn;
        public int dayStartRow;
        public int dayHeight;
        public int dayWidth;
        public boolean showSpaceDay = false;
        public int spaceDayColor;
        public int spaceDayStartColumn;
        public int spaceDayStartRow;
        public int spaceDayHeight;
        public int spaceDayWidth;
        public int weekColor;
        public int weekStartColumn;
        public int weekStartRow;
        public int weekHeight;
        public int weekWidth;
    }

    public static class CoolleduxClockProgramContent
    implements Serializable {
        private static final long serialVersionUID = -1525789615270357681L;
        public int layerType = 0;
        public int styleIndex;
        public boolean is24HourShowMode = true;
        public boolean isDateShowMode = false;
        public boolean isSpaceShing = false;
        public int numHeight = 1;
        public int numWidth = 1;
        public int showTime = 10;
        public int hourColor;
        public int hourStartColumn;
        public int hourStartRow;
        public int hourHeight;
        public int hourWidth;
        public int spaceHourColor;
        public int spaceHourStartColumn;
        public int spaceHourStartRow;
        public int spaceHourHeight;
        public int spaceHourWidth;
        public int minuteColor;
        public int minuteStartColumn;
        public int minuteStartRow;
        public int minuteHeight;
        public int minuteWidth;
        public boolean showSpaceMinuteColor;
        public int spaceMinuteColor;
        public int spaceMinuteStartColumn;
        public int spaceMinuteStartRow;
        public int spaceMinuteHeight;
        public int spaceMinuteWidth;
        public int secondsColor;
        public int secondsStartColumn;
        public int secondsStartRow;
        public int secondsHeight;
        public int secondsWidth;
        public boolean showAmpm;
        public int ampmColor;
        public int ampmStartColumn;
        public int ampmStartRow;
        public int ampmHeight;
        public int ampmWidth;
    }

    public static class CoolleduxScoreBoardItem
    implements Serializable {
        private static final long serialVersionUID = 683784263109904060L;
        public CoolleduxScorBoardProgramContent scorBoardProgramContent;

        public int getContentNumber() {
            return 1;
        }
    }

    public static class CoolleduxTimeCountItem
    implements Serializable {
        private static final long serialVersionUID = 5471434385509806257L;
        public CoolleduxTimeCountProgramContent timeCountProgramContent;

        public int getContentNumber() {
            return 1;
        }
    }

    public static class CoolleduxDateItem
    implements Serializable {
        private static final long serialVersionUID = 658055775717640390L;
        public CoolleduxDateProgramContent dateProgramContent;

        public int getContentNumber() {
            return 1;
        }
    }

    public static class CoolleduxClockItem
    implements Serializable {
        private static final long serialVersionUID = -5040585307485529365L;
        public CoolleduxClockProgramContent clockProgramContent;

        public int getContentNumber() {
            return 1;
        }
    }

    public static class CoolleduxScoreBoardCombineProgram
    extends CoolleduxCombineProgram
    implements Serializable {
        private static final long serialVersionUID = 7438555355340703078L;
        public CoolleduxScoreBoardItem scoreBoardItem;

        @Override
        public int getContentNumber() {
            return this.scoreBoardItem.getContentNumber();
        }

        @Override
        public int getType() {
            return 10;
        }
    }

    public static class CoolleduxTimeCountCombineProgram
    extends CoolleduxCombineProgram
    implements Serializable {
        private static final long serialVersionUID = 1934517840360770824L;
        public CoolleduxTimeCountItem timeCountItem;

        @Override
        public int getContentNumber() {
            return this.timeCountItem.getContentNumber();
        }

        @Override
        public int getType() {
            return 8;
        }
    }

    public static class CoolleduxDateCombineProgram
    extends CoolleduxCombineProgram
    implements Serializable {
        private static final long serialVersionUID = 6039607100899166093L;
        public CoolleduxDateItem dateItem;

        @Override
        public int getContentNumber() {
            return this.dateItem.getContentNumber();
        }

        @Override
        public int getType() {
            return 6;
        }
    }

    public static class CoolleduxClockCombineProgram
    extends CoolleduxCombineProgram
    implements Serializable {
        private static final long serialVersionUID = 4163721595706440666L;
        public CoolleduxClockItem clockItem;

        @Override
        public int getContentNumber() {
            return this.clockItem.getContentNumber();
        }

        @Override
        public int getType() {
            return 7;
        }
    }

    public static class CoolleduxDynamicTextProgramContent
    implements Serializable {
        private static final long serialVersionUID = 6468789336770465583L;
        public int layerType = 0;
        public String content;
        public int startRow = 0;
        public int startColumn = 0;
        public int showHeight = 32;
        public int showWidth = 128;
        public int mode = 1;
        public int speed = 200;
        public int stayTime = 2;
        public int textSize = 32;
        public boolean isAutoTextSize = true;
        public int textSpacing = 1;
        public boolean isTextBold = true;
        public int textRotate = 0;
        public BaseUtils.TextEmojiItems textEmojiItems;
        public String textImageAddress;

        public String toString() {
            return "CoolleduxDynamicTextProgramContent{layerType=" + this.layerType + ", content='" + this.content + '\'' + ", startRow=" + this.startRow + ", startColumn=" + this.startColumn + ", showHeight=" + this.showHeight + ", showWidth=" + this.showWidth + ", mode=" + this.mode + ", speed=" + this.speed + ", stayTime=" + this.stayTime + ", textSize=" + this.textSize + ", isAutoTextSize=" + this.isAutoTextSize + ", textSpacing=" + this.textSpacing + ", isTextBold=" + this.isTextBold + ", textRotate=" + this.textRotate + ", textEmojiItems=" + this.textEmojiItems + ", textImageAddress=" + this.textImageAddress + '}';
        }
    }

    public static class CoolleduxBgAnimationProgramContent
    implements Serializable {
        private static final long serialVersionUID = -573995154220320063L;
        public int layerType = 1;
        public int startRow = 0;
        public int startColumn = 0;
        public int showHeight = 16;
        public int showWidth = 96;
        public int speed = 1000;
        public int imageId = -1;

        public String toString() {
            return "CoolleduxBgAnimationProgramContent{layerType=" + this.layerType + ", startRow=" + this.startRow + ", startColumn=" + this.startColumn + ", showHeight=" + this.showHeight + ", showWidth=" + this.showWidth + ", speed=" + this.speed + ", imageId=" + this.imageId + '}';
        }
    }

    public static class CoolleduxDynamicTextItem
    implements Serializable {
        private static final long serialVersionUID = -2645553561540642961L;
        public CoolleduxDynamicTextProgramContent dynamicTextProgramContent;
        public CoolleduxBgAnimationProgramContent bgAnimationProgramContent;
        public CoolleduxFrameProgramContent frameItem;

        public int getContentNumber() {
            int count = 0;
            if (null != this.frameItem) {
                ++count;
            }
            if (null != this.bgAnimationProgramContent) {
                ++count;
            }
            if (null != this.dynamicTextProgramContent) {
                ++count;
            }
            return count;
        }

        public String toString() {
            return "CoolleduxDynamicTextItem{dynamicTextProgramContent=" + this.dynamicTextProgramContent + ", bgAnimationProgramContent=" + this.bgAnimationProgramContent + ", frameItem=" + this.frameItem + '}';
        }
    }

    public static class CoolleduxDynamicTextCombineProgram
    extends CoolleduxCombineProgram
    implements Serializable {
        public CoolleduxDynamicTextItem dynamicTextItem;

        @Override
        public int getContentNumber() {
            return this.dynamicTextItem.getContentNumber();
        }

        @Override
        public int getType() {
            return 14;
        }

        public String toString() {
            return "CoolleduxDynamicTextCombineProgram{dynamicTextItem=" + this.dynamicTextItem + '}';
        }
    }

    public static class CoolleduxFrameCombineProgram
    extends CoolleduxCombineProgram
    implements Serializable {
        private static final long serialVersionUID = 509257252948233623L;
        public CoolleduxFrameProgramContent frameProgramContent;

        @Override
        public int getContentNumber() {
            return 1;
        }

        @Override
        public int getType() {
            return 4;
        }

        public String toString() {
            return "CoolleduxFrameCombineProgram{frameItem=" + this.frameProgramContent + ", contentNumber=" + this.getContentNumber() + ", type=" + this.getType() + '}';
        }
    }

    public static class CoolleduxListAnimationCombineProgram
    implements Serializable {
        private static final long serialVersionUID = -5308785115533640792L;
        public List<CoolleduxAnimationCombineProgram> animationCombineProgramList = new ArrayList<CoolleduxAnimationCombineProgram>();

        public CoolleduxListAnimationCombineProgram(List<CoolleduxAnimationCombineProgram> animationCombineProgramList) {
            this.animationCombineProgramList = animationCombineProgramList;
        }

        public CoolleduxListAnimationCombineProgram() {
        }

        public String toString() {
            return "CoolleduxListAnimationCombineProgram{animationCombineProgramList=" + this.animationCombineProgramList + '}';
        }
    }

    public static class CoolleduxListGraffitiCombineProgram
    implements Serializable {
        private static final long serialVersionUID = 1572257159873792779L;
        public List<CoolleduxGraffitiCombineProgram> graffitiCombineProgramList = new ArrayList<CoolleduxGraffitiCombineProgram>();

        public CoolleduxListGraffitiCombineProgram(List<CoolleduxGraffitiCombineProgram> graffitiCombineProgramList) {
            this.graffitiCombineProgramList = graffitiCombineProgramList;
        }

        public CoolleduxListGraffitiCombineProgram() {
        }

        public String toString() {
            return "CoolleduxListGraffitiCombineProgram{graffitiCombineProgramList=" + this.graffitiCombineProgramList + '}';
        }
    }
}

