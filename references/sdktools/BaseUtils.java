/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 */
package com.jtlkj.sdktools;

import android.os.Parcel;
import android.os.Parcelable;
import com.jtlkj.sdktools.SdkLog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

public class BaseUtils {
    private static final String TAG = BaseUtils.class.getSimpleName();
    private static final String HEXES = "0123456789ABCDEF";

    public static byte[] fromListStringToByteArray(List<String> strings) {
        byte[] bytes = new byte[strings.size()];
        if (strings != null && strings.size() > 0) {
            for (int i = 0; i < strings.size(); ++i) {
                String temp = strings.get(i);
                int intStr = Integer.parseInt(temp, 16);
                bytes[i] = (byte)intStr;
            }
        }
        return bytes;
    }

    public static String byteArrayToHexString(byte[] array) {
        StringBuilder sb = new StringBuilder();
        for (byte b : array) {
            sb.append(HEXES.charAt((b & 0xF0) >> 4));
            sb.append(HEXES.charAt(b & 0xF));
        }
        return sb.toString();
    }

    public static String bytesToHexString(byte[] src) {
        StringBuilder stringBuilder = new StringBuilder("");
        if (src == null || src.length <= 0) {
            return null;
        }
        for (int i = 0; i < src.length; ++i) {
            int v = src[i] & 0xFF;
            String hv = Integer.toHexString(v);
            if (hv.length() < 2) {
                stringBuilder.append("0");
            }
            stringBuilder.append(hv);
        }
        return stringBuilder.toString();
    }

    public static String[] byteArraysToStringArrays(byte[] src) {
        String[] result = new String[src.length];
        if (src == null || src.length <= 0) {
            return null;
        }
        for (int i = 0; i < src.length; ++i) {
            StringBuilder stringBuilder = new StringBuilder("");
            int v = src[i] & 0xFF;
            String hv = Integer.toHexString(v);
            if (hv.length() < 2) {
                stringBuilder.append("0");
            }
            stringBuilder.append(hv);
            result[i] = stringBuilder.toString();
        }
        return result;
    }

    public static String bytesToString(byte[] src) {
        String res = null;
        try {
            res = new String(src, "UTF-8");
        }
        catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return res;
    }

    public static byte[] hexStringToBytes(String hexString) {
        if (hexString == null || hexString.equals("")) {
            return null;
        }
        hexString = hexString.toUpperCase();
        int length = hexString.length() / 2;
        char[] hexChars = hexString.toCharArray();
        byte[] d = new byte[length];
        for (int i = 0; i < length; ++i) {
            int pos = i * 2;
            d[i] = (byte)(BaseUtils.charToByte(hexChars[pos]) << 4 | BaseUtils.charToByte(hexChars[pos + 1]));
        }
        return d;
    }

    public static List<String> getDataString(int[] data) {
        ArrayList<String> resultStrs = new ArrayList<String>();
        for (int i = 0; i < data.length; ++i) {
            resultStrs.add(BaseUtils.getHexStringForInt(data[i]));
        }
        return resultStrs;
    }

    public static List<String> byte2hex(byte[] buffer) {
        ArrayList<String> data = new ArrayList<String>();
        for (int i = 0; i < buffer.length; ++i) {
            String temp = Integer.toHexString(buffer[i] & 0xFF);
            if (temp.length() == 1) {
                temp = "0" + temp;
            }
            data.add(temp);
        }
        return data;
    }

    private static byte charToByte(char c) {
        return (byte)HEXES.indexOf(c);
    }

    public static List<String> getHexStringsForInt(int dir) {
        String resultStr = Integer.toHexString(dir);
        ArrayList<String> strings = new ArrayList<String>();
        if (resultStr.length() == 1) {
            strings.add("0" + resultStr);
        } else if (resultStr.length() == 2) {
            strings.add(resultStr);
        }
        return strings;
    }

    public static String getHexStringForInt(int dir) {
        String resultStr = Integer.toHexString(dir);
        if (resultStr.length() == 1) {
            resultStr = "0" + resultStr;
        } else if (resultStr.length() == 2) {
            // empty if block
        }
        return resultStr;
    }

    public static List<String> getHexListStringForInt(int dir) {
        String resultStr = Integer.toHexString(dir);
        ArrayList<String> strs = new ArrayList<String>();
        if (resultStr.length() == 1) {
            strs.add("0" + resultStr);
        } else if (resultStr.length() == 2) {
            strs.add(resultStr);
        }
        return strs;
    }

