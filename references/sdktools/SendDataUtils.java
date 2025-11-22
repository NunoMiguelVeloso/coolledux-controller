/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.text.TextUtils
 */
package com.jtlkj.sdktools;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import com.jtlkj.sdktools.BaseUtils;
import com.jtlkj.sdktools.ColorUtils;
import com.jtlkj.sdktools.CreateDataUtils;
import com.jtlkj.sdktools.ImageUtils;
import com.jtlkj.sdktools.Jotus;
import com.jtlkj.sdktools.SdkLog;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.Random;

public class SendDataUtils
extends BaseUtils {
    private static final String TAG = SendDataUtils.class.getSimpleName();
    private static final String OTA_FILE_NAME = "coolledux.bin";
    private static final List<String> colorFulFrameTypeOne = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorFulFrameTypeTwo = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("FF");
        }
    };
    private static final List<String> colorFulFrameTypeThree = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("0F");
            this.add("F0");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("0F");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("0F");
            this.add("FF");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> colorFulFrameTypeFour = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("FF");
            this.add("0F");
            this.add("FF");
            this.add("0F");
            this.add("FF");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> threeColorFrameTypeOne = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("F0");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("0F");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> threeColorFrameTypeTwo = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> threeColorFrameTypeThree = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("F0");
        }
    };
    private static final List<String> redColorFrameTypeOne = new ArrayList<String>(){
        {
            this.add("ff");
            this.add("00");
        }
    };
    private static final List<String> redColorFrameTypeTwo = new ArrayList<String>(){
        {
            this.add("ff");
            this.add("00");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> redColorFrameTypeThree = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> fourColorFrameTypeOne = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("FF");
            this.add("0F");
            this.add("FF");
            this.add("0F");
            this.add("FF");
            this.add("0F");
            this.add("FF");
            this.add("0F");
            this.add("FF");
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
        }
    };
    private static final List<String> fourColorFrameTypeTwo = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("FF");
            this.add("0F");
            this.add("FF");
            this.add("0F");
            this.add("FF");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("F0");
            this.add("0F");
            this.add("F0");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> fourColorFrameTypeThree = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
        }
    };
    private static final List<String> fourColorFrameTypeFour = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> greenColorFrameTypeOne = new ArrayList<String>(){
        {
            this.add("00");
            this.add("f0");
        }
    };
    private static final List<String> greenColorFrameTypeTwo = new ArrayList<String>(){
        {
            this.add("00");
            this.add("f0");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> greenColorFrameTypeThree = new ArrayList<String>(){
        {
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> yellowColorFrameTypeOne = new ArrayList<String>(){
        {
            this.add("0f");
            this.add("f0");
        }
    };
    private static final List<String> yellowColorFrameTypeTwo = new ArrayList<String>(){
        {
            this.add("0f");
            this.add("f0");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> yellowColorFrameTypeThree = new ArrayList<String>(){
        {
            this.add("0f");
            this.add("f0");
            this.add("0f");
            this.add("f0");
            this.add("0f");
            this.add("f0");
            this.add("0F");
            this.add("f0");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
            this.add("00");
        }
    };
    private static final List<String> colorTypeOne = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeTwo = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeThree = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeFour = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeFive = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeSix = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeSeven = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeEight = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("0F");
            this.add("0F");
            this.add("0F");
        }
    };
    private static final List<String> colorTypeNine = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("0F");
            this.add("0F");
            this.add("0F");
        }
    };
    private static final List<String> colorTypeTen = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("0F");
            this.add("0F");
            this.add("0F");
        }
    };
    private static final List<String> colorTypeEleven = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeTwelve = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeThirteen = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    private static final List<String> colorTypeFourTeen = new ArrayList<String>(){
        {
            this.add("0F");
            this.add("00");
            this.add("0F");
            this.add("20");
            this.add("0F");
            this.add(SendDataUtils.styleScoreBoardSpaceData_2496);
            this.add("0F");
            this.add("60");
            this.add("0F");
            this.add("80");
            this.add("0F");
            this.add("A0");
            this.add("0F");
            this.add("C0");
            this.add("0F");
            this.add("F0");
            this.add("0C");
            this.add("F0");
            this.add("0A");
            this.add("F0");
            this.add("08");
            this.add("F0");
            this.add("06");
            this.add("F0");
            this.add("04");
            this.add("F0");
            this.add("02");
            this.add("F0");
            this.add("00");
            this.add("F0");
            this.add("00");
            this.add("F2");
            this.add("00");
            this.add("F4");
            this.add("00");
            this.add("F6");
            this.add("00");
            this.add("F8");
            this.add("00");
            this.add("FA");
            this.add("00");
            this.add("FC");
            this.add("00");
            this.add("FF");
            this.add("00");
            this.add("CF");
            this.add("00");
            this.add("AF");
            this.add("00");
            this.add("8F");
            this.add("00");
            this.add("6F");
            this.add("00");
            this.add("4F");
            this.add("00");
            this.add("2F");
            this.add("00");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0F");
            this.add("0C");
            this.add("0F");
            this.add("0A");
            this.add("0F");
            this.add("08");
            this.add("0F");
            this.add("06");
            this.add("0F");
            this.add("04");
            this.add("0F");
            this.add("02");
            this.add("0F");
            this.add("00");
        }
    };
    static final String style1NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style1SpaceData1664 = "51, 0, 51, 0";
    static final String style1AmpmData1664 = "";
    static final String style2NumberData1664 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style2SpaceData1664 = "48, 192, 48, 192";
    static final String style2AmpmData1664 = "";
    static final String style3NumberData1664 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style3SpaceData1664 = "48, 192, 48, 192";
    static final String style3AmpmData1664 = "";
    static final String style4NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style4SpaceData1664 = "51, 0, 51, 0";
    static final String stye4AmpmData = "";
    static final String style5NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style5SpaceData1664 = "51, 0, 51, 0";
    static final String style5AmpmData1664 = "";
    static final String style6NumberData1664 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0 ";
    static final String style6SpaceData1664 = "48, 192, 48, 192";
    static final String style6AmpmData1664 = "";
    static final String style7NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style7SpaceData1664 = "51, 0, 51, 0";
    static final String style7AmpmData1664 = "62, 72, 136, 72, 62, 0, 254, 64, 48, 64, 254, 254, 144, 144, 144, 96, 0, 254, 64, 48, 64, 254";
    static final String style8NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style8SpaceData1664 = "51, 0, 51, 0";
    static final String style8AmpmData1664 = "";
    static final String style9NumberData1664 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style9SpaceData1664 = "48, 192, 48, 192";
    static final String style9AmpmData1664 = "";
    static final String style10NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style10SpaceData1664 = "51, 0, 51, 0";
    static final String style10AmpmData1664 = "";
    static final String style11NumberData1664 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style11SpaceData1664 = "48, 192, 48, 192";
    static final String style11AmpmData1664 = "";
    static final String style12NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style12SpaceData1664 = "51, 0, 51, 0";
    static final String style12AmpmData1664 = "";
    static final String style13NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style13SpaceData1664 = "51, 0, 51, 0";
    static final String style13AmpmData1664 = "";
    static final String style14NumberData1664 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style14SpaceData1664 = "48, 192, 48, 192";
    static final String style14AmpmData1664 = "";
    static final String style15NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style15SpaceData1664 = "51, 0, 51, 0";
    static final String style15AmpmData1664 = "";
    static final String style16NumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style16SpaceData1664 = "51, 0, 51, 0";
    static final String style16AmpmData1664 = "";
    static final String style17NumberData1664 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style17SpaceData1664 = "48, 192, 48, 192";
    static final String style17AmpmData1664 = "";
    static final String style1NumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style1SpaceData1696 = "51, 0, 51, 0";
    static final String style1AmpmData1696 = "";
    static final String style2NumberData1696 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style2SpaceData1696 = "48, 192, 48, 192";
    static final String style2AmpmData1696 = "";
    static final String style3NumberData1696 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style3SpaceData1696 = "48, 192, 48, 192";
    static final String style3AmpmData1696 = "";
    static final String style4NumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style4SpaceData1696 = "51, 0, 51, 0";
    static final String style4AmpmData1696 = "";
    static final String style5NumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style5SpaceData1696 = "51, 0, 51, 0";
    static final String style5AmpmData1696 = "";
    static final String style6NumberData1696 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style6SpaceData1696 = "48, 192, 48, 192";
    static final String style6AmpmData1696 = "";
    static final String style7NumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style7SpaceData1696 = "51, 0, 51, 0";
    static final String style7AmpmData1696 = "62, 72, 136, 72, 62, 0, 254, 64, 48, 64, 254, 254, 144, 144, 144, 96, 0, 254, 64, 48, 64, 254";
    static final String style8NumberData1696 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style8SpaceData1696 = "48, 192, 48, 192";
    static final String style8AmpmData1696 = "";
    static final String style9NumberData1696 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style9SpaceData1696 = "48, 192, 48, 192";
    static final String style9AmpmData1696 = "";
    static final String style10NumberData1696 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style10SpaceData1696 = "48, 192, 48, 192";
    static final String style10AmpmData1696 = "";
    static final String style11NumberData1696 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style11SpaceData1696 = "48, 192, 48, 192";
    static final String style11AmpmData1696 = "";
    static final String style12NumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style12SpaceData1696 = "51, 0, 51, 0";
    static final String style12AmpmData1696 = "";
    static final String style13NumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style13SpaceData1696 = "51, 0, 51, 0";
    static final String style13AmpmData1696 = "";
    static final String style14NumberData1696 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style14SpaceData1696 = "48, 192, 48, 192";
    static final String style14AmpmData1696 = "";
    static final String style15NumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style15SpaceData1696 = "51, 0, 51, 0";
    static final String style15AmpmData1696 = "";
    static final String style16NumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style16SpaceData1696 = "51, 0, 51, 0";
    static final String style16AmpmData1696 = "";
    static final String style17NumberData1696 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style17SpaceData1696 = "48, 192, 48, 192";
    static final String style17AmpmData1696 = "";
    static final String style1NumberData1632 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style1SpaceData1632 = "51, 0, 51, 0";
    static final String style1AmpmData1632 = "";
    static final String style2NumberData1632 = "254, 130, 130, 130, 254, 0, 0, 0, 254, 0, 0, 0, 158, 146, 146, 146, 242, 0, 146, 146, 146, 146, 254, 0, 240, 16, 16, 16, 254, 0, 242, 146, 146, 146, 158, 0, 254, 146, 146, 146, 158, 0, 128, 128, 128, 128, 254, 0, 254, 146, 146, 146, 254, 0, 242, 146, 146, 146, 254, 0";
    static final String style2SpaceData1632 = "40,";
    static final String style2AmpmData1632 = "40,";
    static final String style3NumberData1632 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style3SpaceData1632 = "51, 0, 51, 0";
    static final String style3AmpmData1632 = "";
    static final String style4NumberData1632 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style4SpaceData1632 = "48, 192, 48, 192";
    static final String style4AmpmData1632 = "";
    static final String style5NumberData1632 = "254, 130, 130, 130, 254, 0, 0, 0, 254, 0, 0, 0, 158, 146, 146, 146, 242, 0, 146, 146, 146, 146, 254, 0, 240, 16, 16, 16, 254, 0, 242, 146, 146, 146, 158, 0, 254, 146, 146, 146, 158, 0, 128, 128, 128, 128, 254, 0, 254, 146, 146, 146, 254, 0, 242, 146, 146, 146, 254, 0";
    static final String style5SpaceData1632 = "40,";
    static final String style5AmpmData1632 = "";
    static final String style6NumberData1632 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style6SpaceData1632 = "51, 0, 51, 0";
    static final String style6AmpmData1632 = "";
    static final String style7NumberData1632 = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 242, 146, 146, 254, 0";
    static final String style7SpaceData1632 = "40,";
    static final String style7AmpmData1632 = "";
    static final String style8NumberData1632 = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 242, 146, 146, 254, 0";
    static final String style8SpaceData1632 = "40,";
    static final String style8AmpmData1632 = "";
    static final String style9NumberData1632 = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
    static final String style9SpaceData1632 = "80";
    static final String style9AmpmData1632 = "";
    static final String style1NumberData24144 = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
    static final String style1SpaceData24144 = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
    static final String style1AmpmData24144 = "";
    static final String style2NumberData24144 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style2SpaceData24144 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String style2AmpmData24144 = "";
    static final String style3NumberData24144 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style3SpaceData24144 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String style3AmpmData24144 = "";
    static final String style4NumberData24144 = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
    static final String style4SpaceData24144 = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
    static final String style4AmpmData24144 = "";
    static final String style5NumberData24144 = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
    static final String style5SpaceData24144 = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
    static final String style5AmpmData24144 = "";
    static final String style6NumberData24144 = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
    static final String style6SpaceData24144 = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
    static final String style6AmpmData24144 = "";
    static final String style7NumberData24144 = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
    static final String style7SpaceData24144 = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
    static final String style7AmpmData24144 = "";
    static final String style8NumberData24144 = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
    static final String style8SpaceData24144 = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
    static final String style8AmpmData24144 = "";
    static final String style9NumberData24144 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style9SpaceData24144 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String style9AmpmData24144 = "";
    static final String style10NumberData24144 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style10SpaceData24144 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String style10AmpmData24144 = "";
    static final String style11NumberData24144 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style11SpaceData24144 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String style11AmpmData24144 = "";
    static final String style12NumberData24144 = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
    static final String style12SpaceData24144 = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
    static final String style12AmpmData24144 = "";
    static final String style1NumberData2496 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style1SpaceData2496 = "48, 192, 48, 192";
    static final String style1AmpmData2496 = "";
    static final String style2NumberData2496 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String style2SpaceData2496 = "28, 28, 0, 28, 28, 0, 28, 28, 0";
    static final String style2AmpmData2496 = "";
    static final String style3NumberData2496 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style3SpaceData2496 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String style3AmpmData2496 = "";
    static final String style4NumberData2496 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String style4SpaceData2496 = "28, 28, 0, 28, 28, 0, 28, 28, 0";
    static final String style4AmpmData2496 = "";
    static final String style5NumberData2496 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String style5SpaceData2496 = "28, 28, 0, 28, 28, 0, 28, 28, 0";
    static final String style5AmpmData2496 = "";
    static final String style6NumberData2496 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String style6SpaceData2496 = "28, 28, 0, 28, 28, 0, 28, 28, 0";
    static final String style6AmpmData2496 = "";
    static final String style7NumberData2496 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style7SpaceData2496 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String style7AmpmData2496 = "";
    static final String style8NumberData2496 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style8SpaceData2496 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String style8AmpmData2496 = "";
    static final String style9NumberData2496 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style9SpaceData2496 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String style9AmpmData2496 = "";
    static final String style10NumberData2496 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String style10SpaceData2496 = "28, 28, 0, 28, 28, 0, 28, 28, 0";
    static final String style10AmpmData2496 = "";
    static final String style11NumberData2496 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String style11SpaceData2496 = "28, 28, 0, 28, 28, 0, 28, 28, 0";
    static final String style11AmpmData2496 = "";
    static final String style12NumberData2496 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String style12SpaceData2496 = "28, 28, 0, 28, 28, 0, 28, 28, 0";
    static final String style12AmpmData2496 = "";
    static final String style1NumberData2464 = "255, 252, 255, 252, 192, 12, 192, 12, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 195, 252, 195, 252, 195, 12, 195, 12, 255, 12, 255, 12, 0, 0, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 0, 255, 0, 3, 0, 3, 0, 255, 252, 255, 252, 0, 0, 254, 12, 254, 12, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 255, 252, 255, 252, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 252, 255, 252, 0, 0, 255, 252, 255, 252, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 12, 255, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0";
    static final String style1SpaceData2464 = "12, 192, 12, 192";
    static final String style1AmpmData2464 = "";
    static final String style2NumberData2464 = "255, 252, 255, 252, 192, 12, 192, 12, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 195, 252, 195, 252, 195, 12, 195, 12, 255, 12, 255, 12, 0, 0, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 0, 255, 0, 3, 0, 3, 0, 255, 252, 255, 252, 0, 0, 254, 12, 254, 12, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 255, 252, 255, 252, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 252, 255, 252, 0, 0, 255, 252, 255, 252, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 12, 255, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0";
    static final String style2SpaceData2464 = "12, 192, 12, 192";
    static final String style2AmpmData2464 = "";
    static final String style3NumberData2464 = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
    static final String style3SpaceData2464 = "6, 24, 0, 6, 24, 0";
    static final String style3AmpmData2464 = "";
    static final String style4NumberData2464 = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
    static final String style4SpaceData2464 = "6, 24, 0, 6, 24, 0";
    static final String style4AmpmData2464 = "";
    static final String style5NumberData2464 = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
    static final String style5SpaceData2464 = "6, 24, 0, 6, 24, 0";
    static final String style5AmpmData2464 = "";
    static final String style6NumberData2464 = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
    static final String style6SpaceData2464 = "6, 24, 0, 6, 24, 0";
    static final String style6AmpmData2464 = "";
    static final String style7NumberData2464 = "255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 0, 56, 224, 0, 56, 224, 0, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 224, 127, 248, 224, 127, 248, 224, 127, 248, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 240, 56, 255, 240, 56, 255, 240, 56, 0, 0, 0, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 248, 0, 255, 248, 0, 255, 248, 0, 0, 56, 0, 0, 56, 0, 0, 56, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 224, 56, 255, 224, 56, 255, 224, 56, 224, 224, 56, 224, 224, 56, 224, 224, 56, 224, 255, 248, 224, 255, 248, 224, 255, 248, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 224, 56, 224, 224, 56, 224, 224, 56, 224, 255, 248, 224, 255, 248, 224, 255, 248, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 240, 56, 255, 240, 56, 255, 240, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0";
    static final String style7SpaceData2464 = "7, 7, 0, 7, 7, 0, 7, 7, 0";
    static final String style7AmpmData2464 = "";
    static final String style8NumberData2464 = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
    static final String style8SpaceData2464 = "6, 24, 0, 6, 24, 0";
    static final String style8AmpmData2464 = "";
    static final String style9NumberData2464 = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
    static final String style9SpaceData2464 = "6, 24, 0, 6, 24, 0";
    static final String style9AmpmData2464 = "";
    static final String style10NumberData2464 = "255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 0, 56, 224, 0, 56, 224, 0, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 224, 127, 248, 224, 127, 248, 224, 127, 248, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 240, 56, 255, 240, 56, 255, 240, 56, 0, 0, 0, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 248, 0, 255, 248, 0, 255, 248, 0, 0, 56, 0, 0, 56, 0, 0, 56, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 224, 56, 255, 224, 56, 255, 224, 56, 224, 224, 56, 224, 224, 56, 224, 224, 56, 224, 255, 248, 224, 255, 248, 224, 255, 248, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 224, 56, 224, 224, 56, 224, 224, 56, 224, 255, 248, 224, 255, 248, 224, 255, 248, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 240, 56, 255, 240, 56, 255, 240, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0";
    static final String style10SpaceData2464 = "7, 7, 0, 7, 7, 0, 7, 7, 0";
    static final String style10AmpmData2464 = "";
    static final String style1NumberData2448 = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
    static final String style1SpaceData2448 = "12, 192, 12, 192";
    static final String style1AmpmData2448 = "";
    static final String style2NumberData2448 = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
    static final String style2SpaceData2448 = "12, 192, 12, 192";
    static final String style2AmpmData2448 = "";
    static final String style3NumberData2448 = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
    static final String style3SpaceData2448 = "12, 192, 12, 192";
    static final String style3AmpmData2448 = "";
    static final String style4NumberData2448 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String style4SpaceData2448 = "51, 0, 51, 0";
    static final String style4AmpmData2448 = "";
    static final String style5NumberData2448 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style5SpaceData2448 = "48, 192, 48, 192";
    static final String style5AmpmData2448 = "";
    static final String style6NumberData2448 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String style6SpaceData2448 = "48, 192, 48, 192";
    static final String style6AmpmData2448 = "";
    static final String style7NumberData2448 = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
    static final String style7SpaceData2448 = "48, 192, 48, 192";
    static final String style7AmpmData2448 = "";
    static final String style8NumberData2448 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String style8SpaceData2448 = "6, 48, 0, 6, 48, 0";
    static final String style8AmpmData2448 = "";
    static final String style9NumberData2448 = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
    static final String style9SpaceData2448 = "12, 192, 12, 192";
    static final String style9AmpmData2448 = "";
    static final String style10NumberData2448 = "255, 255, 240, 255, 255, 240, 192, 0, 48, 192, 0, 48, 192, 0, 48, 255, 255, 240, 255, 255, 240, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 255, 255, 240, 255, 255, 240, 0, 0, 0, 0, 0, 0, 0, 0, 0, 192, 127, 240, 192, 127, 240, 192, 96, 48, 192, 96, 48, 192, 96, 48, 255, 224, 48, 255, 224, 48, 0, 0, 0, 192, 96, 48, 192, 96, 48, 192, 96, 48, 192, 96, 48, 192, 96, 48, 255, 255, 240, 255, 255, 240, 0, 0, 0, 255, 248, 0, 255, 248, 0, 0, 24, 0, 0, 24, 0, 0, 24, 0, 255, 255, 240, 255, 255, 240, 0, 0, 0, 255, 192, 48, 255, 192, 48, 192, 192, 48, 192, 192, 48, 192, 192, 48, 192, 255, 240, 192, 255, 240, 0, 0, 0, 255, 255, 240, 255, 255, 240, 192, 192, 48, 192, 192, 48, 192, 192, 48, 192, 255, 240, 192, 255, 240, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 255, 255, 240, 255, 255, 240, 0, 0, 0, 255, 255, 240, 255, 255, 240, 192, 96, 48, 192, 96, 48, 192, 96, 48, 255, 255, 240, 255, 255, 240, 0, 0, 0, 255, 224, 48, 255, 224, 48, 192, 96, 48, 192, 96, 48, 192, 96, 48, 255, 255, 240, 255, 255, 240, 0, 0, 0";
    static final String style10SpaceData2448 = "3, 12, 0, 3, 12, 0";
    static final String style10AmpmData2448 = "";
    static final String dateNumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String dateSpaceMonthData1664 = "12, 0, 12, 0, 12, 0, 12, 0";
    static final String weekData1664 = "255, 255, 96, 48, 96, 255, 255, 0, 0, 126, 255, 195, 195, 195, 255, 126, 0, 0, 255, 255, 96, 48, 24, 255, 255, 192, 192, 255, 255, 192, 192, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 255, 255, 219, 219, 219, 219, 219, 0, 252, 254, 7, 30, 7, 254, 252, 0, 0, 255, 255, 219, 219, 219, 219, 219, 0, 0, 255, 255, 195, 195, 195, 255, 126, 192, 192, 255, 255, 192, 192, 0, 0, 255, 255, 24, 24, 24, 255, 255, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 0, 255, 255, 216, 216, 216, 216, 216, 0, 0, 255, 255, 216, 220, 222, 251, 113, 0, 0, 0, 255, 255, 0, 0, 115, 251, 219, 219, 219, 223, 206, 0, 0, 63, 127, 236, 204, 236, 127, 63, 0, 0, 192, 192, 255, 255, 192, 192, 0, 115, 251, 219, 219, 219, 223, 206, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 255, 255, 96, 48, 24, 255, 255";
    static final String yearData1664 = "248, 136, 136, 248, 0, 0, 0, 248, 0, 0, 184, 168, 168, 232, 0, 168, 168, 168, 248, 0, 224, 32, 32, 248, 0, 232, 168, 168, 184, 0, 248, 168, 168, 184, 0, 128, 128, 128, 248, 0, 248, 168, 168, 248, 0, 232, 168, 168, 248, 0";
    static final String dateNumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String dateSpaceMonthData1696 = "12, 0, 12, 0, 12, 0, 12, 0";
    static final String weekData1696 = "255, 255, 96, 48, 96, 255, 255, 0, 0, 126, 255, 195, 195, 195, 255, 126, 0, 0, 255, 255, 96, 48, 24, 255, 255, 192, 192, 255, 255, 192, 192, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 255, 255, 219, 219, 219, 219, 219, 0, 252, 254, 7, 30, 7, 254, 252, 0, 0, 255, 255, 219, 219, 219, 219, 219, 0, 0, 255, 255, 195, 195, 195, 255, 126, 192, 192, 255, 255, 192, 192, 0, 0, 255, 255, 24, 24, 24, 255, 255, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 0, 255, 255, 216, 216, 216, 216, 216, 0, 0, 255, 255, 216, 220, 222, 251, 113, 0, 0, 0, 255, 255, 0, 0, 115, 251, 219, 219, 219, 223, 206, 0, 0, 63, 127, 236, 204, 236, 127, 63, 0, 0, 192, 192, 255, 255, 192, 192, 0, 115, 251, 219, 219, 219, 223, 206, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 255, 255, 96, 48, 24, 255, 255";
    static final String yearData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String dateNumberData1632 = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 242, 146, 146, 254, 0";
    static final String dateSpaceMonthData1632 = "16, 16";
    static final String weekData1632 = "248, 64, 32, 64, 248, 0, 112, 136, 136, 136, 112, 0, 248, 64, 32, 16, 248, 128, 128, 248, 128, 128, 0, 240, 8, 8, 8, 240, 0, 248, 168, 168, 168, 168, 248, 16, 32, 16, 248, 0, 248, 168, 168, 168, 168, 0, 248, 136, 136, 136, 112, 128, 128, 248, 128, 128, 0, 248, 32, 32, 32, 248, 0, 240, 8, 8, 8, 240, 248, 160, 160, 160, 160, 0, 0, 248, 160, 176, 168, 64, 0, 0, 248, 0, 0, 72, 168, 168, 168, 144, 0, 56, 80, 144, 80, 56, 0, 128, 128, 248, 128, 128, 72, 168, 168, 168, 144, 0, 240, 8, 8, 8, 240, 0, 248, 64, 32, 16, 248";
    static final String yearData1632 = "";
    static final String dateNumberData2448 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String dateSpaceMonthData2448 = "12, 0, 12, 0, 12, 0, 12, 0";
    static final String weekData2448 = "254, 64, 32, 64, 254, 0, 124, 130, 130, 130, 124, 0, 254, 64, 32, 16, 254, 128, 128, 254, 128, 128, 0, 252, 2, 2, 2, 252, 0, 254, 146, 146, 146, 146, 252, 2, 4, 2, 252, 0, 254, 146, 146, 146, 146, 0, 254, 130, 130, 130, 124, 128, 128, 254, 128, 128, 0, 254, 16, 16, 16, 254, 0, 252, 2, 2, 2, 252, 0, 254, 144, 144, 144, 144, 0, 0, 254, 144, 152, 148, 98, 0, 0, 254, 0, 98, 146, 146, 146, 140, 0, 62, 72, 136, 72, 62, 0, 128, 128, 254, 128, 128, 98, 146, 146, 146, 140, 0, 252, 2, 2, 2, 252, 0, 254, 64, 32, 16, 254";
    static final String yearData2448 = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 240, 144, 144, 254, 0";
    static final String dateNumberData2464 = "255, 252, 255, 252, 192, 12, 192, 12, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 195, 252, 195, 252, 195, 12, 195, 12, 255, 12, 255, 12, 0, 0, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 0, 255, 0, 3, 0, 3, 0, 255, 252, 255, 252, 0, 0, 254, 12, 254, 12, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 255, 252, 255, 252, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 252, 255, 252, 0, 0, 255, 252, 255, 252, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 12, 255, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0";
    static final String dateSpaceMonthData2464 = "3, 0, 3, 0, 3, 0, 3, 0";
    static final String weekData2464 = "254, 64, 32, 64, 254, 0, 124, 130, 130, 130, 124, 0, 254, 64, 32, 16, 254, 128, 128, 254, 128, 128, 0, 252, 2, 2, 2, 252, 0, 254, 146, 146, 146, 146, 252, 2, 4, 2, 252, 0, 254, 146, 146, 146, 146, 0, 254, 130, 130, 130, 124, 128, 128, 254, 128, 128, 0, 254, 16, 16, 16, 254, 0, 252, 2, 2, 2, 252, 0, 254, 144, 144, 144, 144, 0, 0, 254, 144, 152, 148, 98, 0, 0, 254, 0, 98, 146, 146, 146, 140, 0, 62, 72, 136, 72, 62, 0, 128, 128, 254, 128, 128, 98, 146, 146, 146, 140, 0, 252, 2, 2, 2, 252, 0, 254, 64, 32, 16, 254";
    static final String yearData2464 = "255, 128, 128, 128, 128, 128, 128, 128, 255, 128, 0, 0, 0, 0, 0, 0, 255, 128, 0, 0, 0, 0, 0, 0, 143, 128, 136, 128, 136, 128, 136, 128, 248, 128, 0, 0, 136, 128, 136, 128, 136, 128, 136, 128, 255, 128, 0, 0, 248, 0, 8, 0, 8, 0, 8, 0, 255, 128, 0, 0, 248, 128, 136, 128, 136, 128, 136, 128, 143, 128, 0, 0, 255, 128, 136, 128, 136, 128, 136, 128, 143, 128, 0, 0, 128, 0, 128, 0, 128, 0, 128, 0, 255, 128, 0, 0, 255, 128, 136, 128, 136, 128, 136, 128, 255, 128, 0, 0, 248, 0, 136, 0, 136, 0, 136, 0, 255, 128, 0, 0";
    static final String dateNumberData2496 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String dateSpaceMonthData2496 = "1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0";
    static final String weekData2496 = "255, 192, 255, 192, 96, 0, 48, 0, 96, 0, 255, 192, 255, 192, 0, 0, 127, 128, 255, 192, 192, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 255, 192, 255, 192, 96, 0, 48, 0, 24, 0, 255, 192, 255, 192, 192, 0, 192, 0, 255, 192, 255, 192, 192, 0, 192, 0, 0, 0, 255, 128, 255, 192, 0, 192, 0, 192, 0, 192, 255, 192, 255, 128, 0, 0, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 128, 255, 192, 1, 192, 3, 128, 1, 192, 255, 192, 255, 128, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 0, 0, 255, 192, 255, 192, 192, 192, 192, 192, 192, 192, 255, 192, 127, 128, 192, 0, 192, 0, 255, 192, 255, 192, 192, 0, 192, 0, 0, 0, 255, 192, 255, 192, 12, 0, 12, 0, 12, 0, 255, 192, 255, 192, 0, 0, 0, 0, 255, 128, 255, 192, 0, 192, 0, 192, 0, 192, 255, 192, 255, 128, 255, 192, 255, 192, 204, 0, 204, 0, 204, 0, 204, 0, 204, 0, 0, 0, 0, 0, 255, 192, 255, 192, 140, 0, 142, 0, 143, 0, 253, 192, 120, 192, 0, 0, 0, 0, 0, 0, 255, 192, 255, 192, 0, 0, 0, 0, 120, 192, 252, 192, 204, 192, 204, 192, 204, 192, 207, 192, 199, 128, 0, 0, 0, 0, 31, 192, 63, 192, 102, 0, 198, 0, 102, 0, 63, 192, 31, 192, 0, 0, 192, 0, 192, 0, 255, 192, 255, 192, 192, 0, 192, 0, 120, 192, 252, 192, 204, 192, 204, 192, 204, 192, 207, 192, 199, 128, 0, 0, 255, 128, 255, 192, 0, 192, 0, 192, 0, 192, 255, 192, 255, 128, 0, 0, 255, 192, 255, 192, 96, 0, 48, 0, 24, 0, 255, 192, 255, 192";
    static final String yearData2496 = "127, 224, 255, 240, 192, 48, 192, 48, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 16, 48, 48, 48, 112, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 48, 0, 0, 96, 112, 224, 240, 193, 176, 195, 48, 198, 48, 204, 48, 248, 48, 112, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 15, 0, 31, 0, 51, 0, 99, 0, 255, 240, 255, 240, 3, 0, 3, 0, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 192, 0, 195, 240, 199, 240, 204, 0, 248, 0, 240, 0, 0, 0, 121, 224, 255, 240, 198, 48, 198, 48, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String dateNumberData24144 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String dateSpaceMonthData24144 = "1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0";
    static final String weekData24144 = "255, 252, 255, 252, 96, 0, 48, 0, 24, 0, 48, 0, 96, 0, 255, 252, 255, 252, 0, 0, 127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 255, 252, 255, 252, 96, 0, 48, 0, 24, 0, 12, 0, 6, 0, 255, 252, 255, 252, 192, 0, 192, 0, 192, 0, 255, 252, 255, 252, 192, 0, 192, 0, 192, 0, 0, 0, 255, 248, 255, 252, 0, 12, 0, 12, 0, 12, 0, 12, 0, 12, 255, 252, 255, 248, 0, 0, 0, 0, 255, 252, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 195, 12, 195, 12, 195, 12, 255, 248, 255, 252, 0, 28, 0, 60, 0, 120, 0, 60, 0, 28, 255, 252, 255, 248, 0, 0, 255, 252, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 195, 12, 195, 12, 195, 12, 0, 0, 255, 252, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 224, 28, 127, 248, 63, 240, 192, 0, 192, 0, 192, 0, 255, 252, 255, 252, 192, 0, 192, 0, 192, 0, 0, 0, 255, 252, 255, 252, 3, 0, 3, 0, 3, 0, 3, 0, 3, 0, 255, 252, 255, 252, 0, 0, 0, 0, 255, 248, 255, 252, 0, 12, 0, 12, 0, 12, 0, 12, 0, 12, 255, 252, 255, 248, 255, 252, 255, 252, 195, 0, 195, 0, 195, 0, 195, 0, 195, 0, 195, 0, 195, 0, 0, 0, 0, 0, 255, 252, 255, 252, 195, 128, 195, 192, 195, 96, 195, 48, 195, 24, 255, 12, 126, 4, 0, 0, 0, 0, 0, 0, 0, 0, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 126, 12, 255, 12, 195, 12, 195, 12, 195, 12, 195, 12, 195, 12, 195, 252, 193, 248, 0, 0, 0, 0, 15, 252, 31, 252, 51, 0, 99, 0, 195, 0, 99, 0, 51, 0, 31, 252, 15, 252, 0, 0, 192, 0, 192, 0, 192, 0, 255, 252, 255, 252, 192, 0, 192, 0, 192, 0, 126, 12, 255, 12, 195, 12, 195, 12, 195, 12, 195, 12, 195, 12, 195, 252, 193, 248, 0, 0, 255, 248, 255, 252, 0, 12, 0, 12, 0, 12, 0, 12, 0, 12, 255, 252, 255, 248, 0, 0, 255, 252, 255, 252, 96, 0, 48, 0, 24, 0, 12, 0, 6, 0, 255, 252, 255, 252";
    static final String yearData24144 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String styleStopWatchNumberData1632 = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
    static final String styleStopWatchSpaceData1632 = "80";
    static final String styleStopWatchNumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String styleStopWatchSpaceData1664 = "51, 0, 51, 0";
    static final String styleStopWatchNumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String styleStopWatchSpaceData1696 = "51, 0, 51, 0";
    static final String styleStopWatchNumberData2448 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String styleStopWatchSpaceData2448 = "48, 192, 48, 192";
    static final String styleStopWatchNumberData2464 = "127, 248, 255, 252, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 0, 96, 60, 224, 252, 193, 204, 199, 140, 254, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 7, 192, 31, 192, 56, 192, 127, 252, 255, 252, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 195, 252, 199, 252, 252, 0, 248, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
    static final String styleStopWatchSpaceData2464 = "12, 192, 12, 192";
    static final String styleStopWatchNumberData2496 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String styleStopWatchSpaceData2496 = "28, 28, 0, 28, 28, 0, 28, 28, 0";
    static final String styleStopWatchNumberData24144 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String styleStopWatchSpaceData24144 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String styleCountDownNumberData1632 = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
    static final String styleCountDownSpaceData1632 = "80";
    static final String styleCountDownNumberData1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String styleCountDownSpaceData1664 = "51, 0, 51, 0";
    static final String styleCountDownNumberData1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String styleCountDownSpaceData1696 = "51, 0, 51, 0";
    static final String styleCountDownNumberData2448 = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
    static final String styleCountDownSpaceData2448 = "48, 192, 48, 192";
    static final String styleCountDownNumberData2464 = "127, 248, 255, 252, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 0, 96, 60, 224, 252, 193, 204, 199, 140, 254, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 7, 192, 31, 192, 56, 192, 127, 252, 255, 252, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 195, 252, 199, 252, 252, 0, 248, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
    static final String styleCountDownSpaceData2464 = "12, 192, 12, 192";
    static final String styleCountDownNumberData2496 = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
    static final String styleCountDownSpaceData2496 = "28, 28, 0, 28, 28, 0, 28, 28, 0";
    static final String styleCountDownNumberData24144 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String styleCountDownSpaceData24144 = "14, 14, 0, 14, 14, 0, 14, 14, 0";
    static final String styleScoreBoardTotalScoreNumberData_1664 = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
    static final String styleScoreBoardScoreNumberData_1664 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String styleScoreBoardTimeNumberData_1664 = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
    static final String styleScoreBoardSpaceData_1664 = "80";
    static final String styleScoreBoardTotalScoreNumberData_1696 = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
    static final String styleScoreBoardScoreNumberData_1696 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String styleScoreBoardTimeNumberData_1696 = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
    static final String styleScoreBoardSpaceData_1696 = "80";
    static final String styleScoreBoardScoreNumberData_1632 = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 242, 146, 146, 254, 0";
    static final String styleScoreBoardTotalScoreNumberData_2448 = "248, 136, 136, 248, 0, 0, 0, 248, 0, 0, 184, 168, 168, 232, 0, 168, 168, 168, 248, 0, 224, 32, 32, 248, 0, 232, 168, 168, 184, 0, 248, 168, 168, 184, 0, 128, 128, 128, 248, 0, 248, 168, 168, 248, 0, 224, 160, 160, 248, 0";
    static final String styleScoreBoardScoreNumberData_2448 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String styleScoreBoardTimeNumberData_2448 = "248, 136, 136, 248, 0, 0, 0, 248, 0, 0, 184, 168, 168, 232, 0, 168, 168, 168, 248, 0, 224, 32, 32, 248, 0, 232, 168, 168, 184, 0, 248, 168, 168, 184, 0, 128, 128, 128, 248, 0, 248, 168, 168, 248, 0, 224, 160, 160, 248, 0";
    static final String styleScoreBoardSpaceData_2448 = "80";
    static final String styleScoreBoardTotalScoreNumberData_2464 = "248, 136, 136, 248, 0, 0, 0, 248, 0, 0, 184, 168, 168, 232, 0, 168, 168, 168, 248, 0, 224, 32, 32, 248, 0, 232, 168, 168, 184, 0, 248, 168, 168, 184, 0, 128, 128, 128, 248, 0, 248, 168, 168, 248, 0, 224, 160, 160, 248, 0";
    static final String styleScoreBoardScoreNumberData_2464 = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
    static final String styleScoreBoardTimeNumberData_2464 = "248, 136, 136, 248, 0, 0, 0, 248, 0, 0, 184, 168, 168, 232, 0, 168, 168, 168, 248, 0, 224, 32, 32, 248, 0, 232, 168, 168, 184, 0, 248, 168, 168, 184, 0, 128, 128, 128, 248, 0, 248, 168, 168, 248, 0, 224, 160, 160, 248, 0";
    static final String styleScoreBoardSpaceData_2464 = "80";
    static final String styleScoreBoardTotalScoreNumberData_2496 = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 240, 144, 144, 254, 0";
    static final String styleScoreBoardScoreNumberData_2496 = "127, 254, 255, 255, 255, 255, 224, 7, 224, 7, 224, 7, 224, 7, 255, 255, 255, 255, 127, 254, 0, 0, 0, 7, 16, 7, 48, 7, 112, 7, 255, 255, 255, 255, 255, 255, 0, 7, 0, 7, 0, 7, 0, 0, 112, 15, 240, 31, 240, 63, 224, 119, 224, 231, 225, 199, 227, 135, 255, 7, 254, 7, 124, 7, 0, 0, 112, 14, 240, 15, 243, 143, 227, 135, 227, 135, 227, 135, 227, 135, 255, 255, 255, 255, 126, 126, 0, 0, 7, 224, 15, 224, 31, 224, 56, 224, 112, 224, 255, 255, 255, 255, 255, 255, 0, 224, 0, 224, 0, 0, 255, 142, 255, 143, 255, 143, 227, 135, 227, 135, 227, 135, 227, 135, 227, 255, 227, 255, 225, 254, 0, 0, 127, 254, 255, 255, 255, 255, 227, 135, 227, 135, 227, 135, 227, 135, 243, 255, 243, 255, 113, 254, 0, 0, 240, 0, 240, 0, 240, 0, 224, 0, 224, 127, 225, 255, 231, 255, 255, 128, 254, 0, 248, 0, 0, 0, 126, 126, 255, 255, 255, 255, 227, 199, 227, 199, 227, 199, 227, 199, 255, 255, 255, 255, 126, 126, 0, 0, 127, 14, 255, 143, 255, 143, 227, 135, 227, 135, 227, 135, 227, 135, 255, 255, 255, 255, 127, 254, 0, 0";
    static final String styleScoreBoardTimeNumberData_2496 = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 240, 144, 144, 254, 0";
    static final String styleScoreBoardSpaceData_2496 = "40";
    static final String styleScoreBoardTotalScoreNumberData_24144 = "255, 192, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 192, 255, 192, 0, 0, 0, 0, 0, 0, 0, 0, 255, 192, 255, 192, 0, 0, 0, 0, 0, 0, 0, 0, 207, 192, 207, 192, 204, 192, 204, 192, 204, 192, 204, 192, 252, 192, 252, 192, 0, 0, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0, 254, 0, 254, 0, 6, 0, 6, 0, 6, 0, 6, 0, 255, 192, 255, 192, 0, 0, 252, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 207, 192, 207, 192, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 207, 192, 207, 192, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 192, 255, 192, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0, 252, 192, 252, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0";
    static final String styleScoreBoardScoreNumberData_24144 = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
    static final String styleScoreBoardTimeNumberData_24144 = "255, 192, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 192, 255, 192, 0, 0, 0, 0, 0, 0, 0, 0, 255, 192, 255, 192, 0, 0, 0, 0, 0, 0, 0, 0, 207, 192, 207, 192, 204, 192, 204, 192, 204, 192, 204, 192, 252, 192, 252, 192, 0, 0, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0, 254, 0, 254, 0, 6, 0, 6, 0, 6, 0, 6, 0, 255, 192, 255, 192, 0, 0, 252, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 207, 192, 207, 192, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 207, 192, 207, 192, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 192, 255, 192, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0, 252, 192, 252, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0";
    static final String styleScoreBoardSpaceData_24144 = "51, 0, 51, 0";
    static final String colorMode1 = "0F,00,0F,10,0F,20,0F,30,0F,40,0F,50,0F,60,0F,70,0F,80,0F,90,0F,A0,0F,B0,0F,C0,0F,D0,0F,E0,\n0F,F0,0E,F0,0D,F0,0C,F0,0B,F0,0A,F0,09,F0,08,F0,07,F0,06,F0,05,F0,04,F0,03,F0,02,F0,01,F0,\n00,F0,00,F1,00,F2,00,F3,00,F4,00,F5,00,F6,00,F7,00,F8,00,F9,00,FA,00,FB,00,FC,00,FD,00,FE,\n00,FF,00,EF,00,DF,00,CF,00,BF,00,AF,00,9F,00,8F,00,7F,00,6F,00,5F,00,4F,00,3F,00,2F,00,1F,\n00,0F,01,0F,02,0F,03,0F,04,0F,05,0F,06,0F,07,0F,08,0F,09,0F,0A,0F,0B,0F,0C,0F,0D,0F,0E,0F,\n0F,0F,0F,0E,0F,0D,0F,0C,0F,0B,0F,0A,0F,09,0F,08,0F,07,0F,06,0F,05,0F,04,0F,03,0F,02,0F,01";
    static final String colorMode2 = "0F,00,0F,10,0F,20,0F,30,0F,40,0F,50,0F,60,0F,70,0F,80,0F,90,0F,A0,0F,B0,0F,C0,0F,D0,0F,E0,\n0F,F0,0E,F0,0D,F0,0C,F0,0B,F0,0A,F0,09,F0,08,F0,07,F0,06,F0,05,F0,04,F0,03,F0,02,F0,01,F0,\n00,F0,00,F1,00,F2,00,F3,00,F4,00,F5,00,F6,00,F7,00,F8,00,F9,00,FA,00,FB,00,FC,00,FD,00,FE,\n00,FF,00,EF,00,DF,00,CF,00,BF,00,AF,00,9F,00,8F,00,7F,00,6F,00,5F,00,4F,00,3F,00,2F,00,1F,\n00,0F,01,0F,02,0F,03,0F,04,0F,05,0F,06,0F,07,0F,08,0F,09,0F,0A,0F,0B,0F,0C,0F,0D,0F,0E,0F,\n0F,0F,0F,0E,0F,0D,0F,0C,0F,0B,0F,0A,0F,09,0F,08,0F,07,0F,06,0F,05,0F,04,0F,03,0F,02,0F,01";
    static final String colorMode4 = "0F,00,0F,10,0F,20,0F,30,0F,40,0F,50,0F,60,0F,70,0F,80,0F,90,0F,A0,0F,B0,0F,C0,0F,D0,0F,E0,\n0F,F0,0E,F0,0D,F0,0C,F0,0B,F0,0A,F0,09,F0,08,F0,07,F0,06,F0,05,F0,04,F0,03,F0,02,F0,01,F0,\n00,F0,00,F1,00,F2,00,F3,00,F4,00,F5,00,F6,00,F7,00,F8,00,F9,00,FA,00,FB,00,FC,00,FD,00,FE,\n00,FF,00,EF,00,DF,00,CF,00,BF,00,AF,00,9F,00,8F,00,7F,00,6F,00,5F,00,4F,00,3F,00,2F,00,1F,\n00,0F,01,0F,02,0F,03,0F,04,0F,05,0F,06,0F,07,0F,08,0F,09,0F,0A,0F,0B,0F,0C,0F,0D,0F,0E,0F,\n0F,0F,0F,0E,0F,0D,0F,0C,0F,0B,0F,0A,0F,09,0F,08,0F,07,0F,06,0F,05,0F,04,0F,03,0F,02,0F,01";
    static final String colorMode5 = "0F,00,0F,10,0F,20,0F,30,0F,40,0F,50,0F,60,0F,70,0F,80,0F,90,0F,A0,0F,B0,0F,C0,0F,D0,0F,E0,\n0F,F0,0E,F0,0D,F0,0C,F0,0B,F0,0A,F0,09,F0,08,F0,07,F0,06,F0,05,F0,04,F0,03,F0,02,F0,01,F0,\n00,F0,00,F1,00,F2,00,F3,00,F4,00,F5,00,F6,00,F7,00,F8,00,F9,00,FA,00,FB,00,FC,00,FD,00,FE,\n00,FF,00,EF,00,DF,00,CF,00,BF,00,AF,00,9F,00,8F,00,7F,00,6F,00,5F,00,4F,00,3F,00,2F,00,1F,\n00,0F,01,0F,02,0F,03,0F,04,0F,05,0F,06,0F,07,0F,08,0F,09,0F,0A,0F,0B,0F,0C,0F,0D,0F,0E,0F,\n0F,0F,0F,0E,0F,0D,0F,0C,0F,0B,0F,0A,0F,09,0F,08,0F,07,0F,06,0F,05,0F,04,0F,03,0F,02,0F,01";
    static final String colorMode6 = "0F,00,0F,10,0F,20,0F,30,0F,40,0F,50,0F,60,0F,70,0F,80,0F,90,0F,A0,0F,B0,0F,C0,0F,D0,0F,E0,\n0F,F0,0E,F0,0D,F0,0C,F0,0B,F0,0A,F0,09,F0,08,F0,07,F0,06,F0,05,F0,04,F0,03,F0,02,F0,01,F0,\n00,F0,00,F1,00,F2,00,F3,00,F4,00,F5,00,F6,00,F7,00,F8,00,F9,00,FA,00,FB,00,FC,00,FD,00,FE,\n00,FF,00,EF,00,DF,00,CF,00,BF,00,AF,00,9F,00,8F,00,7F,00,6F,00,5F,00,4F,00,3F,00,2F,00,1F,\n00,0F,01,0F,02,0F,03,0F,04,0F,05,0F,06,0F,07,0F,08,0F,09,0F,0A,0F,0B,0F,0C,0F,0D,0F,0E,0F,\n0F,0F,0F,0E,0F,0D,0F,0C,0F,0B,0F,0A,0F,09,0F,08,0F,07,0F,06,0F,05,0F,04,0F,03,0F,02,0F,01";
    static final String colorMode7 = "0F,00,0F,00,0F,00,0F,00,00,F0,00,F0,00,F0,00,F0,00,0F,00,0F,00,0F,00,0F";
    static final String colorMode8 = "0F,00,0F,00,0F,00,0F,00,00,F0,00,F0,00,F0,00,F0,00,0F,00,0F,00,0F,00,0F";
    static final String colorMode9 = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
    static final String colorMode10 = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n0F,F0,0F,F0,0F,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
    static final String colorMode11 = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
    static final String colorMode12 = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
    static final String colorMode13 = "0F,00,00,F0,00,0F,0F,F0,00,FF,0F,0F";
    static final String colorMode14 = "0F,00,00,0F";
    static final String colorMode15 = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
    static final String colorMode16 = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
    static final String colorMode17 = "0F,00,0F,00,0F,00,00,00,00,00,\n0F,F0,0F,F0,0F,F0,00,00,00,00,\n00,F0,00,F0,00,F0,00,00,00,00,\n00,FF,00,FF,00,FF,00,00,00,00,\n00,0F,00,0F,00,0F,00,00,00,00,\n0F,0F,0F,0F,0F,0F,00,00,00,00";
    static final String colorMode18 = "0F,00,0F,00,0F,00,00,00,00,00,\n0F,F0,0F,F0,0F,F0,00,00,00,00,\n00,F0,00,F0,00,F0,00,00,00,00,\n00,FF,00,FF,00,FF,00,00,00,00,\n00,0F,00,0F,00,0F,00,00,00,00,\n0F,0F,0F,0F,0F,0F,00,00,00,00";
    static final String colorMode19 = "0F,00,0D,00,0B,00,09,00,07,00,05,00,03,00,01,00";
    static final String colorMode20 = "01,00,03,00,05,00,07,00,09,00,0B,00,0D,00,0F,00";
    static final String colorMode21 = "00,F0,00,D0,00,B0,00,90,00,70,00,50,00,30,00,10,";
    static final String colorMode22 = "00,10,00,30,00,50,00,70,00,90,00,B0,00,D0,00,F0";
    static final String colorMode23 = "00,0F,00,0D,00,0B,00,09,00,07,00,05,00,03,00,01";
    static final String colorMode24 = "00,01,00,03,00,05,00,07,00,09,00,0B,00,0D,00,0F";
    static final String colorMode25 = "0F,F0,0D,D0,0B,B0,09,90,07,70,05,50,03,30,01,10";
    static final String colorMode26 = "01,10,03,30,05,50,07,70,09,90,0B,B0,0D,D0,0F,F0";
    static final String colorMode27 = "0F,0F,0D,0D,0B,0B,09,09,07,07,05,05,03,03,01,01";
    static final String colorMode28 = "01,01,03,03,05,05,07,07,09,09,0B,0B,0D,0D,0F,0F";
    static final String colorMode29 = "0F,00,0D,00,0B,00,09,00,07,00,05,00,03,00,01,00,\n00,F0,00,D0,00,B0,00,90,00,70,00,50,00,30,00,10,\n00,0F,00,0D,00,0B,00,09,00,07,00,05,00,03,00,01,\n0F,F0,0D,D0,0B,B0,09,90,07,70,05,50,03,30,01,10,\n00,FF,00,DD,00,BB,00,99,00,77,00,55,00,33,00,11,\n0F,0F,0D,0D,0B,0B,09,09,07,07,05,05,03,03,01,01";
    static final String colorMode30 = "01,00,03,00,05,00,07,00,09,00,0B,00,0D,00,0F,00,\n00,10,00,30,00,50,00,70,00,90,00,B0,00,D0,00,F0,\n00,01,00,03,00,05,00,07,00,09,00,0B,00,0D,00,0F,\n01,10,03,30,05,50,07,70,09,90,0B,B0,0D,D0,0F,F0,\n00,11,00,33,00,55,00,77,00,99,00,BB,00,DD,00,FF,\n01,01,03,03,05,05,07,07,09,09,0B,0B,0D,0D,0F,0F";
    static final String colorMode31 = "0F,00,00,F0,00,0F,0F,F0,00,FF,0F,0F";

    public static byte[] readStream(InputStream inStream) throws Exception {
        ByteArrayOutputStream outSteam = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int len = -1;
        while ((len = inStream.read(buffer)) != -1) {
            outSteam.write(buffer, 0, len);
        }
        outSteam.close();
        inStream.close();
        return outSteam.toByteArray();
    }

    public static List<String> getOTAData(Context context) {
        byte[] data = null;
        try {
            InputStream in = context.getResources().getAssets().open(OTA_FILE_NAME);
            data = SendDataUtils.readStream(in);
            in.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
        return SendDataUtils.byte2hex(data);
    }

    public static List<String> convertEnd(List<String> data) {
        int result = Integer.valueOf("00", 16);
        for (String temp : data) {
            result ^= Integer.valueOf(temp, 16).intValue();
        }
        return SendDataUtils.getHexListStringForInt(result);
    }

    private static List<String> getSendDataWithInfo(List<String> data) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("01");
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.addAll(SendDataUtils.getDataStringLength(data));
        tempResult.addAll(data);
        result.addAll(SendDataUtils.convertData(tempResult, 0));
        result.add("03");
        return result;
    }

    private static List<String> convertData(List<String> datas, int index) {
        int tempIndex;
        List<String> resultString = datas;
        for (int i = tempIndex = index; i < datas.size(); ++i) {
            String temp = datas.get(i);
            int tempValue = Integer.valueOf(temp, 16);
            if (tempValue <= Integer.parseInt("00", 16) || tempValue >= Integer.valueOf("04", 16)) continue;
            resultString.add(i, "02");
            resultString.set(i + 1, SendDataUtils.getHexStringForInt(tempValue ^= Integer.valueOf("04", 16).intValue()));
            if (i + 2 > resultString.size() - 1) {
                return resultString;
            }
            return SendDataUtils.convertData(resultString, i + 2);
        }
        return resultString;
    }

    public static List<String> recoverData(List<String> data) {
        List<Object> targetData = new ArrayList();
        if (data.size() > 2 && Integer.parseInt(data.get(0), 16) == Integer.parseInt("01", 16) && Integer.parseInt(data.get(data.size() - 1), 16) == Integer.parseInt("03", 16)) {
            targetData = data.subList(1, data.size() - 1);
        }
        ArrayList<String> result = new ArrayList<String>();
        for (int i = 0; i < targetData.size(); ++i) {
            if (Integer.parseInt((String)targetData.get(i), 16) != Integer.parseInt("02", 16)) {
                result.add((String)targetData.get(i));
                continue;
            }
            if (i + 1 >= targetData.size()) continue;
            int tempValue = Integer.valueOf((String)targetData.get(i + 1), 16);
            result.add(SendDataUtils.getHexStringForInt(tempValue ^= Integer.valueOf("04", 16).intValue()));
            ++i;
        }
        ArrayList<String> finalResult = new ArrayList<String>();
        for (int i = 2; i < result.size(); ++i) {
            finalResult.add((String)result.get(i));
        }
        return finalResult;
    }

    public static List<List<String>> getDataPacket(List<String> inputData, String type) {
        int i;
        ArrayList<List<String>> result = new ArrayList<List<String>>();
        ArrayList<List<String>> tempListString = new ArrayList<List<String>>();
        int count = inputData.size() / 1024;
        int rest = inputData.size() % 1024;
        for (i = 0; i < count; ++i) {
            List<String> tempStr = inputData.subList(i * 1024, (i + 1) * 1024);
            tempListString.add(tempStr);
        }
        if (rest > 0) {
            List<String> tempStr = inputData.subList(count * 1024, inputData.size());
            tempListString.add(tempStr);
        }
        for (i = 0; i < tempListString.size(); ++i) {
            ArrayList<String> secondData = new ArrayList<String>();
            secondData.add("00");
            secondData.addAll(SendDataUtils.getHexListStringForIntWithFourByte(inputData));
            secondData.addAll(SendDataUtils.getHexListStringForIntWithTwo(i));
            secondData.addAll(SendDataUtils.getHexListStringForIntWithTwo(((List)tempListString.get(i)).size()));
            secondData.addAll((Collection)tempListString.get(i));
            secondData.addAll(SendDataUtils.convertEnd(secondData));
            ArrayList<String> tempResult = new ArrayList<String>();
            tempResult.add(type);
            tempResult.addAll(secondData);
            result.add(SendDataUtils.getSendDataWithInfo(tempResult));
        }
        return result;
    }

    public static List<String> getDataWithFrameProgramContent(Jotus.CoolleduxFrameProgramContent frameProgramContent) {
        SdkLog.i(TAG, "getDataWithFrameProgramContent>>>" + frameProgramContent.toString());
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.add("04");
        for (int i = 0; i < 7; ++i) {
            tempResult.add("00");
        }
        tempResult.add(SendDataUtils.getHexStringForInt(frameProgramContent.layerType));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(frameProgramContent.startColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(frameProgramContent.startRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(frameProgramContent.showWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(frameProgramContent.showHeight));
        tempResult.add(SendDataUtils.getHexStringForInt(frameProgramContent.frameShowType));
        tempResult.add(SendDataUtils.getHexStringForInt(frameProgramContent.speed));
        if (frameProgramContent.frameType == 1) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorFulFrameTypeOne.size()));
            tempResult.addAll(colorFulFrameTypeOne);
        } else if (frameProgramContent.frameType == 2) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorFulFrameTypeTwo.size()));
            tempResult.addAll(colorFulFrameTypeTwo);
        } else if (frameProgramContent.frameType == 3) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorFulFrameTypeThree.size()));
            tempResult.addAll(colorFulFrameTypeThree);
        } else if (frameProgramContent.frameType == 4) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorFulFrameTypeFour.size()));
            tempResult.addAll(colorFulFrameTypeFour);
        } else if (frameProgramContent.frameType == 5) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(threeColorFrameTypeOne.size()));
            tempResult.addAll(threeColorFrameTypeOne);
        } else if (frameProgramContent.frameType == 6) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(threeColorFrameTypeTwo.size()));
            tempResult.addAll(threeColorFrameTypeTwo);
        } else if (frameProgramContent.frameType == 7) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(threeColorFrameTypeThree.size()));
            tempResult.addAll(threeColorFrameTypeThree);
        } else if (frameProgramContent.frameType == 8) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(redColorFrameTypeOne.size()));
            tempResult.addAll(redColorFrameTypeOne);
        } else if (frameProgramContent.frameType == 9) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(redColorFrameTypeTwo.size()));
            tempResult.addAll(redColorFrameTypeTwo);
        } else if (frameProgramContent.frameType == 10) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(redColorFrameTypeThree.size()));
            tempResult.addAll(redColorFrameTypeThree);
        } else if (frameProgramContent.frameType == 11) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(fourColorFrameTypeOne.size()));
            tempResult.addAll(fourColorFrameTypeOne);
        } else if (frameProgramContent.frameType == 12) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(fourColorFrameTypeTwo.size()));
            tempResult.addAll(fourColorFrameTypeTwo);
        } else if (frameProgramContent.frameType == 13) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(fourColorFrameTypeThree.size()));
            tempResult.addAll(fourColorFrameTypeThree);
        } else if (frameProgramContent.frameType == 14) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(fourColorFrameTypeFour.size()));
            tempResult.addAll(fourColorFrameTypeFour);
        } else if (frameProgramContent.frameType == 15) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(greenColorFrameTypeOne.size()));
            tempResult.addAll(greenColorFrameTypeOne);
        } else if (frameProgramContent.frameType == 16) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(greenColorFrameTypeTwo.size()));
            tempResult.addAll(greenColorFrameTypeTwo);
        } else if (frameProgramContent.frameType == 17) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(greenColorFrameTypeThree.size()));
            tempResult.addAll(greenColorFrameTypeThree);
        } else if (frameProgramContent.frameType == 18) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(yellowColorFrameTypeOne.size()));
            tempResult.addAll(yellowColorFrameTypeOne);
        } else if (frameProgramContent.frameType == 19) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(yellowColorFrameTypeTwo.size()));
            tempResult.addAll(yellowColorFrameTypeTwo);
        } else if (frameProgramContent.frameType == 20) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(yellowColorFrameTypeThree.size()));
            tempResult.addAll(yellowColorFrameTypeThree);
        }
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static List<String> getDataFromHexString(String input) {
        ArrayList<String> result = new ArrayList<String>();
        List<String> tempResult = Arrays.asList(input.split(","));
        for (String item : tempResult) {
            result.add(item.substring(2));
        }
        return result;
    }

    public static List<String> getSplitDataStringByDot(String input) {
        ArrayList<String> result = new ArrayList<String>();
        List<String> tempResult = Arrays.asList(input.split(","));
        for (String item : tempResult) {
            result.add(item.trim());
        }
        return result;
    }

    public static List<String> getHexDataStringByDot(List<String> input) {
        ArrayList<String> numbersHexString = new ArrayList<String>();
        for (String item : input) {
            int intValue = Integer.valueOf(item.trim());
            numbersHexString.addAll(SendDataUtils.getHexListStringForWithOneByte(intValue));
        }
        return numbersHexString;
    }

    public static List<String> getDataWithTextAutoColorProgramContent(Jotus.CoolleduxTextAutoColorProgramContent textAutoColorProgramContent) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.add("05");
        for (int i = 0; i < 7; ++i) {
            tempResult.add("00");
        }
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textAutoColorProgramContent.startColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textAutoColorProgramContent.startRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textAutoColorProgramContent.showWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textAutoColorProgramContent.showHeight));
        if (textAutoColorProgramContent.autoColorType == 1) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeOne.size()));
            tempResult.addAll(colorTypeOne);
        } else if (textAutoColorProgramContent.autoColorType == 2) {
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeTwo.size()));
            tempResult.addAll(colorTypeTwo);
        } else if (textAutoColorProgramContent.autoColorType == 3) {
            tempResult.add(SendDataUtils.getHexStringForInt(2));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeThree.size()));
            tempResult.addAll(colorTypeThree);
        } else if (textAutoColorProgramContent.autoColorType == 4) {
            tempResult.add(SendDataUtils.getHexStringForInt(3));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(2));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeFour.size()));
            tempResult.addAll(colorTypeFour);
        } else if (textAutoColorProgramContent.autoColorType == 5) {
            tempResult.add(SendDataUtils.getHexStringForInt(3));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(3));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeFive.size()));
            tempResult.addAll(colorTypeFive);
        } else if (textAutoColorProgramContent.autoColorType == 6) {
            tempResult.add(SendDataUtils.getHexStringForInt(4));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(4));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeSix.size()));
            tempResult.addAll(colorTypeSix);
        } else if (textAutoColorProgramContent.autoColorType == 7) {
            tempResult.add(SendDataUtils.getHexStringForInt(4));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(5));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeSeven.size()));
            tempResult.addAll(colorTypeSeven);
        } else if (textAutoColorProgramContent.autoColorType == 8) {
            tempResult.add(SendDataUtils.getHexStringForInt(5));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeEight.size()));
            tempResult.addAll(colorTypeEight);
        } else if (textAutoColorProgramContent.autoColorType == 9) {
            tempResult.add(SendDataUtils.getHexStringForInt(6));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeNine.size()));
            tempResult.addAll(colorTypeNine);
        } else if (textAutoColorProgramContent.autoColorType == 10) {
            tempResult.add(SendDataUtils.getHexStringForInt(6));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeTen.size()));
            tempResult.addAll(colorTypeTen);
        } else if (textAutoColorProgramContent.autoColorType == 11) {
            tempResult.add(SendDataUtils.getHexStringForInt(7));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeEleven.size()));
            tempResult.addAll(colorTypeEleven);
        } else if (textAutoColorProgramContent.autoColorType == 12) {
            tempResult.add(SendDataUtils.getHexStringForInt(7));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeTwelve.size()));
            tempResult.addAll(colorTypeTwelve);
        } else if (textAutoColorProgramContent.autoColorType == 13) {
            tempResult.add(SendDataUtils.getHexStringForInt(8));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeThirteen.size()));
            tempResult.addAll(colorTypeThirteen);
        } else if (textAutoColorProgramContent.autoColorType == 14) {
            tempResult.add(SendDataUtils.getHexStringForInt(8));
            tempResult.add(SendDataUtils.getHexStringForInt(textAutoColorProgramContent.speed));
            tempResult.add(SendDataUtils.getHexStringForInt(1));
            tempResult.add(SendDataUtils.getHexStringForInt(0));
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(colorTypeFourTeen.size()));
            tempResult.addAll(colorTypeFourTeen);
        }
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static BaseUtils.TextColorData getTextCustomColorDataForEmoji(Jotus.CoolleduxTextCustomColorProgramContent textCustomColorProgramContent, CreateDataUtils font) {
        return font.getFontByteCustomColorDataCoolleduxForEmoji(textCustomColorProgramContent);
    }

    public static List<String> getDataWithTextCustomColorProgramContent(Jotus.CoolleduxTextCustomColorProgramContent textCustomColorProgramContent) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.add("06");
        for (int i = 0; i < 5; ++i) {
            tempResult.add("00");
        }
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textCustomColorProgramContent.moveSpace));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textCustomColorProgramContent.startColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textCustomColorProgramContent.startRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textCustomColorProgramContent.showWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textCustomColorProgramContent.showHeight));
        tempResult.add(SendDataUtils.getHexStringForInt(textCustomColorProgramContent.mode));
        tempResult.add(SendDataUtils.getHexStringForInt(textCustomColorProgramContent.speed));
        tempResult.add(SendDataUtils.getHexStringForInt(textCustomColorProgramContent.stayTime));
        tempResult.add("00");
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textCustomColorProgramContent.textEmojiItems.textEmojiItems.size()));
        BaseUtils.TextColorData textData = SendDataUtils.getTextCustomColorDataForEmoji(textCustomColorProgramContent, CreateDataUtils.getInstance());
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textData.allTextWidth));
        tempResult.addAll(textData.allTextWidths);
        tempResult.addAll(textData.allTextColors);
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static List<String> getDataWithTextContentProgramContent(Jotus.CoolleduxTextContentProgramContent textContentProgramContent) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.add("01");
        for (int i = 0; i < 7; ++i) {
            tempResult.add("00");
        }
        tempResult.add(SendDataUtils.getHexStringForInt(textContentProgramContent.layerType));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textContentProgramContent.startColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textContentProgramContent.startRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textContentProgramContent.showWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textContentProgramContent.showHeight));
        tempResult.add(SendDataUtils.getHexStringForInt(textContentProgramContent.mode));
        tempResult.add(SendDataUtils.getHexStringForInt(textContentProgramContent.speed));
        tempResult.add(SendDataUtils.getHexStringForInt(textContentProgramContent.stayTime));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textContentProgramContent.moveSpace));
        List<String> textData = CreateDataUtils.getInstance().getFontByteDataCoolleduxForEmoji(textContentProgramContent);
        tempResult.addAll(textData);
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static List<String> getAnimationData(List<List<BaseUtils.DrawItem>> listDrawItems, int column, int row) {
        List<String> result = SendDataUtils.getAnimationDataColor(listDrawItems, column, row);
        return result;
    }

    public static List<String> getAnimationDataColor(List<List<BaseUtils.DrawItem>> listDrawItems, int column, int row) {
        ArrayList<String> result = new ArrayList<String>();
        for (List<BaseUtils.DrawItem> listDrawItem : listDrawItems) {
            for (int i = 0; i < column; ++i) {
                for (int j = 0; j < row; ++j) {
                    int index = j * column + i;
                    BaseUtils.DrawItem drawItem = listDrawItem.get(index);
                    result.addAll(ColorUtils.getColorDataWithColorWithRGB444Transfer(drawItem.color));
                }
            }
        }
        return result;
    }

    public static List<String> getDataWithAnimationCombineProgram(Jotus.CoolleduxAnimationProgramContent animationProgramContent) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.add("03");
        tempResult.add("01");
        for (int i = 0; i < 6; ++i) {
            tempResult.add("00");
        }
        tempResult.add(SendDataUtils.getHexStringForInt(animationProgramContent.layerType));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(animationProgramContent.startColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(animationProgramContent.startRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(animationProgramContent.showWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(animationProgramContent.showHeight));
        tempResult.add("00");
        List<String> animationData = SendDataUtils.getAnimationData(animationProgramContent.listDrawItems, animationProgramContent.showWidth, animationProgramContent.showHeight);
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(animationProgramContent.listDrawItems.size()));
        if (null != animationProgramContent.delays && animationProgramContent.delays.size() > 0) {
            for (int i = 0; i < animationProgramContent.delays.size(); ++i) {
                tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(animationProgramContent.delays.get(i)));
            }
        } else {
            for (int i = 0; i < animationProgramContent.listDrawItems.size(); ++i) {
                tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(animationProgramContent.speed));
            }
        }
        tempResult.addAll(animationData);
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static List<String> getGraffitiData(List<BaseUtils.DrawItem> drawItems, int column, int row) {
        List<String> result = SendDataUtils.getDrawListDataFColor(drawItems, column, row);
        return result;
    }

    public static List<String> getDrawListDataFColor(List<BaseUtils.DrawItem> drawItems, int column, int row) {
        ArrayList<String> result = new ArrayList<String>();
        for (int i = 0; i < column; ++i) {
            for (int j = 0; j < row; ++j) {
                int index = j * column + i;
                BaseUtils.DrawItem drawItem = drawItems.get(index);
                result.addAll(ColorUtils.getColorDataWithColorWithRGB444Transfer(drawItem.color));
            }
        }
        return result;
    }

    public static List<BaseUtils.DrawItem> adjustPowerGraffiti(List<BaseUtils.DrawItem> drawItems) {
        List<BaseUtils.DrawItem> result = drawItems;
        int size = result.size();
        long totalColorValue = 0L;
        for (BaseUtils.DrawItem item : result) {
            int color = item.color;
            int red = Color.red((int)color);
            int green = Color.green((int)color);
            int blue = Color.blue((int)color);
            totalColorValue += (long)red;
            totalColorValue += (long)green;
            totalColorValue += (long)blue;
        }
        long maxValue = 612 * size;
        if (totalColorValue > maxValue) {
            float scale = (float)maxValue / (float)totalColorValue;
            for (BaseUtils.DrawItem item : result) {
                int color = item.color;
                int red = Color.red((int)color);
                int green = Color.green((int)color);
                int blue = Color.blue((int)color);
                red = (int)(scale * (float)red);
                green = (int)(scale * (float)green);
                blue = (int)(scale * (float)blue);
                item.color = Color.rgb((int)red, (int)green, (int)blue);
            }
        }
        return result;
    }

    public static List<BaseUtils.DrawItem> adjustPowerGraffiti(List<BaseUtils.DrawItem> drawItems, int column) {
        List<BaseUtils.DrawItem> result = drawItems;
        if (column > 96) {
            result = SendDataUtils.adjustPowerGraffiti(result);
        }
        return result;
    }

    public static List<List<BaseUtils.DrawItem>> adjustPowerAnimation(List<List<BaseUtils.DrawItem>> listDrawItems, int column) {
        ArrayList<List<BaseUtils.DrawItem>> result = new ArrayList();
        if (column > 96) {
            for (List<BaseUtils.DrawItem> item : listDrawItems) {
                result.add(SendDataUtils.adjustPowerGraffiti(item));
            }
        } else {
            result = listDrawItems;
        }
        return result;
    }

    public static List<BaseUtils.DrawItem> deleteEmptyColumnForDrawItems(List<BaseUtils.DrawItem> drawItems, int column, int row) {
        BaseUtils.DrawItem drawItem;
        int index;
        int j;
        boolean columnEmpty;
        int i;
        ArrayList<BaseUtils.DrawItem> result = new ArrayList<BaseUtils.DrawItem>();
        int leftStartColumn = 0;
        int rightStartColumn = column - 1;
        int leftColumnIndex = 0;
        int rightColumnIndex = column - 1;
        for (i = leftStartColumn; i < column; ++i) {
            columnEmpty = true;
            for (j = 0; j < row; ++j) {
                index = j * column + i;
                drawItem = drawItems.get(index);
                if (drawItem.color == -16777216 || drawItem.color == 0) continue;
                columnEmpty = false;
                break;
            }
            if (columnEmpty) continue;
            leftColumnIndex = i;
            break;
        }
        for (i = rightStartColumn; i >= 0; --i) {
            columnEmpty = true;
            for (j = 0; j < row; ++j) {
                index = j * column + i;
                drawItem = drawItems.get(index);
                if (drawItem.color == -16777216 || drawItem.color == 0) continue;
                columnEmpty = false;
                break;
            }
            if (columnEmpty) continue;
            rightColumnIndex = i;
            break;
        }
        for (i = leftColumnIndex; i <= rightColumnIndex; ++i) {
            for (int j2 = 0; j2 < row; ++j2) {
                int index2 = j2 * column + i;
                BaseUtils.DrawItem drawItem2 = drawItems.get(index2);
                result.add(drawItem2);
            }
        }
        return result;
    }

    public static List<String> getDrawListDataColorAndDeleteEmptyColumn(List<BaseUtils.DrawItem> drawItems, int column, int row) {
        BaseUtils.DrawItem drawItem;
        int index;
        int j;
        boolean columnEmpty;
        int i;
        ArrayList<String> result = new ArrayList<String>();
        int leftStartColumn = 0;
        int rightStartColumn = column - 1;
        int leftColumnIndex = 0;
        int rightColumnIndex = column - 1;
        for (i = leftStartColumn; i < column; ++i) {
            columnEmpty = true;
            for (j = 0; j < row; ++j) {
                index = j * column + i;
                drawItem = drawItems.get(index);
                if (drawItem.color == -16777216 || drawItem.color == 0) continue;
                columnEmpty = false;
                break;
            }
            if (columnEmpty) continue;
            leftColumnIndex = i;
            break;
        }
        for (i = rightStartColumn; i >= 0; --i) {
            columnEmpty = true;
            for (j = 0; j < row; ++j) {
                index = j * column + i;
                drawItem = drawItems.get(index);
                if (drawItem.color == -16777216 || drawItem.color == 0) continue;
                columnEmpty = false;
                break;
            }
            if (columnEmpty) continue;
            rightColumnIndex = i;
            break;
        }
        for (i = leftColumnIndex; i <= rightColumnIndex; ++i) {
            for (int j2 = 0; j2 < row; ++j2) {
                int index2 = j2 * column + i;
                BaseUtils.DrawItem drawItem2 = drawItems.get(index2);
                result.addAll(ColorUtils.getColorDataWithColorWithRGB444Transfer(drawItem2.color));
            }
        }
        return result;
    }

    public static List<String> getDataWithGraffitiCombineProgram(Jotus.CoolleduxGraffitiProgramContent graffitiProgramContent) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.add("02");
        for (int i = 0; i < 7; ++i) {
            tempResult.add("00");
        }
        tempResult.add(SendDataUtils.getHexStringForInt(graffitiProgramContent.layerType));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(graffitiProgramContent.startColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(graffitiProgramContent.startRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(graffitiProgramContent.showWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(graffitiProgramContent.showHeight));
        tempResult.add(SendDataUtils.getHexStringForInt(graffitiProgramContent.mode));
        tempResult.add(SendDataUtils.getHexStringForInt(graffitiProgramContent.speed));
        tempResult.add(SendDataUtils.getHexStringForInt(graffitiProgramContent.stayTime));
        List<String> graffitiData = SendDataUtils.getGraffitiData(graffitiProgramContent.drawItems, graffitiProgramContent.showWidth, graffitiProgramContent.showHeight);
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithFourByte(graffitiData.size()));
        tempResult.addAll(graffitiData);
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static List<String> getDataWithClockCombineProgram(Jotus.CoolleduxClockProgramContent clockProgramContent) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        int styleIndex = clockProgramContent.styleIndex;
        tempResult.add("07");
        for (int i = 0; i < 7; ++i) {
            tempResult.add("00");
        }
        tempResult.add(SendDataUtils.getHexStringForInt(clockProgramContent.layerType));
        boolean is24HourShowMode = clockProgramContent.is24HourShowMode;
        boolean isDateShowMode = clockProgramContent.isDateShowMode;
        boolean isSpaceShing = clockProgramContent.isSpaceShing;
        if (is24HourShowMode) {
            if (isSpaceShing) {
                tempResult.add("03");
            } else {
                tempResult.add("01");
            }
        } else if (isSpaceShing) {
            tempResult.add("02");
        } else {
            tempResult.add("00");
        }
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.showTime));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.numHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.numWidth));
        String numberName = "";
        if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 32) {
            if (styleIndex == 1) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 2) {
                numberName = "254, 130, 130, 130, 254, 0, 0, 0, 254, 0, 0, 0, 158, 146, 146, 146, 242, 0, 146, 146, 146, 146, 254, 0, 240, 16, 16, 16, 254, 0, 242, 146, 146, 146, 158, 0, 254, 146, 146, 146, 158, 0, 128, 128, 128, 128, 254, 0, 254, 146, 146, 146, 254, 0, 242, 146, 146, 146, 254, 0";
            } else if (styleIndex == 3) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 4) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 5) {
                numberName = "254, 130, 130, 130, 254, 0, 0, 0, 254, 0, 0, 0, 158, 146, 146, 146, 242, 0, 146, 146, 146, 146, 254, 0, 240, 16, 16, 16, 254, 0, 242, 146, 146, 146, 158, 0, 254, 146, 146, 146, 158, 0, 128, 128, 128, 128, 254, 0, 254, 146, 146, 146, 254, 0, 242, 146, 146, 146, 254, 0";
            } else if (styleIndex == 6) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 7) {
                numberName = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 242, 146, 146, 254, 0";
            } else if (styleIndex == 8) {
                numberName = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 242, 146, 146, 254, 0";
            } else if (styleIndex == 9) {
                numberName = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
            }
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
            if (styleIndex == 1) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 2) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 3) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 4) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 5) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 6) {
                numberName = style6NumberData1664;
            } else if (styleIndex == 7) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 8) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 9) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 10) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 11) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 12) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 13) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 14) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 15) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 16) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 17) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            }
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
            if (styleIndex == 1) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 2) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 3) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 4) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 5) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 6) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 7) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 8) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 9) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 10) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 11) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 12) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 13) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 14) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 15) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 16) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 17) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            }
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            if (styleIndex == 1) {
                numberName = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
            } else if (styleIndex == 2) {
                numberName = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
            } else if (styleIndex == 3) {
                numberName = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
            } else if (styleIndex == 4) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
            } else if (styleIndex == 5) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 6) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 7) {
                numberName = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
            } else if (styleIndex == 8) {
                numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
            } else if (styleIndex == 9) {
                numberName = "127, 248, 255, 252, 192, 12, 192, 12, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 224, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 12, 0, 0, 96, 60, 224, 124, 192, 204, 193, 140, 195, 12, 198, 12, 252, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 15, 192, 31, 192, 48, 192, 96, 192, 255, 252, 255, 252, 0, 192, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 192, 0, 195, 252, 199, 252, 204, 0, 248, 0, 240, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
            } else if (styleIndex == 10) {
                numberName = style10NumberData2448;
            }
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            if (styleIndex == 1) {
                numberName = "255, 252, 255, 252, 192, 12, 192, 12, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 195, 252, 195, 252, 195, 12, 195, 12, 255, 12, 255, 12, 0, 0, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 0, 255, 0, 3, 0, 3, 0, 255, 252, 255, 252, 0, 0, 254, 12, 254, 12, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 255, 252, 255, 252, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 252, 255, 252, 0, 0, 255, 252, 255, 252, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 12, 255, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0";
            } else if (styleIndex == 2) {
                numberName = "255, 252, 255, 252, 192, 12, 192, 12, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 195, 252, 195, 252, 195, 12, 195, 12, 255, 12, 255, 12, 0, 0, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 0, 255, 0, 3, 0, 3, 0, 255, 252, 255, 252, 0, 0, 254, 12, 254, 12, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 255, 252, 255, 252, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 252, 255, 252, 0, 0, 255, 252, 255, 252, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 12, 255, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0";
            } else if (styleIndex == 3) {
                numberName = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
            } else if (styleIndex == 4) {
                numberName = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
            } else if (styleIndex == 5) {
                numberName = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
            } else if (styleIndex == 6) {
                numberName = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
            } else if (styleIndex == 7) {
                numberName = "255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 0, 56, 224, 0, 56, 224, 0, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 224, 127, 248, 224, 127, 248, 224, 127, 248, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 240, 56, 255, 240, 56, 255, 240, 56, 0, 0, 0, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 248, 0, 255, 248, 0, 255, 248, 0, 0, 56, 0, 0, 56, 0, 0, 56, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 224, 56, 255, 224, 56, 255, 224, 56, 224, 224, 56, 224, 224, 56, 224, 224, 56, 224, 255, 248, 224, 255, 248, 224, 255, 248, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 224, 56, 224, 224, 56, 224, 224, 56, 224, 255, 248, 224, 255, 248, 224, 255, 248, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 240, 56, 255, 240, 56, 255, 240, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0";
            } else if (styleIndex == 8) {
                numberName = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
            } else if (styleIndex == 9) {
                numberName = "127, 255, 128, 255, 255, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 192, 0, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0, 16, 0, 192, 48, 0, 192, 112, 0, 192, 255, 255, 192, 255, 255, 192, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 0, 96, 15, 192, 224, 31, 192, 192, 48, 192, 192, 96, 192, 192, 192, 192, 195, 128, 192, 255, 0, 192, 124, 0, 192, 0, 0, 0, 96, 1, 128, 224, 1, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 7, 240, 0, 31, 240, 0, 56, 48, 0, 96, 48, 0, 255, 255, 192, 255, 255, 192, 0, 48, 0, 0, 48, 0, 0, 0, 0, 255, 1, 192, 255, 129, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 127, 255, 128, 255, 255, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 128, 192, 193, 255, 192, 192, 255, 128, 0, 0, 0, 192, 0, 0, 192, 0, 0, 192, 0, 0, 193, 255, 192, 195, 255, 192, 198, 0, 0, 252, 0, 0, 248, 0, 0, 0, 0, 0, 127, 63, 128, 255, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 63, 128, 0, 0, 0, 127, 129, 128, 255, 193, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 255, 192, 127, 255, 128, 0, 0, 0";
            } else if (styleIndex == 10) {
                numberName = "255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 0, 56, 224, 0, 56, 224, 0, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 224, 127, 248, 224, 127, 248, 224, 127, 248, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 240, 56, 255, 240, 56, 255, 240, 56, 0, 0, 0, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 248, 0, 255, 248, 0, 255, 248, 0, 0, 56, 0, 0, 56, 0, 0, 56, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 224, 56, 255, 224, 56, 255, 224, 56, 224, 224, 56, 224, 224, 56, 224, 224, 56, 224, 255, 248, 224, 255, 248, 224, 255, 248, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 224, 56, 224, 224, 56, 224, 224, 56, 224, 255, 248, 224, 255, 248, 224, 255, 248, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 255, 248, 255, 255, 248, 255, 255, 248, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0, 255, 240, 56, 255, 240, 56, 255, 240, 56, 224, 112, 56, 224, 112, 56, 224, 112, 56, 255, 255, 248, 255, 255, 248, 255, 255, 248, 0, 0, 0";
            }
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            if (styleIndex == 1) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
            } else if (styleIndex == 2) {
                numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
            } else if (styleIndex == 3) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            } else if (styleIndex == 4) {
                numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
            } else if (styleIndex == 5) {
                numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
            } else if (styleIndex == 6) {
                numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
            } else if (styleIndex == 7) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            } else if (styleIndex == 8) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            } else if (styleIndex == 9) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            } else if (styleIndex == 10) {
                numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
            } else if (styleIndex == 11) {
                numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
            } else if (styleIndex == 12) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            }
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            if (styleIndex == 1) {
                numberName = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
            } else if (styleIndex == 2) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            } else if (styleIndex == 3) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            } else if (styleIndex == 4) {
                numberName = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
            } else if (styleIndex == 5) {
                numberName = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
            } else if (styleIndex == 6) {
                numberName = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
            } else if (styleIndex == 7) {
                numberName = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
            } else if (styleIndex == 8) {
                numberName = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
            } else if (styleIndex == 9) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            } else if (styleIndex == 10) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            } else if (styleIndex == 11) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
            } else if (styleIndex == 12) {
                numberName = "63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 248, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0, 2, 0, 62, 6, 0, 62, 14, 0, 62, 30, 0, 62, 62, 0, 62, 126, 0, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 62, 0, 0, 0, 62, 0, 62, 126, 0, 126, 254, 0, 254, 254, 1, 254, 254, 3, 254, 248, 7, 254, 248, 15, 190, 248, 31, 62, 248, 62, 62, 248, 124, 62, 248, 248, 62, 255, 240, 62, 255, 224, 62, 255, 192, 62, 127, 128, 62, 63, 0, 62, 0, 0, 0, 62, 0, 248, 126, 0, 252, 254, 0, 254, 254, 0, 254, 254, 0, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 0, 255, 0, 1, 255, 0, 3, 255, 0, 7, 223, 0, 15, 159, 0, 31, 31, 0, 62, 31, 0, 124, 31, 0, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 255, 255, 254, 0, 31, 0, 0, 31, 0, 0, 31, 0, 0, 0, 0, 255, 248, 248, 255, 248, 252, 255, 248, 254, 255, 248, 254, 255, 248, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 63, 255, 248, 127, 255, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 248, 62, 248, 255, 254, 248, 255, 254, 248, 255, 254, 248, 127, 252, 248, 63, 248, 0, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 0, 0, 248, 31, 254, 248, 31, 254, 248, 127, 254, 249, 255, 254, 255, 255, 254, 255, 224, 0, 255, 224, 0, 255, 128, 0, 254, 0, 0, 0, 0, 0, 63, 131, 248, 127, 131, 252, 255, 255, 254, 255, 255, 254, 255, 255, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 131, 252, 63, 131, 248, 0, 0, 0, 63, 240, 248, 127, 248, 252, 255, 252, 254, 255, 252, 254, 255, 252, 254, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 248, 124, 62, 255, 255, 254, 255, 255, 254, 255, 255, 254, 127, 255, 252, 63, 255, 248, 0, 0, 0";
            }
        }
        List<String> numbers = SendDataUtils.getSplitDataStringByDot(numberName);
        List<String> numbersHexString = SendDataUtils.getHexDataStringByDot(numbers);
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(numbersHexString.size()));
        tempResult.addAll(numbersHexString);
        tempResult.addAll(ColorUtils.getColorDataWithColor(clockProgramContent.hourColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.hourStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.hourStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.hourWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.hourHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(clockProgramContent.spaceHourColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.spaceHourStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.spaceHourStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.spaceHourWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.spaceHourHeight));
        String spaceName = "";
        if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 32) {
            if (styleIndex == 1) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 2) {
                spaceName = "40,";
            } else if (styleIndex == 3) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 4) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 5) {
                spaceName = "40,";
            } else if (styleIndex == 6) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 7) {
                spaceName = "40,";
            } else if (styleIndex == 8) {
                spaceName = "40,";
            } else if (styleIndex == 9) {
                spaceName = "80";
            }
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
            if (styleIndex == 1) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 2) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 3) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 4) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 5) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 6) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 7) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 8) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 9) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 10) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 11) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 12) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 13) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 14) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 15) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 16) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 17) {
                spaceName = "48, 192, 48, 192";
            }
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
            if (styleIndex == 1) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 2) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 3) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 4) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 5) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 6) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 7) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 8) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 9) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 10) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 11) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 12) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 13) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 14) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 15) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 16) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 17) {
                spaceName = "48, 192, 48, 192";
            }
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            if (styleIndex == 1) {
                spaceName = "12, 192, 12, 192";
            } else if (styleIndex == 2) {
                spaceName = "12, 192, 12, 192";
            } else if (styleIndex == 3) {
                spaceName = "12, 192, 12, 192";
            } else if (styleIndex == 4) {
                spaceName = "51, 0, 51, 0";
            } else if (styleIndex == 5) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 6) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 7) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 8) {
                spaceName = style8SpaceData2448;
            } else if (styleIndex == 9) {
                spaceName = "12, 192, 12, 192";
            } else if (styleIndex == 10) {
                spaceName = style10SpaceData2448;
            }
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            if (styleIndex == 1) {
                spaceName = "12, 192, 12, 192";
            } else if (styleIndex == 2) {
                spaceName = "12, 192, 12, 192";
            } else if (styleIndex == 3) {
                spaceName = "6, 24, 0, 6, 24, 0";
            } else if (styleIndex == 4) {
                spaceName = "6, 24, 0, 6, 24, 0";
            } else if (styleIndex == 5) {
                spaceName = "6, 24, 0, 6, 24, 0";
            } else if (styleIndex == 6) {
                spaceName = "6, 24, 0, 6, 24, 0";
            } else if (styleIndex == 7) {
                spaceName = "7, 7, 0, 7, 7, 0, 7, 7, 0";
            } else if (styleIndex == 8) {
                spaceName = "6, 24, 0, 6, 24, 0";
            } else if (styleIndex == 9) {
                spaceName = "6, 24, 0, 6, 24, 0";
            } else if (styleIndex == 10) {
                spaceName = "7, 7, 0, 7, 7, 0, 7, 7, 0";
            }
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            if (styleIndex == 1) {
                spaceName = "48, 192, 48, 192";
            } else if (styleIndex == 2) {
                spaceName = "28, 28, 0, 28, 28, 0, 28, 28, 0";
            } else if (styleIndex == 3) {
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            } else if (styleIndex == 4) {
                spaceName = "28, 28, 0, 28, 28, 0, 28, 28, 0";
            } else if (styleIndex == 5) {
                spaceName = "28, 28, 0, 28, 28, 0, 28, 28, 0";
            } else if (styleIndex == 6) {
                spaceName = "28, 28, 0, 28, 28, 0, 28, 28, 0";
            } else if (styleIndex == 7) {
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            } else if (styleIndex == 8) {
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            } else if (styleIndex == 9) {
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            } else if (styleIndex == 10) {
                spaceName = "28, 28, 0, 28, 28, 0, 28, 28, 0";
            } else if (styleIndex == 11) {
                spaceName = "28, 28, 0, 28, 28, 0, 28, 28, 0";
            } else if (styleIndex == 12) {
                spaceName = "28, 28, 0, 28, 28, 0, 28, 28, 0";
            }
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            if (styleIndex == 1) {
                spaceName = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
            } else if (styleIndex == 2) {
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            } else if (styleIndex == 3) {
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            } else if (styleIndex == 4) {
                spaceName = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
            } else if (styleIndex == 5) {
                spaceName = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
            } else if (styleIndex == 6) {
                spaceName = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
            } else if (styleIndex == 7) {
                spaceName = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
            } else if (styleIndex == 8) {
                spaceName = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
            } else if (styleIndex == 9) {
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            } else if (styleIndex == 10) {
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            } else if (styleIndex == 11) {
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            } else if (styleIndex == 12) {
                spaceName = "7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192, 7, 199, 192";
            }
        }
        List<String> space = SendDataUtils.getSplitDataStringByDot(spaceName);
        List<String> spaceHourHexString = SendDataUtils.getHexDataStringByDot(space);
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(spaceHourHexString.size()));
        tempResult.addAll(spaceHourHexString);
        tempResult.addAll(ColorUtils.getColorDataWithColor(clockProgramContent.minuteColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.minuteStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.minuteStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.minuteWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.minuteHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(clockProgramContent.spaceMinuteColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.spaceMinuteStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.spaceMinuteStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.spaceMinuteWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.spaceMinuteHeight));
        if (clockProgramContent.showSpaceMinuteColor) {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(spaceHourHexString.size()));
            tempResult.addAll(spaceHourHexString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        tempResult.addAll(ColorUtils.getColorDataWithColor(clockProgramContent.secondsColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.secondsStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.secondsStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.secondsWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.secondsHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(clockProgramContent.ampmColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.ampmStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.ampmStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.ampmWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(clockProgramContent.ampmHeight));
        String ampmDataName = "";
        if (Jotus.getInstance().getDeviceRow() != 16 || Jotus.getInstance().getDeviceColumn() != 32) {
            if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
                if (styleIndex == 7) {
                    ampmDataName = "62, 72, 136, 72, 62, 0, 254, 64, 48, 64, 254, 254, 144, 144, 144, 96, 0, 254, 64, 48, 64, 254";
                }
            } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96 && styleIndex == 7) {
                ampmDataName = "62, 72, 136, 72, 62, 0, 254, 64, 48, 64, 254, 254, 144, 144, 144, 96, 0, 254, 64, 48, 64, 254";
            }
        }
        if (!TextUtils.isEmpty((CharSequence)ampmDataName)) {
            List<String> ampm = SendDataUtils.getSplitDataStringByDot(ampmDataName);
            List<String> spaceAmpmString = SendDataUtils.getHexDataStringByDot(ampm);
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(spaceAmpmString.size()));
            tempResult.addAll(spaceAmpmString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static List<String> getDataWithDateCombineProgram(Jotus.CoolleduxDateProgramContent dateProgramContent) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.add("09");
        for (int i = 0; i < 7; ++i) {
            tempResult.add("00");
        }
        tempResult.add(SendDataUtils.getHexStringForInt(dateProgramContent.layerType));
        tempResult.addAll(SendDataUtils.getHexListStringForWithOneByte(dateProgramContent.monthFlag));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.showTime));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.numHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.numWidth));
        String numberName = "";
        if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 32) {
            numberName = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 242, 146, 146, 254, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
            numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
            numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            numberName = "255, 252, 255, 252, 192, 12, 192, 12, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 255, 252, 255, 252, 0, 0, 0, 0, 0, 0, 195, 252, 195, 252, 195, 12, 195, 12, 255, 12, 255, 12, 0, 0, 195, 12, 195, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 0, 255, 0, 3, 0, 3, 0, 255, 252, 255, 252, 0, 0, 254, 12, 254, 12, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 255, 252, 255, 252, 198, 12, 198, 12, 199, 252, 199, 252, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 252, 255, 252, 0, 0, 255, 252, 255, 252, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0, 255, 12, 255, 12, 195, 12, 195, 12, 255, 252, 255, 252, 0, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
        }
        List<String> numbers = SendDataUtils.getSplitDataStringByDot(numberName);
        List<String> numbersHexString = SendDataUtils.getHexDataStringByDot(numbers);
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(numbersHexString.size()));
        tempResult.addAll(numbersHexString);
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.yearNumHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.yearNumWidth));
        String yearNumberName = "";
        if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 32) {
            yearNumberName = "";
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
            yearNumberName = yearData1664;
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
            yearNumberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            yearNumberName = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 240, 144, 144, 254, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            yearNumberName = yearData2464;
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            yearNumberName = yearData2496;
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            yearNumberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
        }
        if (!TextUtils.isEmpty((CharSequence)yearNumberName)) {
            List<String> yearNumbers = SendDataUtils.getSplitDataStringByDot(yearNumberName);
            List<String> yearNumbersHexString = SendDataUtils.getHexDataStringByDot(yearNumbers);
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(yearNumbersHexString.size()));
            tempResult.addAll(yearNumbersHexString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        String spaceDataName = "";
        if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 32) {
            spaceDataName = dateSpaceMonthData1632;
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
            spaceDataName = "12, 0, 12, 0, 12, 0, 12, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
            spaceDataName = "12, 0, 12, 0, 12, 0, 12, 0";
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            spaceDataName = "12, 0, 12, 0, 12, 0, 12, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            spaceDataName = dateSpaceMonthData2464;
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            spaceDataName = "1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            spaceDataName = "1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0, 1, 192, 0";
        }
        List<String> spaceMonth = SendDataUtils.getSplitDataStringByDot(spaceDataName);
        List<String> spaceMonthHexString = SendDataUtils.getHexDataStringByDot(spaceMonth);
        tempResult.addAll(ColorUtils.getColorDataWithColor(dateProgramContent.yearColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.yearStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.yearStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.yearWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.yearHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(dateProgramContent.spaceYearColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceYearStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceYearStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceYearWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceYearHeight));
        if (dateProgramContent.showSpaceYear) {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(spaceMonthHexString.size()));
            tempResult.addAll(spaceMonthHexString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        tempResult.addAll(ColorUtils.getColorDataWithColor(dateProgramContent.monthColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.monthStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.monthStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.monthWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.monthHeight));
        if (dateProgramContent.monthFlag == 0) {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        } else if (dateProgramContent.monthFlag == 1) {
            // empty if block
        }
        tempResult.addAll(ColorUtils.getColorDataWithColor(dateProgramContent.spaceMonthColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceMonthStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceMonthStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceMonthWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceMonthHeight));
        if (dateProgramContent.showSpaceMonth) {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(spaceMonthHexString.size()));
            tempResult.addAll(spaceMonthHexString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        tempResult.addAll(ColorUtils.getColorDataWithColor(dateProgramContent.dayColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.dayStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.dayStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.dayWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.dayHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(dateProgramContent.spaceDayColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceDayStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceDayStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceDayWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.spaceDayHeight));
        if (dateProgramContent.showSpaceDay) {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(spaceMonthHexString.size()));
            tempResult.addAll(spaceMonthHexString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        tempResult.addAll(ColorUtils.getColorDataWithColor(dateProgramContent.weekColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.weekStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.weekStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.weekWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(dateProgramContent.weekHeight));
        String weekDataName = "";
        if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 32) {
            weekDataName = weekData1632;
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
            weekDataName = "255, 255, 96, 48, 96, 255, 255, 0, 0, 126, 255, 195, 195, 195, 255, 126, 0, 0, 255, 255, 96, 48, 24, 255, 255, 192, 192, 255, 255, 192, 192, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 255, 255, 219, 219, 219, 219, 219, 0, 252, 254, 7, 30, 7, 254, 252, 0, 0, 255, 255, 219, 219, 219, 219, 219, 0, 0, 255, 255, 195, 195, 195, 255, 126, 192, 192, 255, 255, 192, 192, 0, 0, 255, 255, 24, 24, 24, 255, 255, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 0, 255, 255, 216, 216, 216, 216, 216, 0, 0, 255, 255, 216, 220, 222, 251, 113, 0, 0, 0, 255, 255, 0, 0, 115, 251, 219, 219, 219, 223, 206, 0, 0, 63, 127, 236, 204, 236, 127, 63, 0, 0, 192, 192, 255, 255, 192, 192, 0, 115, 251, 219, 219, 219, 223, 206, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 255, 255, 96, 48, 24, 255, 255";
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
            weekDataName = "255, 255, 96, 48, 96, 255, 255, 0, 0, 126, 255, 195, 195, 195, 255, 126, 0, 0, 255, 255, 96, 48, 24, 255, 255, 192, 192, 255, 255, 192, 192, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 255, 255, 219, 219, 219, 219, 219, 0, 252, 254, 7, 30, 7, 254, 252, 0, 0, 255, 255, 219, 219, 219, 219, 219, 0, 0, 255, 255, 195, 195, 195, 255, 126, 192, 192, 255, 255, 192, 192, 0, 0, 255, 255, 24, 24, 24, 255, 255, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 0, 255, 255, 216, 216, 216, 216, 216, 0, 0, 255, 255, 216, 220, 222, 251, 113, 0, 0, 0, 255, 255, 0, 0, 115, 251, 219, 219, 219, 223, 206, 0, 0, 63, 127, 236, 204, 236, 127, 63, 0, 0, 192, 192, 255, 255, 192, 192, 0, 115, 251, 219, 219, 219, 223, 206, 0, 0, 254, 255, 3, 3, 3, 255, 254, 0, 0, 255, 255, 96, 48, 24, 255, 255";
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            weekDataName = "254, 64, 32, 64, 254, 0, 124, 130, 130, 130, 124, 0, 254, 64, 32, 16, 254, 128, 128, 254, 128, 128, 0, 252, 2, 2, 2, 252, 0, 254, 146, 146, 146, 146, 252, 2, 4, 2, 252, 0, 254, 146, 146, 146, 146, 0, 254, 130, 130, 130, 124, 128, 128, 254, 128, 128, 0, 254, 16, 16, 16, 254, 0, 252, 2, 2, 2, 252, 0, 254, 144, 144, 144, 144, 0, 0, 254, 144, 152, 148, 98, 0, 0, 254, 0, 98, 146, 146, 146, 140, 0, 62, 72, 136, 72, 62, 0, 128, 128, 254, 128, 128, 98, 146, 146, 146, 140, 0, 252, 2, 2, 2, 252, 0, 254, 64, 32, 16, 254";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            weekDataName = "254, 64, 32, 64, 254, 0, 124, 130, 130, 130, 124, 0, 254, 64, 32, 16, 254, 128, 128, 254, 128, 128, 0, 252, 2, 2, 2, 252, 0, 254, 146, 146, 146, 146, 252, 2, 4, 2, 252, 0, 254, 146, 146, 146, 146, 0, 254, 130, 130, 130, 124, 128, 128, 254, 128, 128, 0, 254, 16, 16, 16, 254, 0, 252, 2, 2, 2, 252, 0, 254, 144, 144, 144, 144, 0, 0, 254, 144, 152, 148, 98, 0, 0, 254, 0, 98, 146, 146, 146, 140, 0, 62, 72, 136, 72, 62, 0, 128, 128, 254, 128, 128, 98, 146, 146, 146, 140, 0, 252, 2, 2, 2, 252, 0, 254, 64, 32, 16, 254";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            weekDataName = weekData2496;
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            weekDataName = weekData24144;
        }
        List<String> week = SendDataUtils.getSplitDataStringByDot(weekDataName);
        List<String> weekHexString = SendDataUtils.getHexDataStringByDot(week);
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(weekHexString.size()));
        tempResult.addAll(weekHexString);
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static List<String> getDataWithTimeCountCombineProgram(Jotus.CoolleduxTimeCountProgramContent timeCountProgramContent) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.add("0a");
        for (int i = 0; i < 7; ++i) {
            tempResult.add("00");
        }
        tempResult.add(SendDataUtils.getHexStringForInt(timeCountProgramContent.layerType));
        int timeCountMode = timeCountProgramContent.timeCountMode;
        tempResult.add(SendDataUtils.getHexStringForInt(timeCountMode));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.numHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.numWidth));
        String numberName = "";
        String spaceName = "";
        if (timeCountMode == 0) {
            if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 32) {
                numberName = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
                spaceName = "80";
            } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
                spaceName = "51, 0, 51, 0";
            } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
                spaceName = "51, 0, 51, 0";
            }
            if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
                spaceName = "48, 192, 48, 192";
            } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
                numberName = "127, 248, 255, 252, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 0, 96, 60, 224, 252, 193, 204, 199, 140, 254, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 7, 192, 31, 192, 56, 192, 127, 252, 255, 252, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 195, 252, 199, 252, 252, 0, 248, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
                spaceName = "12, 192, 12, 192";
            } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
                numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
                spaceName = "28, 28, 0, 28, 28, 0, 28, 28, 0";
            } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            }
        } else if (timeCountMode == 1) {
            if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 32) {
                numberName = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
                spaceName = "80";
            } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
                spaceName = "51, 0, 51, 0";
            } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
                numberName = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
                spaceName = "51, 0, 51, 0";
            }
            if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
                numberName = "127, 224, 255, 240, 192, 48, 192, 48, 255, 240, 127, 224, 0, 0, 32, 48, 96, 48, 255, 240, 255, 240, 0, 48, 0, 48, 0, 0, 96, 240, 225, 240, 195, 48, 198, 48, 252, 48, 120, 48, 0, 0, 96, 96, 224, 112, 198, 48, 198, 48, 255, 240, 121, 224, 0, 0, 31, 128, 63, 128, 97, 128, 255, 240, 255, 240, 1, 128, 0, 0, 252, 96, 252, 112, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 127, 224, 255, 240, 204, 48, 204, 48, 207, 240, 199, 224, 0, 0, 192, 0, 192, 0, 199, 240, 207, 240, 248, 0, 240, 0, 0, 0, 123, 224, 255, 240, 198, 48, 198, 48, 255, 240, 123, 224, 0, 0, 124, 96, 254, 112, 198, 48, 198, 48, 255, 240, 127, 224, 0, 0";
                spaceName = "48, 192, 48, 192";
            } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
                numberName = "127, 248, 255, 252, 192, 12, 192, 12, 255, 252, 127, 248, 0, 0, 32, 12, 96, 12, 255, 252, 255, 252, 0, 12, 0, 12, 0, 0, 96, 60, 224, 252, 193, 204, 199, 140, 254, 12, 120, 12, 0, 0, 96, 24, 224, 28, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 7, 192, 31, 192, 56, 192, 127, 252, 255, 252, 0, 192, 0, 0, 254, 24, 254, 28, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 127, 248, 255, 252, 198, 12, 198, 12, 199, 252, 195, 248, 0, 0, 192, 0, 192, 0, 195, 252, 199, 252, 252, 0, 248, 0, 0, 0, 124, 248, 255, 252, 195, 12, 195, 12, 255, 252, 124, 248, 0, 0, 126, 24, 255, 28, 195, 12, 195, 12, 255, 252, 127, 248, 0, 0";
                spaceName = "12, 192, 12, 192";
            } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
                numberName = "127, 255, 0, 255, 255, 128, 255, 255, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 224, 3, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0, 8, 3, 128, 24, 3, 128, 56, 3, 128, 120, 3, 128, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 3, 128, 0, 3, 128, 0, 3, 128, 0, 0, 0, 112, 15, 128, 240, 31, 128, 240, 63, 128, 224, 115, 128, 224, 227, 128, 225, 195, 128, 227, 131, 128, 255, 3, 128, 254, 3, 128, 124, 3, 128, 0, 0, 0, 112, 7, 0, 240, 7, 128, 240, 7, 128, 224, 3, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 7, 224, 0, 15, 224, 0, 31, 224, 0, 56, 224, 0, 112, 224, 0, 255, 255, 128, 255, 255, 128, 255, 255, 128, 0, 224, 0, 0, 224, 0, 0, 0, 0, 255, 135, 0, 255, 135, 128, 255, 135, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 127, 255, 0, 255, 255, 0, 227, 255, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 131, 128, 227, 255, 128, 227, 255, 128, 225, 255, 0, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 255, 128, 225, 255, 128, 227, 255, 128, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 126, 63, 0, 255, 255, 128, 255, 255, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 126, 63, 0, 0, 0, 0, 127, 135, 0, 255, 199, 128, 255, 199, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 225, 195, 128, 255, 255, 128, 255, 255, 128, 127, 255, 0, 0, 0, 0";
                spaceName = "28, 28, 0, 28, 28, 0, 28, 28, 0";
            } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
                numberName = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
                spaceName = "14, 14, 0, 14, 14, 0, 14, 14, 0";
            }
        }
        List<String> numbers = SendDataUtils.getSplitDataStringByDot(numberName);
        List<String> numbersHexString = SendDataUtils.getHexDataStringByDot(numbers);
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(numbersHexString.size()));
        tempResult.addAll(numbersHexString);
        List<String> space = SendDataUtils.getSplitDataStringByDot(spaceName);
        List<String> spaceHourHexString = SendDataUtils.getHexDataStringByDot(space);
        tempResult.addAll(ColorUtils.getColorDataWithColor(timeCountProgramContent.hourColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.hourStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.hourStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.hourWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.hourHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(timeCountProgramContent.spaceHourColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.spaceHourStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.spaceHourStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.spaceHourWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.spaceHourHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(spaceHourHexString.size()));
        tempResult.addAll(spaceHourHexString);
        tempResult.addAll(ColorUtils.getColorDataWithColor(timeCountProgramContent.minuteColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.minuteStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.minuteStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.minuteWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.minuteHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(timeCountProgramContent.spaceMinuteColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.spaceMinuteStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.spaceMinuteStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.spaceMinuteWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.spaceMinuteHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(spaceHourHexString.size()));
        tempResult.addAll(spaceHourHexString);
        tempResult.addAll(ColorUtils.getColorDataWithColor(timeCountProgramContent.secondsColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.secondsStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.secondsStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.secondsWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeCountProgramContent.secondsHeight));
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static List<String> getDataWithScoreBoardCombineProgram(Jotus.CoolleduxScorBoardProgramContent scorBoardProgramContent) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> tempResult = new ArrayList<String>();
        tempResult.add("0b");
        for (int i = 0; i < 7; ++i) {
            tempResult.add("00");
        }
        tempResult.add(SendDataUtils.getHexStringForInt(scorBoardProgramContent.layerType));
        tempResult.add("00");
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreNumHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreNumWidth));
        String scoreNumberData = "";
        if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 32) {
            scoreNumberData = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 242, 146, 146, 254, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
            scoreNumberData = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
            scoreNumberData = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            scoreNumberData = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            scoreNumberData = "127, 128, 255, 192, 192, 192, 192, 192, 255, 192, 127, 128, 0, 0, 32, 192, 96, 192, 255, 192, 255, 192, 0, 192, 0, 192, 0, 0, 97, 192, 227, 192, 198, 192, 204, 192, 248, 192, 120, 192, 0, 0, 97, 128, 225, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 30, 0, 62, 0, 102, 0, 255, 192, 255, 192, 6, 0, 0, 0, 249, 128, 249, 192, 216, 192, 216, 192, 223, 192, 207, 128, 0, 0, 31, 128, 63, 192, 108, 192, 204, 192, 143, 192, 7, 128, 0, 0, 224, 0, 224, 0, 199, 192, 207, 192, 248, 0, 240, 0, 0, 0, 115, 128, 255, 192, 204, 192, 204, 192, 255, 192, 115, 128, 0, 0, 121, 128, 253, 192, 204, 192, 204, 192, 255, 192, 127, 128, 0, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            scoreNumberData = styleScoreBoardScoreNumberData_2496;
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            scoreNumberData = "63, 255, 128, 127, 255, 192, 255, 255, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 224, 0, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0, 0, 0, 224, 8, 0, 224, 24, 0, 224, 56, 0, 224, 120, 0, 224, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 0, 56, 3, 224, 120, 7, 224, 248, 15, 224, 224, 28, 224, 224, 56, 224, 224, 112, 224, 224, 224, 224, 225, 192, 224, 227, 128, 224, 255, 0, 224, 126, 0, 224, 60, 0, 224, 0, 0, 0, 56, 3, 128, 120, 3, 192, 248, 3, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 1, 248, 0, 3, 248, 0, 7, 248, 0, 14, 56, 0, 28, 56, 0, 56, 56, 0, 112, 56, 0, 255, 255, 224, 255, 255, 224, 255, 255, 224, 0, 56, 0, 0, 56, 0, 0, 0, 0, 255, 195, 128, 255, 195, 192, 255, 195, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 63, 255, 128, 127, 255, 192, 255, 255, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 192, 224, 225, 255, 224, 224, 255, 192, 224, 127, 128, 0, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 0, 0, 224, 127, 224, 224, 255, 224, 225, 255, 224, 227, 128, 0, 255, 0, 0, 254, 0, 0, 252, 0, 0, 0, 0, 0, 63, 31, 128, 127, 255, 192, 255, 255, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 31, 128, 0, 0, 0, 63, 131, 128, 127, 195, 192, 255, 227, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 224, 255, 255, 224, 127, 255, 192, 63, 255, 128, 0, 0, 0";
        }
        if (!TextUtils.isEmpty((CharSequence)scoreNumberData)) {
            List<String> scoreSecondNumbers = SendDataUtils.getSplitDataStringByDot(scoreNumberData);
            List<String> scoreSecondNumbersHexString = SendDataUtils.getHexDataStringByDot(scoreSecondNumbers);
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scoreSecondNumbersHexString.size()));
            tempResult.addAll(scoreSecondNumbersHexString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        tempResult.addAll(ColorUtils.getColorDataWithColor(scorBoardProgramContent.scoreHostColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreHostStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreHostStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreHostWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreHostHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(scorBoardProgramContent.scoreVisitColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreVisitStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreVisitStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreVisitWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreVisitHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalNumHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalNumWidth));
        String scoreFirstNumberData = "";
        if (Jotus.getInstance().getDeviceRow() != 16 || Jotus.getInstance().getDeviceColumn() != 32) {
            if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
                scoreFirstNumberData = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
            } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
                scoreFirstNumberData = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
            }
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            scoreFirstNumberData = "248, 136, 136, 248, 0, 0, 0, 248, 0, 0, 184, 168, 168, 232, 0, 168, 168, 168, 248, 0, 224, 32, 32, 248, 0, 232, 168, 168, 184, 0, 248, 168, 168, 184, 0, 128, 128, 128, 248, 0, 248, 168, 168, 248, 0, 224, 160, 160, 248, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            scoreFirstNumberData = "248, 136, 136, 248, 0, 0, 0, 248, 0, 0, 184, 168, 168, 232, 0, 168, 168, 168, 248, 0, 224, 32, 32, 248, 0, 232, 168, 168, 184, 0, 248, 168, 168, 184, 0, 128, 128, 128, 248, 0, 248, 168, 168, 248, 0, 224, 160, 160, 248, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            scoreFirstNumberData = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 240, 144, 144, 254, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            scoreFirstNumberData = "255, 192, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 192, 255, 192, 0, 0, 0, 0, 0, 0, 0, 0, 255, 192, 255, 192, 0, 0, 0, 0, 0, 0, 0, 0, 207, 192, 207, 192, 204, 192, 204, 192, 204, 192, 204, 192, 252, 192, 252, 192, 0, 0, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0, 254, 0, 254, 0, 6, 0, 6, 0, 6, 0, 6, 0, 255, 192, 255, 192, 0, 0, 252, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 207, 192, 207, 192, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 207, 192, 207, 192, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 192, 255, 192, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0, 252, 192, 252, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0";
        }
        if (!TextUtils.isEmpty((CharSequence)scoreFirstNumberData)) {
            List<String> scoreFirstNumbers = SendDataUtils.getSplitDataStringByDot(scoreFirstNumberData);
            List<String> scoreFirstNumbersHexString = SendDataUtils.getHexDataStringByDot(scoreFirstNumbers);
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scoreFirstNumbersHexString.size()));
            tempResult.addAll(scoreFirstNumbersHexString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        tempResult.addAll(ColorUtils.getColorDataWithColor(scorBoardProgramContent.scoreTotalHostColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalHostStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalHostStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalHostWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalHostHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(scorBoardProgramContent.scoreTotalVisitColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalVisitStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalVisitStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalVisitWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.scoreTotalVisitHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.timeNumHeight));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.timeNumWidth));
        String timeNumberData = "";
        if (Jotus.getInstance().getDeviceRow() != 16 || Jotus.getInstance().getDeviceColumn() != 32) {
            if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
                timeNumberData = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
            } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
                timeNumberData = "248, 136, 248, 0, 0, 248, 0, 0, 184, 168, 232, 0, 168, 168, 248, 0, 224, 32, 248, 0, 232, 168, 184, 0, 248, 168, 184, 0, 128, 128, 248, 0, 248, 168, 248, 0, 232, 168, 248, 0";
            }
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            timeNumberData = "248, 136, 136, 248, 0, 0, 0, 248, 0, 0, 184, 168, 168, 232, 0, 168, 168, 168, 248, 0, 224, 32, 32, 248, 0, 232, 168, 168, 184, 0, 248, 168, 168, 184, 0, 128, 128, 128, 248, 0, 248, 168, 168, 248, 0, 224, 160, 160, 248, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            timeNumberData = "248, 136, 136, 248, 0, 0, 0, 248, 0, 0, 184, 168, 168, 232, 0, 168, 168, 168, 248, 0, 224, 32, 32, 248, 0, 232, 168, 168, 184, 0, 248, 168, 168, 184, 0, 128, 128, 128, 248, 0, 248, 168, 168, 248, 0, 224, 160, 160, 248, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            timeNumberData = "254, 130, 130, 254, 0, 0, 0, 254, 0, 0, 158, 146, 146, 242, 0, 146, 146, 146, 254, 0, 240, 16, 16, 254, 0, 242, 146, 146, 158, 0, 254, 146, 146, 158, 0, 128, 128, 128, 254, 0, 254, 146, 146, 254, 0, 240, 144, 144, 254, 0";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            timeNumberData = "255, 192, 255, 192, 192, 192, 192, 192, 192, 192, 192, 192, 255, 192, 255, 192, 0, 0, 0, 0, 0, 0, 0, 0, 255, 192, 255, 192, 0, 0, 0, 0, 0, 0, 0, 0, 207, 192, 207, 192, 204, 192, 204, 192, 204, 192, 204, 192, 252, 192, 252, 192, 0, 0, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0, 254, 0, 254, 0, 6, 0, 6, 0, 6, 0, 6, 0, 255, 192, 255, 192, 0, 0, 252, 192, 204, 192, 204, 192, 204, 192, 204, 192, 204, 192, 207, 192, 207, 192, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 207, 192, 207, 192, 0, 0, 192, 0, 192, 0, 192, 0, 192, 0, 192, 0, 192, 0, 255, 192, 255, 192, 0, 0, 255, 192, 255, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0, 252, 192, 252, 192, 204, 192, 204, 192, 204, 192, 204, 192, 255, 192, 255, 192, 0, 0";
        }
        if (!TextUtils.isEmpty((CharSequence)timeNumberData)) {
            List<String> timeNumbers = SendDataUtils.getSplitDataStringByDot(timeNumberData);
            List<String> timeNumbersHexString = SendDataUtils.getHexDataStringByDot(timeNumbers);
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(timeNumbersHexString.size()));
            tempResult.addAll(timeNumbersHexString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        tempResult.addAll(ColorUtils.getColorDataWithColor(scorBoardProgramContent.minuteColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.minuteStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.minuteStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.minuteWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.minuteHeight));
        tempResult.addAll(ColorUtils.getColorDataWithColor(scorBoardProgramContent.spaceMinuteColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.spaceMinuteStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.spaceMinuteStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.spaceMinuteWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.spaceMinuteHeight));
        String spaceData = "";
        if (Jotus.getInstance().getDeviceRow() != 16 || Jotus.getInstance().getDeviceColumn() != 32) {
            if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() == 64) {
                spaceData = "80";
            } else if (Jotus.getInstance().getDeviceRow() == 16 && Jotus.getInstance().getDeviceColumn() >= 96) {
                spaceData = "80";
            }
        }
        if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 48) {
            spaceData = "80";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 64) {
            spaceData = "80";
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() >= 96 && Jotus.getInstance().getDeviceColumn() != 144) {
            spaceData = styleScoreBoardSpaceData_2496;
        } else if (Jotus.getInstance().getDeviceRow() == 24 && Jotus.getInstance().getDeviceColumn() == 144) {
            spaceData = "51, 0, 51, 0";
        }
        if (!TextUtils.isEmpty((CharSequence)spaceData)) {
            List<String> space = SendDataUtils.getSplitDataStringByDot(spaceData);
            List<String> spaceHourHexString = SendDataUtils.getHexDataStringByDot(space);
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(spaceHourHexString.size()));
            tempResult.addAll(spaceHourHexString);
        } else {
            tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(0));
        }
        tempResult.addAll(ColorUtils.getColorDataWithColor(scorBoardProgramContent.secondsColor));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.secondsStartColumn));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.secondsStartRow));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.secondsWidth));
        tempResult.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(scorBoardProgramContent.secondsHeight));
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
        result.addAll(tempResult);
        return result;
    }

    public static List<String> getDataForCombineProgram(Jotus.CoolleduxCombineProgram combineProgram) {
        ArrayList<String> result = new ArrayList<String>();
        if (combineProgram.getType() == 2) {
            Jotus.CoolleduxAnimationCombineProgram animationCombineProgram = (Jotus.CoolleduxAnimationCombineProgram)combineProgram;
            result.addAll(SendDataUtils.getDataWithAnimationCombineProgram(animationCombineProgram.animationItem.animationProgramContent));
        } else if (combineProgram.getType() == 1) {
            Jotus.CoolleduxGraffitiCombineProgram graffitiCombineProgram = (Jotus.CoolleduxGraffitiCombineProgram)combineProgram;
            result.addAll(SendDataUtils.getDataWithGraffitiCombineProgram(graffitiCombineProgram.graffitiItem.graffitiProgramContent));
        } else if (combineProgram.getType() == 4) {
            Jotus.CoolleduxFrameCombineProgram frameCombineProgram = (Jotus.CoolleduxFrameCombineProgram)combineProgram;
            result.addAll(SendDataUtils.getDataWithFrameProgramContent(frameCombineProgram.frameProgramContent));
        } else if (combineProgram.getType() == 3) {
            Jotus.CoolleduxTextCombineProgram textCombineProgram = (Jotus.CoolleduxTextCombineProgram)combineProgram;
            Jotus.CoolleduxTextItem textItem = textCombineProgram.textItem;
            if (null != textItem.textContentProgramContent) {
                if (null != textItem.textCustomColorProgramContent) {
                    result.addAll(SendDataUtils.getDataWithTextCustomColorProgramContent(textItem.textCustomColorProgramContent));
                }
                if (null != textItem.textAutoColorProgramContent) {
                    result.addAll(SendDataUtils.getDataWithTextAutoColorProgramContent(textItem.textAutoColorProgramContent));
                }
                result.addAll(SendDataUtils.getDataWithTextContentProgramContent(textItem.textContentProgramContent));
            }
            if (null != textItem.frameItem) {
                result.addAll(SendDataUtils.getDataWithFrameProgramContent(textItem.frameItem));
            }
        } else if (combineProgram.getType() == 7) {
            Jotus.CoolleduxClockCombineProgram clockCombineProgram = (Jotus.CoolleduxClockCombineProgram)combineProgram;
            result.addAll(SendDataUtils.getDataWithClockCombineProgram(clockCombineProgram.clockItem.clockProgramContent));
        } else if (combineProgram.getType() == 6) {
            Jotus.CoolleduxDateCombineProgram dateCombineProgram = (Jotus.CoolleduxDateCombineProgram)combineProgram;
            result.addAll(SendDataUtils.getDataWithDateCombineProgram(dateCombineProgram.dateItem.dateProgramContent));
        } else if (combineProgram.getType() == 8) {
            Jotus.CoolleduxTimeCountCombineProgram timeCountCombineProgram = (Jotus.CoolleduxTimeCountCombineProgram)combineProgram;
            result.addAll(SendDataUtils.getDataWithTimeCountCombineProgram(timeCountCombineProgram.timeCountItem.timeCountProgramContent));
        } else if (combineProgram.getType() == 10) {
            Jotus.CoolleduxScoreBoardCombineProgram scoreBoardCombineProgram = (Jotus.CoolleduxScoreBoardCombineProgram)combineProgram;
            result.addAll(SendDataUtils.getDataWithScoreBoardCombineProgram(scoreBoardCombineProgram.scoreBoardItem.scorBoardProgramContent));
        } else if (combineProgram.getType() == 14) {
            ImageUtils.DecoderAnimationItem decoderAnimationItem;
            Jotus.CoolleduxAnimationProgramContent animationProgramContent;
            Jotus.CoolleduxDynamicTextCombineProgram dynamicTextCombineProgram = (Jotus.CoolleduxDynamicTextCombineProgram)combineProgram;
            Jotus.CoolleduxDynamicTextItem dynamicTextItem = dynamicTextCombineProgram.dynamicTextItem;
            if (null != dynamicTextItem.bgAnimationProgramContent) {
                animationProgramContent = new Jotus.CoolleduxAnimationProgramContent();
                animationProgramContent.layerType = dynamicTextItem.bgAnimationProgramContent.layerType;
                animationProgramContent.startRow = dynamicTextItem.bgAnimationProgramContent.startRow;
                animationProgramContent.startColumn = dynamicTextItem.bgAnimationProgramContent.startColumn;
                animationProgramContent.showHeight = dynamicTextItem.bgAnimationProgramContent.showHeight;
                animationProgramContent.showWidth = dynamicTextItem.bgAnimationProgramContent.showWidth;
                decoderAnimationItem = ImageUtils.getAnimationItemWithColumnRow(dynamicTextItem.bgAnimationProgramContent.imageId, dynamicTextItem.bgAnimationProgramContent.showWidth, dynamicTextItem.bgAnimationProgramContent.showHeight);
                animationProgramContent.speed = decoderAnimationItem.speed;
                animationProgramContent.listDrawItems = decoderAnimationItem.listDrawItems;
                result.addAll(SendDataUtils.getDataWithAnimationCombineProgram(animationProgramContent));
            }
            if (null != dynamicTextItem.dynamicTextProgramContent) {
                animationProgramContent = new Jotus.CoolleduxAnimationProgramContent();
                animationProgramContent.layerType = dynamicTextItem.dynamicTextProgramContent.layerType;
                animationProgramContent.startRow = dynamicTextItem.dynamicTextProgramContent.startRow;
                animationProgramContent.startColumn = dynamicTextItem.dynamicTextProgramContent.startColumn;
                animationProgramContent.showHeight = dynamicTextItem.dynamicTextProgramContent.showHeight;
                animationProgramContent.showWidth = dynamicTextItem.dynamicTextProgramContent.showWidth;
                animationProgramContent.speed = dynamicTextItem.dynamicTextProgramContent.speed;
                decoderAnimationItem = ImageUtils.getAnimationItem(dynamicTextItem.dynamicTextProgramContent.textImageAddress);
                animationProgramContent.listDrawItems = decoderAnimationItem.listDrawItems;
                animationProgramContent.delays = decoderAnimationItem.delays;
                result.addAll(SendDataUtils.getDataWithAnimationCombineProgram(animationProgramContent));
            }
            if (null != dynamicTextItem.frameItem) {
                result.addAll(SendDataUtils.getDataWithFrameProgramContent(dynamicTextItem.frameItem));
            }
        }
        return result;
    }

    public static List<String> getDataForProgram(Jotus.CoolleduxProgram program) {
        ArrayList<String> result = new ArrayList<String>();
        List<Jotus.CoolleduxCombineProgram> combinePrograms = program.combinePrograms;
        for (Jotus.CoolleduxCombineProgram combineProgram : combinePrograms) {
            result.addAll(SendDataUtils.getDataForCombineProgram(combineProgram));
        }
        return result;
    }

    public static List<String> getStartDataForProgram(List<String> programData, int index, int count, int showCount) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("02");
        result.addAll(CrcCode.getCrcCode(programData));
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(programData));
        result.add(SendDataUtils.getHexStringForIntWithOneByte(index));
        result.add(SendDataUtils.getHexStringForIntWithOneByte(count));
        result.add(SendDataUtils.getHexStringForIntWithOneByte(showCount));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getStartDataForProgram(List<String> programData, int driveState) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("1a");
        result.addAll(CrcCode.getCrcCode(programData));
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(programData));
        result.add(SendDataUtils.getHexStringForIntWithOneByte(driveState));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getStartDataForOtaUpgrade(byte[] fileBytes) {
        List<String> originalOtaData = SendDataUtils.byte2hex(fileBytes);
        ArrayList<String> result = new ArrayList<String>();
        result.add("fe");
        result.addAll(CrcCode.getCrcCode(originalOtaData));
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(originalOtaData));
        result.addAll(SendDataUtils.getHexListStringForWithOneByte(64));
        result.addAll(originalOtaData.subList(0, 64));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getDataWithProgram(Jotus.CoolleduxProgram program) {
        ArrayList<String> result = new ArrayList<String>();
        ArrayList<String> reservedDataOne = new ArrayList<String>();
        for (int i = 0; i < 8; ++i) {
            reservedDataOne.add("00");
        }
        result.addAll(reservedDataOne);
        result.addAll(SendDataUtils.getHexListStringForWithOneByte(program.getContentNumber()));
        result.add("00");
        result.addAll(SendDataUtils.getDataForProgram(program));
        return result;
    }

    public static DataResult getDataResult(Jotus.CoolleduxProgram program, int index, int count) {
        DataResult dataResult = new DataResult();
        List<String> originalProgramData = SendDataUtils.getDataWithProgram(program);
        dataResult.beginDataForProgram = SendDataUtils.getStartDataForProgram(originalProgramData, index, count, program.showCount);
        ArrayList<List<String>> dataForProgram = new ArrayList<List<String>>();
        List<String> lzssData = LzssCompress.getLzssCompressData(originalProgramData);
        dataForProgram.addAll(SendDataUtils.getDataPacket(lzssData, "03"));
        dataResult.dataForProgram = dataForProgram;
        return dataResult;
    }

    public static DataResult getDataResult(Jotus.CoolleduxProgram program, int dirveState) {
        DataResult dataResult = new DataResult();
        List<String> originalProgramData = SendDataUtils.getDataWithProgram(program);
        dataResult.beginDataForProgram = SendDataUtils.getStartDataForProgram(originalProgramData, dirveState);
        ArrayList<List<String>> dataForProgram = new ArrayList<List<String>>();
        List<String> lzssData = LzssCompress.getLzssCompressData(originalProgramData);
        dataForProgram.addAll(SendDataUtils.getDataPacket(lzssData, "03"));
        dataResult.dataForProgram = dataForProgram;
        return dataResult;
    }

    public static CoolleduxOTADataResult getOtaDataResult(byte[] fileBytes) {
        CoolleduxOTADataResult dataResult = new CoolleduxOTADataResult();
        List<String> originalOtaData = SendDataUtils.byte2hex(fileBytes);
        dataResult.beginDataForOTAUpgrade = SendDataUtils.getStartDataForOtaUpgrade(fileBytes);
        ArrayList<List<String>> dataForForOTAUpgrade = new ArrayList<List<String>>();
        List<String> lzssData = LzssCompress.getLzssCompressData(originalOtaData);
        dataForForOTAUpgrade.addAll(SendDataUtils.getDataPacket(lzssData, "ff"));
        dataResult.dataForForOTAUpgrade = dataForForOTAUpgrade;
        return dataResult;
    }

    public static List<String> getDeviceInfo() {
        ArrayList<String> result = new ArrayList<String>();
        result.add("1f");
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getSwitchData(boolean isOn) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("05");
        if (isOn) {
            result.add(SendDataUtils.getHexStringForInt(1));
        } else {
            result.add(SendDataUtils.getHexStringForInt(0));
        }
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getSetBrightness(int brightness) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("04");
        result.add(SendDataUtils.getHexStringForInt(brightness));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getSetMirror(boolean isOn) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("0c");
        if (isOn) {
            result.add(SendDataUtils.getHexStringForInt(1));
        } else {
            result.add(SendDataUtils.getHexStringForInt(0));
        }
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getCheckPasswordData(String password) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("0d");
        Random random = new Random();
        int randomCode = random.nextInt(256);
        String randomCodeHex = SendDataUtils.getHexStringForInt(randomCode);
        result.add(SendDataUtils.getHexStringForInt(randomCode));
        for (int i = 0; i < password.length(); ++i) {
            int tempValue = Integer.valueOf("0" + password.charAt(i), 16);
            String tempValueHex = SendDataUtils.getHexStringForInt(tempValue);
            result.add(SendDataUtils.getHexStringForInt(tempValue ^= randomCode));
        }
        int checkCode = Integer.valueOf("00", 16);
        for (int i = 2; i < result.size(); ++i) {
            checkCode ^= Integer.valueOf((String)result.get(i), 16).intValue();
        }
        result.add(SendDataUtils.getHexStringForInt(checkCode));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getSetPasswordData(String password) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("0e");
        Random random = new Random();
        int randomCode = random.nextInt(256);
        String randomCodeHex = SendDataUtils.getHexStringForInt(randomCode);
        result.add(SendDataUtils.getHexStringForInt(randomCode));
        for (int i = 0; i < password.length(); ++i) {
            int tempValue = Integer.valueOf("0" + password.charAt(i), 16);
            String tempValueHex = SendDataUtils.getHexStringForInt(tempValue);
            result.add(SendDataUtils.getHexStringForInt(tempValue ^= randomCode));
        }
        int checkCode = Integer.valueOf("00", 16);
        for (int i = 2; i < result.size(); ++i) {
            checkCode ^= Integer.valueOf((String)result.get(i), 16).intValue();
        }
        result.add(SendDataUtils.getHexStringForInt(checkCode));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getStartOTAUpdate(List<String> inputData) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("fe");
        result.addAll(CrcCode.getCrcCode(inputData));
        result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(inputData));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<List<String>> getOTAUpdate(List<String> inputData) {
        ArrayList<List<String>> result = new ArrayList<List<String>>();
        List<String> lzssData = LzssCompress.getLzssCompressData(inputData);
        result.addAll(SendDataUtils.getDataPacket(lzssData, "ff"));
        return result;
    }

    public static List<String> getMusicDataString(int type, int[] data) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("01");
        result.addAll(SendDataUtils.getHexListStringForInt(type));
        result.addAll(SendDataUtils.getDataString(data));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getSetRyhthmType(int type) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("06");
        result.addAll(SendDataUtils.getHexListStringForInt(type));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getSynchronizeTime() {
        ArrayList<String> result = new ArrayList<String>();
        Calendar now = Calendar.getInstance();
        int year = now.get(1);
        int month = now.get(2) + 1;
        int day = now.get(5);
        int week = now.get(7);
        int hour = now.get(11);
        int minute = now.get(12);
        int second = now.get(13);
        int weekValue = 0;
        switch (week) {
            case 2: {
                weekValue = 1;
                break;
            }
            case 3: {
                weekValue = 2;
                break;
            }
            case 4: {
                weekValue = 3;
                break;
            }
            case 5: {
                weekValue = 4;
                break;
            }
            case 6: {
                weekValue = 5;
                break;
            }
            case 7: {
                weekValue = 6;
                break;
            }
            case 1: {
                weekValue = 7;
            }
        }
        SdkLog.i(TAG, "\u5e74: " + year);
        SdkLog.i(TAG, "\u6708: " + month);
        SdkLog.i(TAG, "\u65e5: " + day);
        SdkLog.i(TAG, "\u661f\u671f: " + week);
        SdkLog.i(TAG, "weekValue: " + weekValue);
        SdkLog.i(TAG, "\u65f6: " + hour);
        SdkLog.i(TAG, "\u5206: " + minute);
        SdkLog.i(TAG, "\u79d2: " + second);
        result.add("09");
        result.addAll(SendDataUtils.getHexListStringForInt(year - 2000));
        result.addAll(SendDataUtils.getHexListStringForInt(month));
        result.addAll(SendDataUtils.getHexListStringForInt(day));
        result.addAll(SendDataUtils.getHexListStringForInt(weekValue));
        result.addAll(SendDataUtils.getHexListStringForInt(hour));
        result.addAll(SendDataUtils.getHexListStringForInt(minute));
        result.addAll(SendDataUtils.getHexListStringForInt(second));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getStopwatchStatus() {
        ArrayList<String> result = new ArrayList<String>();
        result.add("10");
        result.add("01");
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getStopwatchReset() {
        ArrayList<String> result = new ArrayList<String>();
        result.add("10");
        result.add("02");
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getStopwatchStartOrStop(boolean isStart) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("10");
        result.add("03");
        if (isStart) {
            result.add("01");
        } else {
            result.add("00");
        }
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getCountDownStatus() {
        ArrayList<String> result = new ArrayList<String>();
        result.add("0f");
        result.add("01");
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getCountDownReset(int hour, int minute, int seconds) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("0f");
        result.add("02");
        result.addAll(SendDataUtils.getHexListStringForInt(hour));
        result.addAll(SendDataUtils.getHexListStringForInt(minute));
        result.addAll(SendDataUtils.getHexListStringForInt(seconds));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getCountDownStartOrStop(boolean isStart) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("0f");
        result.add("03");
        if (isStart) {
            result.add("01");
        } else {
            result.add("00");
        }
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getScoreBoardStatus() {
        ArrayList<String> result = new ArrayList<String>();
        result.add("11");
        result.add("01");
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getScoreBoardSetCore(int hostScore, int visitScore, int hostTotalScore, int visitTotalScore) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("11");
        result.add("02");
        result.addAll(SendDataUtils.getHexListStringForIntWithTwo(hostScore));
        result.addAll(SendDataUtils.getHexListStringForIntWithTwo(visitScore));
        result.addAll(SendDataUtils.getHexListStringForInt(hostTotalScore));
        result.addAll(SendDataUtils.getHexListStringForInt(visitTotalScore));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getScoreBoardSetTime(int minute, int seconds, boolean isCountDown) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("11");
        result.add("03");
        result.addAll(SendDataUtils.getHexListStringForInt(minute));
        result.addAll(SendDataUtils.getHexListStringForInt(seconds));
        if (isCountDown) {
            result.add("01");
        } else {
            result.add("00");
        }
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getScoreBoardStartOrStop(boolean isStart) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("11");
        result.add("04");
        if (isStart) {
            result.add("01");
        } else {
            result.add("00");
        }
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getTimerSwitch() {
        ArrayList<String> result = new ArrayList<String>();
        result.add("0b");
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> setTimerSwitch(List<Jotus.TimerSwitchItem> timerSwitchItemList) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("0a");
        if (null != timerSwitchItemList && timerSwitchItemList.size() > 0) {
            result.addAll(SendDataUtils.getHexListStringForInt(timerSwitchItemList.size()));
            for (Jotus.TimerSwitchItem item : timerSwitchItemList) {
                if (item.enable) {
                    result.add("01");
                } else {
                    result.add("00");
                }
                result.addAll(SendDataUtils.getHexListStringForInt(item.hour));
                result.addAll(SendDataUtils.getHexListStringForInt(item.minute));
                if (item.isNever) {
                    result.add("00");
                } else {
                    int monValue = 0;
                    if (item.isMondayOn) {
                        monValue = 1;
                    }
                    int tueValue = 0;
                    if (item.isTuesdayOn) {
                        tueValue = 2;
                    }
                    int wedValue = 0;
                    if (item.isWednesdayOn) {
                        wedValue = 4;
                    }
                    int thurValue = 0;
                    if (item.isThursdayOn) {
                        thurValue = 8;
                    }
                    int friValue = 0;
                    if (item.isFridayOn) {
                        friValue = 16;
                    }
                    int satValue = 0;
                    if (item.isSaturdayOn) {
                        satValue = 32;
                    }
                    int sunValue = 0;
                    if (item.isSundayOn) {
                        sunValue = 64;
                    }
                    int repeatValue = monValue | tueValue | wedValue | thurValue | friValue | satValue | sunValue;
                    result.addAll(SendDataUtils.getHexListStringForInt(repeatValue));
                }
                if (item.isSetDeviceOn) {
                    result.add("01");
                } else {
                    result.add("00");
                }
                result.add("00");
            }
        } else {
            result.addAll(SendDataUtils.getHexListStringForInt(0));
        }
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> setDeviceInfo(int action, boolean params) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("1e");
        if (action == 1) {
            result.add("01");
        } else if (action == 2) {
            result.add("02");
        } else if (action == 3) {
            result.add("03");
        }
        if (params) {
            result.addAll(SendDataUtils.getHexListStringForInt(1));
        } else {
            result.addAll(SendDataUtils.getHexListStringForInt(0));
        }
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> setRotate(int action) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("0c");
        result.addAll(SendDataUtils.getHexListStringForInt(action));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> setColor(int color, int column) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("13");
        result.add("01");
        result.addAll(ColorUtils.getColorDataWithColorWithRGB444Transfer(color));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static int adjustPower(int color, int column) {
        int blue;
        int green;
        int red;
        int total;
        int result = color;
        if (column > 96 && (total = (red = Color.red((int)result)) + (green = Color.green((int)result)) + (blue = Color.blue((int)result))) > 612) {
            float scale = 612.0f / (float)total;
            SdkLog.i(TAG, "adjustPower>>>scale>>" + scale);
            red = (int)(scale * (float)red);
            green = (int)(scale * (float)green);
            blue = (int)(scale * (float)blue);
            result = Color.rgb((int)red, (int)green, (int)blue);
        }
        return result;
    }

    public static List<String> setColorSpeed(int speed) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("13");
        result.add("02");
        result.addAll(SendDataUtils.getHexListStringForInt(speed));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> setColorMode(int typeIndex) {
        ArrayList<String> result = new ArrayList<String>();
        result.add("13");
        result.add("03");
        int type = 0;
        int dir = -1;
        int num = 0;
        String colorName = "";
        if (typeIndex == 1) {
            type = 2;
            dir = 0;
            num = 90;
            colorName = "0F,00,0F,10,0F,20,0F,30,0F,40,0F,50,0F,60,0F,70,0F,80,0F,90,0F,A0,0F,B0,0F,C0,0F,D0,0F,E0,\n0F,F0,0E,F0,0D,F0,0C,F0,0B,F0,0A,F0,09,F0,08,F0,07,F0,06,F0,05,F0,04,F0,03,F0,02,F0,01,F0,\n00,F0,00,F1,00,F2,00,F3,00,F4,00,F5,00,F6,00,F7,00,F8,00,F9,00,FA,00,FB,00,FC,00,FD,00,FE,\n00,FF,00,EF,00,DF,00,CF,00,BF,00,AF,00,9F,00,8F,00,7F,00,6F,00,5F,00,4F,00,3F,00,2F,00,1F,\n00,0F,01,0F,02,0F,03,0F,04,0F,05,0F,06,0F,07,0F,08,0F,09,0F,0A,0F,0B,0F,0C,0F,0D,0F,0E,0F,\n0F,0F,0F,0E,0F,0D,0F,0C,0F,0B,0F,0A,0F,09,0F,08,0F,07,0F,06,0F,05,0F,04,0F,03,0F,02,0F,01";
        } else if (typeIndex == 2) {
            type = 2;
            dir = 1;
            num = 90;
            colorName = "0F,00,0F,10,0F,20,0F,30,0F,40,0F,50,0F,60,0F,70,0F,80,0F,90,0F,A0,0F,B0,0F,C0,0F,D0,0F,E0,\n0F,F0,0E,F0,0D,F0,0C,F0,0B,F0,0A,F0,09,F0,08,F0,07,F0,06,F0,05,F0,04,F0,03,F0,02,F0,01,F0,\n00,F0,00,F1,00,F2,00,F3,00,F4,00,F5,00,F6,00,F7,00,F8,00,F9,00,FA,00,FB,00,FC,00,FD,00,FE,\n00,FF,00,EF,00,DF,00,CF,00,BF,00,AF,00,9F,00,8F,00,7F,00,6F,00,5F,00,4F,00,3F,00,2F,00,1F,\n00,0F,01,0F,02,0F,03,0F,04,0F,05,0F,06,0F,07,0F,08,0F,09,0F,0A,0F,0B,0F,0C,0F,0D,0F,0E,0F,\n0F,0F,0F,0E,0F,0D,0F,0C,0F,0B,0F,0A,0F,09,0F,08,0F,07,0F,06,0F,05,0F,04,0F,03,0F,02,0F,01";
        } else if (typeIndex == 5) {
            type = 2;
            dir = 4;
            num = 90;
            colorName = "0F,00,0F,10,0F,20,0F,30,0F,40,0F,50,0F,60,0F,70,0F,80,0F,90,0F,A0,0F,B0,0F,C0,0F,D0,0F,E0,\n0F,F0,0E,F0,0D,F0,0C,F0,0B,F0,0A,F0,09,F0,08,F0,07,F0,06,F0,05,F0,04,F0,03,F0,02,F0,01,F0,\n00,F0,00,F1,00,F2,00,F3,00,F4,00,F5,00,F6,00,F7,00,F8,00,F9,00,FA,00,FB,00,FC,00,FD,00,FE,\n00,FF,00,EF,00,DF,00,CF,00,BF,00,AF,00,9F,00,8F,00,7F,00,6F,00,5F,00,4F,00,3F,00,2F,00,1F,\n00,0F,01,0F,02,0F,03,0F,04,0F,05,0F,06,0F,07,0F,08,0F,09,0F,0A,0F,0B,0F,0C,0F,0D,0F,0E,0F,\n0F,0F,0F,0E,0F,0D,0F,0C,0F,0B,0F,0A,0F,09,0F,08,0F,07,0F,06,0F,05,0F,04,0F,03,0F,02,0F,01";
        } else if (typeIndex == 6) {
            type = 2;
            dir = 5;
            num = 90;
            colorName = "0F,00,0F,10,0F,20,0F,30,0F,40,0F,50,0F,60,0F,70,0F,80,0F,90,0F,A0,0F,B0,0F,C0,0F,D0,0F,E0,\n0F,F0,0E,F0,0D,F0,0C,F0,0B,F0,0A,F0,09,F0,08,F0,07,F0,06,F0,05,F0,04,F0,03,F0,02,F0,01,F0,\n00,F0,00,F1,00,F2,00,F3,00,F4,00,F5,00,F6,00,F7,00,F8,00,F9,00,FA,00,FB,00,FC,00,FD,00,FE,\n00,FF,00,EF,00,DF,00,CF,00,BF,00,AF,00,9F,00,8F,00,7F,00,6F,00,5F,00,4F,00,3F,00,2F,00,1F,\n00,0F,01,0F,02,0F,03,0F,04,0F,05,0F,06,0F,07,0F,08,0F,09,0F,0A,0F,0B,0F,0C,0F,0D,0F,0E,0F,\n0F,0F,0F,0E,0F,0D,0F,0C,0F,0B,0F,0A,0F,09,0F,08,0F,07,0F,06,0F,05,0F,04,0F,03,0F,02,0F,01";
        } else if (typeIndex == 7) {
            type = 2;
            dir = 0;
            num = 12;
            colorName = "0F,00,0F,00,0F,00,0F,00,00,F0,00,F0,00,F0,00,F0,00,0F,00,0F,00,0F,00,0F";
        } else if (typeIndex == 8) {
            type = 2;
            dir = 1;
            num = 12;
            colorName = "0F,00,0F,00,0F,00,0F,00,00,F0,00,F0,00,F0,00,F0,00,0F,00,0F,00,0F,00,0F";
        } else if (typeIndex == 9) {
            type = 2;
            dir = 0;
            num = 18;
            colorName = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
        } else if (typeIndex == 10) {
            type = 2;
            dir = 1;
            num = 18;
            colorName = colorMode10;
        } else if (typeIndex == 11) {
            type = 2;
            dir = 2;
            num = 18;
            colorName = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
        } else if (typeIndex == 12) {
            type = 2;
            dir = 3;
            num = 18;
            colorName = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
        } else if (typeIndex == 13) {
            type = 1;
            dir = -1;
            num = 6;
            colorName = "0F,00,00,F0,00,0F,0F,F0,00,FF,0F,0F";
        } else if (typeIndex == 14) {
            type = 1;
            dir = -1;
            num = 2;
            colorName = colorMode14;
        } else if (typeIndex == 15) {
            type = 3;
            dir = 4;
            num = 18;
            colorName = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
        } else if (typeIndex == 16) {
            type = 3;
            dir = 5;
            num = 18;
            colorName = "0F,00,0F,00,0F,00,\n0F,F0,0F,F0,0F,F0,\n00,F0,00,F0,00,F0,\n00,FF,00,FF,00,FF,\n00,0F,00,0F,00,0F,\n0F,0F,0F,0F,0F,0F";
        } else if (typeIndex == 17) {
            type = 2;
            dir = 0;
            num = 30;
            colorName = "0F,00,0F,00,0F,00,00,00,00,00,\n0F,F0,0F,F0,0F,F0,00,00,00,00,\n00,F0,00,F0,00,F0,00,00,00,00,\n00,FF,00,FF,00,FF,00,00,00,00,\n00,0F,00,0F,00,0F,00,00,00,00,\n0F,0F,0F,0F,0F,0F,00,00,00,00";
        } else if (typeIndex == 18) {
            type = 2;
            dir = 1;
            num = 30;
            colorName = "0F,00,0F,00,0F,00,00,00,00,00,\n0F,F0,0F,F0,0F,F0,00,00,00,00,\n00,F0,00,F0,00,F0,00,00,00,00,\n00,FF,00,FF,00,FF,00,00,00,00,\n00,0F,00,0F,00,0F,00,00,00,00,\n0F,0F,0F,0F,0F,0F,00,00,00,00";
        } else if (typeIndex == 19) {
            type = 2;
            dir = 0;
            num = 8;
            colorName = colorMode19;
        } else if (typeIndex == 20) {
            type = 2;
            dir = 1;
            num = 8;
            colorName = colorMode20;
        } else if (typeIndex == 21) {
            type = 2;
            dir = 0;
            num = 8;
            colorName = colorMode21;
        } else if (typeIndex == 22) {
            type = 2;
            dir = 1;
            num = 8;
            colorName = colorMode22;
        } else if (typeIndex == 23) {
            type = 2;
            dir = 0;
            num = 8;
            colorName = colorMode23;
        } else if (typeIndex == 24) {
            type = 2;
            dir = 1;
            num = 8;
            colorName = colorMode24;
        } else if (typeIndex == 25) {
            type = 2;
            dir = 0;
            num = 8;
            colorName = colorMode25;
        } else if (typeIndex == 26) {
            type = 2;
            dir = 1;
            num = 8;
            colorName = colorMode26;
        } else if (typeIndex == 27) {
            type = 2;
            dir = 0;
            num = 8;
            colorName = colorMode27;
        } else if (typeIndex == 28) {
            type = 2;
            dir = 1;
            num = 8;
            colorName = colorMode28;
        } else if (typeIndex == 29) {
            type = 2;
            dir = 0;
            num = 48;
            colorName = colorMode29;
        } else if (typeIndex == 30) {
            type = 2;
            dir = 1;
            num = 48;
            colorName = colorMode30;
        } else if (typeIndex == 31) {
            type = 4;
            dir = -1;
            num = 6;
            colorName = "0F,00,00,F0,00,0F,0F,F0,00,FF,0F,0F";
        }
        result.addAll(SendDataUtils.getHexListStringForInt(type));
        if (dir >= 0) {
            result.addAll(SendDataUtils.getHexListStringForInt(dir));
        }
        result.addAll(SendDataUtils.getHexListStringForInt(num));
        result.addAll(SendDataUtils.getSplitDataStringByDot(colorName));
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static List<String> getDeviceOTAVersion() {
        ArrayList<String> result = new ArrayList<String>();
        result.add("fd");
        return SendDataUtils.getSendDataWithInfo(result);
    }

    public static class CrcCode {
        private static final int[] CRC32TAB = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        private static final int CRC32_POLYNOMIAL = 79764919;

        public static int getCrc32CheckCode(byte[] data) {
            int crcCode = -1;
            int tmp = 0;
            for (int i = 0; i < data.length; ++i) {
                crcCode ^= data[i] & 0xFF;
                for (int j = 0; j < 4; ++j) {
                    tmp = CRC32TAB[crcCode >>> 24 & 0xFF];
                    crcCode <<= 8;
                    crcCode ^= tmp;
                }
            }
            return crcCode;
        }

        public static int getCrc32CheckCode2(byte[] data) {
            int xbit = 0;
            int tmp = 0;
            int crc32Code = -1;
            ByteBuffer dataBuffer = ByteBuffer.wrap(data);
            for (int i = 0; i < dataBuffer.limit(); ++i) {
                xbit = Integer.MIN_VALUE;
                tmp = dataBuffer.get(i) & 0xFF;
                for (int j = 0; j < 32; ++j) {
                    if ((crc32Code & Integer.MIN_VALUE) != 0) {
                        crc32Code <<= 1;
                        crc32Code ^= 0x4C11DB7;
                    } else {
                        crc32Code <<= 1;
                    }
                    if ((tmp & xbit) != 0) {
                        crc32Code ^= 0x4C11DB7;
                    }
                    xbit >>>= 1;
                }
            }
            System.out.println(crc32Code);
            return crc32Code;
        }

        public static List<String> getCrcCode(List<String> inputData) {
            byte[] data = BaseUtils.fromListStringToByteArray(inputData);
            int crc32Code = CrcCode.getCrc32CheckCode2(data);
            List<String> result = BaseUtils.getHexListStringForIntWithFourByte(crc32Code);
            return result;
        }
    }

    public static class DataResult {
        public List<String> beginDataForProgram;
        public List<List<String>> dataForProgram;
    }

    public static class LzssCompress {
        private static final int N = 512;
        private static final int F = 18;
        private static final int THRESHOLD = 2;
        private static final int NIL = 512;
        private static int textsize = 0;
        private static int codesize = 0;
        private static int printcount = 0;
        private static byte[] enbuffer = new byte[529];
        private static int match_position = 0;
        private static int match_length = 0;
        private static int[] lson = new int[513];
        private static int[] rson = new int[769];
        private static int[] dad = new int[513];

        public static void InitTree() {
            int i = 0;
            for (i = 513; i <= 768; ++i) {
                LzssCompress.rson[i] = 512;
            }
            for (i = 0; i < 512; ++i) {
                LzssCompress.dad[i] = 512;
            }
        }

        /*
         * Enabled aggressive block sorting
         */
        public static void InsertNode(int r) {
            int i = 0;
            int p = 0;
            int cmp = 0;
            cmp = 1;
            p = 513 + Byte.toUnsignedInt(enbuffer[r]);
            LzssCompress.lson[r] = 512;
            LzssCompress.rson[r] = 512;
            match_length = 0;
            while (true) {
                if (cmp >= 0) {
                    if (rson[p] == 512) {
                        LzssCompress.rson[p] = r;
                        LzssCompress.dad[r] = p;
                        return;
                    }
                    p = rson[p];
                } else {
                    if (lson[p] == 512) {
                        LzssCompress.lson[p] = r;
                        LzssCompress.dad[r] = p;
                        return;
                    }
                    p = lson[p];
                }
                for (i = 1; i < 18 && (cmp = Byte.toUnsignedInt(enbuffer[r + i]) - Byte.toUnsignedInt(enbuffer[p + i])) == 0; ++i) {
                }
                if (i <= match_length) continue;
                match_position = p;
                match_length = i;
                if (match_length >= 18) break;
            }
            LzssCompress.dad[r] = dad[p];
            LzssCompress.lson[r] = lson[p];
            LzssCompress.rson[r] = rson[p];
            LzssCompress.dad[LzssCompress.lson[p]] = r;
            LzssCompress.dad[LzssCompress.rson[p]] = r;
            if (rson[dad[p]] == p) {
                LzssCompress.rson[LzssCompress.dad[p]] = r;
            } else {
                LzssCompress.lson[LzssCompress.dad[p]] = r;
            }
            LzssCompress.dad[p] = 512;
        }

        public static void DeleteNode(int p) {
            int q = 0;
            if (dad[p] == 512) {
                return;
            }
            if (rson[p] == 512) {
                q = lson[p];
            } else if (lson[p] == 512) {
                q = rson[p];
            } else {
                q = lson[p];
                if (rson[q] != 512) {
                    while (rson[q = rson[q]] != 512) {
                    }
                    LzssCompress.rson[LzssCompress.dad[q]] = lson[q];
                    LzssCompress.dad[LzssCompress.lson[q]] = dad[q];
                    LzssCompress.lson[q] = lson[p];
                    LzssCompress.dad[LzssCompress.lson[p]] = q;
                }
                LzssCompress.rson[q] = rson[p];
                LzssCompress.dad[LzssCompress.rson[p]] = q;
            }
            LzssCompress.dad[q] = dad[p];
            if (rson[dad[p]] == p) {
                LzssCompress.rson[LzssCompress.dad[p]] = q;
            } else {
                LzssCompress.lson[LzssCompress.dad[p]] = q;
            }
            LzssCompress.dad[p] = 512;
        }

        public static byte[] lazssCompress(byte[] data) {
            int len;
            int i;
            byte c = 0;
            int mask = 0;
            byte[] code_buf = new byte[17];
            int currEncodeIndex = 0;
            int encodeDataLen = data.length;
            ArrayList<Byte> resultBuffer = new ArrayList<Byte>();
            textsize = 0;
            codesize = 0;
            printcount = 0;
            LzssCompress.InitTree();
            code_buf[0] = 0;
            mask = 1;
            int code_buf_ptr = 1;
            int s = 0;
            int r = 494;
            for (i = s; i < r; ++i) {
                LzssCompress.enbuffer[i] = 0;
            }
            for (len = 0; len < 18 && currEncodeIndex < encodeDataLen; ++len, ++currEncodeIndex) {
                LzssCompress.enbuffer[r + len] = data[currEncodeIndex];
            }
            textsize = len;
            if (textsize == 0) {
                return null;
            }
            for (i = 1; i <= 18; ++i) {
                LzssCompress.InsertNode(r - i);
            }
            LzssCompress.InsertNode(r);
            do {
                if (match_length > len) {
                    match_length = len;
                }
                if (match_length <= 2) {
                    match_length = 1;
                    code_buf[0] = (byte)(code_buf[0] | mask);
                    code_buf[code_buf_ptr++] = enbuffer[r];
                } else {
                    code_buf[code_buf_ptr++] = (byte)(match_position & 0xFF);
                    code_buf[code_buf_ptr++] = (byte)(match_position >>> 4 & 0xF0 | match_length - 3);
                }
                mask = (byte)(mask << 1);
                if ((mask & 0xFF) == 0) {
                    for (i = 0; i < code_buf_ptr; ++i) {
                        resultBuffer.add(code_buf[i]);
                    }
                    codesize += code_buf_ptr;
                    code_buf[0] = 0;
                    mask = 1;
                    code_buf_ptr = 1;
                }
                int last_match_length = match_length;
                for (i = 0; i < last_match_length && currEncodeIndex < encodeDataLen; ++i, ++currEncodeIndex) {
                    LzssCompress.DeleteNode(s);
                    LzssCompress.enbuffer[s] = c = data[currEncodeIndex];
                    if (s < 17) {
                        LzssCompress.enbuffer[s + 512] = c;
                    }
                    s = s + 1 & 0x1FF;
                    r = r + 1 & 0x1FF;
                    LzssCompress.InsertNode(r);
                }
                if ((textsize += i) > printcount) {
                    printcount += 1024;
                }
                while (i++ < last_match_length) {
                    LzssCompress.DeleteNode(s);
                    s = s + 1 & 0x1FF;
                    r = r + 1 & 0x1FF;
                    if (--len <= 0) continue;
                    LzssCompress.InsertNode(r);
                }
            } while (len > 0);
            if (code_buf_ptr > 1) {
                for (i = 0; i < code_buf_ptr; ++i) {
                    resultBuffer.add(code_buf[i]);
                }
                codesize += code_buf_ptr;
            }
            byte[] result = new byte[resultBuffer.size()];
            for (i = 0; i < resultBuffer.size(); ++i) {
                result[i] = (byte)((Byte)resultBuffer.get(i)).intValue();
            }
            return result;
        }

        public static List<String> getLzssCompressData(List<String> input) {
            byte[] inputByteData = BaseUtils.fromListStringToByteArray(input);
            byte[] resultByteData = LzssCompress.lazssCompress(inputByteData);
            ArrayList<String> result = new ArrayList<String>();
            result.addAll(BaseUtils.byte2hex(resultByteData));
            return result;
        }

        public static byte[] concat(byte[] first, byte value) {
            if (null == first) {
                byte[] second = new byte[]{value};
                return second;
            }
            byte[] second = new byte[]{value};
            byte[] result = Arrays.copyOf(first, first.length + second.length);
            System.arraycopy(second, 0, result, first.length, second.length);
            return result;
        }
    }

    public static class CoolleduxOTADataResult {
        public List<String> beginDataForOTAUpgrade;
        public List<List<String>> dataForForOTAUpgrade;
    }
}