    public static String getHexStringForIntWithOneByte(int dir) {
        String resultStr = Integer.toHexString(dir);
        if (resultStr.length() == 1) {
            resultStr = "0" + resultStr;
        } else if (resultStr.length() == 2) {
            // empty if block
        }
        return resultStr;
    }

    public static List<String> getHexListStringForWithOneByte(int dir) {
        String resultStr = Integer.toHexString(dir);
        ArrayList<String> strs = new ArrayList<String>();
        if (resultStr.length() == 1) {
            strs.add("0" + resultStr);
        } else if (resultStr.length() == 2) {
            strs.add(resultStr);
        }
        return strs;
    }

    public static List<String> getHexListStringForIntWithTwoByte(int dir) {
        String resultStr = Integer.toHexString(dir);
        ArrayList<String> strs = new ArrayList<String>();
        if (resultStr.length() == 1) {
            strs.add("00");
            strs.add("0" + resultStr);
        } else if (resultStr.length() == 2) {
            strs.add("00");
            strs.add(resultStr);
        } else if (resultStr.length() == 3) {
            strs.add("0" + resultStr.substring(0, 1));
            strs.add(resultStr.substring(1));
        } else if (resultStr.length() == 4) {
            strs.add(resultStr.substring(0, 2));
            strs.add(resultStr.substring(2));
        }
        return strs;
    }

    public static List<String> getDataStringLength(List<String> data) {
        ArrayList<String> lengthHexStr = new ArrayList<String>();
        if (data == null) {
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            return lengthHexStr;
        }
        int length = data.size();
        String resultStr = Integer.toHexString(length);
        if (resultStr.length() == 1) {
            lengthHexStr.add("00");
            lengthHexStr.add("0" + resultStr);
        } else if (resultStr.length() == 2) {
            lengthHexStr.add("00");
            lengthHexStr.add(resultStr);
        } else if (resultStr.length() == 3) {
            lengthHexStr.add("0" + resultStr.substring(0, 1));
            lengthHexStr.add(resultStr.substring(1));
        } else if (resultStr.length() == 4) {
            lengthHexStr.add(resultStr.substring(0, 2));
            lengthHexStr.add(resultStr.substring(2));
        }
        return lengthHexStr;
    }

    public static List<String> getHexListStringForIntWithTwo(int length) {
        ArrayList<String> lengthHexStr = new ArrayList<String>();
        String resultStr = Integer.toHexString(length);
        if (resultStr.length() == 1) {
            lengthHexStr.add("00");
            lengthHexStr.add("0" + resultStr);
        } else if (resultStr.length() == 2) {
            lengthHexStr.add("00");
            lengthHexStr.add(resultStr);
        } else if (resultStr.length() == 3) {
            lengthHexStr.add("0" + resultStr.substring(0, 1));
            lengthHexStr.add(resultStr.substring(1));
        } else if (resultStr.length() == 4) {
            lengthHexStr.add(resultStr.substring(0, 2));
            lengthHexStr.add(resultStr.substring(2));
        }
        return lengthHexStr;
    }

    public static List<String> getHexListStringForIntWithFourByte(List<String> data) {
        ArrayList<String> lengthHexStr = new ArrayList<String>();
        if (data == null) {
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            return lengthHexStr;
        }
        int length = data.size();
        return BaseUtils.getHexListStringForIntWithFourByte(length);
    }

    public static List<String> getHexListStringForIntWithFourByte(int length) {
        ArrayList<String> lengthHexStr = new ArrayList<String>();
        String resultStr = Integer.toHexString(length);
        SdkLog.i(TAG, "getHexListStringForIntWithFourByte>>>resultStr>>>" + resultStr);
        if (resultStr.length() == 1) {
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            lengthHexStr.add("0" + resultStr);
        } else if (resultStr.length() == 2) {
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            lengthHexStr.add(resultStr);
        } else if (resultStr.length() == 3) {
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            lengthHexStr.add("0" + resultStr.substring(0, 1));
            lengthHexStr.add(resultStr.substring(1));
        } else if (resultStr.length() == 4) {
            lengthHexStr.add("00");
            lengthHexStr.add("00");
            lengthHexStr.add(resultStr.substring(0, 2));
            lengthHexStr.add(resultStr.substring(2));
        } else if (resultStr.length() == 5) {
            lengthHexStr.add("00");
            lengthHexStr.add("0" + resultStr.substring(0, 1));
            lengthHexStr.add(resultStr.substring(1, 3));
            lengthHexStr.add(resultStr.substring(3));
        } else if (resultStr.length() == 6) {
            lengthHexStr.add("00");
            lengthHexStr.add(resultStr.substring(0, 2));
            lengthHexStr.add(resultStr.substring(2, 4));
            lengthHexStr.add(resultStr.substring(4));
        } else if (resultStr.length() == 7) {
            lengthHexStr.add("0" + resultStr.substring(0, 1));
            lengthHexStr.add(resultStr.substring(1, 3));
            lengthHexStr.add(resultStr.substring(3, 5));
            lengthHexStr.add(resultStr.substring(5));
        } else if (resultStr.length() == 8) {
            lengthHexStr.add(resultStr.substring(0, 2));
            lengthHexStr.add(resultStr.substring(2, 4));
            lengthHexStr.add(resultStr.substring(4, 6));
            lengthHexStr.add(resultStr.substring(6));
        }
        SdkLog.i(TAG, "getHexListStringForIntWithFourByte>>>lengthHexStr>>>" + lengthHexStr);
        return lengthHexStr;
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
            result.add(BaseUtils.getHexStringForInt(tempValue ^= Integer.valueOf("04", 16).intValue()));
            ++i;
        }
        ArrayList<String> finalResult = new ArrayList<String>();
        for (int i = 2; i < result.size(); ++i) {
            finalResult.add((String)result.get(i));
        }
        return finalResult;
    }

    public static class TextEmojiItems
    implements Serializable {
        private static final long serialVersionUID = -8766787384029485437L;
        public List<TextEmojiItem> textEmojiItems;
        public int mode = 1;
        public boolean isBold = false;
        public int rotate = 0;
        public int speed = 255;
        public int autoColorType = -1;

        public TextEmojiItems() {
        }

        public TextEmojiItems(List<TextEmojiItem> textEmojiItems, int mode, boolean isBold, int rotate, int autoColorType) {
            this.textEmojiItems = textEmojiItems;
            this.mode = mode;
            this.isBold = isBold;
            this.rotate = rotate;
            this.autoColorType = autoColorType;
        }
    }

    public static class TextEmojiItem
    implements Serializable {
        private static final long serialVersionUID = 2446931600070844621L;
        public boolean isText;
        public int imageId;
        public String text;
        public int color = -65536;
        public boolean isBold = false;
        public int rotate = 0;
        public int textSize = 16;

        public String toString() {
            return "TextEmojiItem{isText=" + this.isText + ", imageId=" + this.imageId + ", text='" + this.text + '\'' + ", color=" + this.color + ", isBold=" + this.isBold + ", rotate=" + this.rotate + ", textSize=" + this.textSize + '}';
        }
    }

    public static class DrawItem
    implements Serializable,
    Parcelable {
        private static final long serialVersionUID = 7174582783687958632L;
        public String data;
        public List<String> colors;
        public int color;
        public int index;
        public static final Parcelable.Creator<DrawItem> CREATOR = new Parcelable.Creator<DrawItem>(){

            public DrawItem createFromParcel(Parcel in) {
                return new DrawItem(in);
            }

            public DrawItem[] newArray(int size) {
                return new DrawItem[size];
            }
        };

        public DrawItem() {
        }

        public DrawItem(String data) {
            this.data = data;
        }

        public DrawItem(String data, List<String> colors) {
            this.data = data;
            this.colors = colors;
        }

        public DrawItem(String data, List<String> colors, int color) {
            this.data = data;
            this.colors = colors;
            this.color = color;
        }

        protected DrawItem(Parcel in) {
            this.data = in.readString();
            this.colors = in.createStringArrayList();
            this.color = in.readInt();
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.data);
            dest.writeStringList(this.colors);
            dest.writeInt(this.color);
        }

        public String toString() {
            return "DrawItem{data='" + this.data + '\'' + ", colors=" + this.colors + ", color=" + this.color + '}';
        }

        public DrawItem copy() {
            DrawItem outer = null;
            try {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ObjectOutputStream oos = new ObjectOutputStream(baos);
                oos.writeObject(this);
                ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
                ObjectInputStream ois = new ObjectInputStream(bais);
                outer = (DrawItem)ois.readObject();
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

    public static class TextColorData {
        public int allTextWidth = 0;
        public List<String> allTextWidths = new ArrayList<String>();
        public List<String> allTextColors = new ArrayList<String>();
    }
}

