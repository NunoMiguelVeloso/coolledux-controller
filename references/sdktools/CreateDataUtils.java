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
import com.jtlkj.sdktools.ColorUtils;
import com.jtlkj.sdktools.HexUtil;
import com.jtlkj.sdktools.ImageUtils;
import com.jtlkj.sdktools.Jotus;
import com.jtlkj.sdktools.SdkLog;
import com.jtlkj.sdktools.SendDataUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CreateDataUtils {
    private static final String TAG = CreateDataUtils.class.getSimpleName();
    private static final String UNICODE12 = "UNICODE12";
    private static final String UNICODE16 = "UNICODE16";
    private static final String UNICODE16_BOLD = "UNICODE16_bold";
    private static final String UNICODE32_32 = "32_32_small";
    private static final String UNICODE32_32_BOLD = "32_32_large";
    private static final String UNICODE32_24 = "32_24_small";
    private static final String UNICODE32_24_BOLD = "32_24_large";
    private static final String UNICODE_20 = "20_small";
    private static final String UNICODE_20_BOLD = "20_large";
    private static final String UNICODE32_16 = "32_16_small";
    private static final String UNICODE32_16_BOLD = "32_16_large";
    private static final String UNICODE32_14 = "32_14_small";
    private static final String UNICODE32_14_BOLD = "32_14_large";
    private static final String UNICODE8 = "8_small";
    private static final String UNICODE8_BOLD = "8_large";
    public static volatile CreateDataUtils mInstance;
    private Context mContext;
    RandomAccessFile mFontLibFileStream = null;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static CreateDataUtils getInstance() {
        if (null != mInstance) return mInstance;
        Class<CreateDataUtils> clazz = CreateDataUtils.class;
        synchronized (CreateDataUtils.class) {
            if (null != mInstance) return mInstance;
            mInstance = new CreateDataUtils();
            // ** MonitorExit[var0] (shouldn't be in output)
            return mInstance;
        }
    }

    public void init(Context context) {
        this.mContext = context;
    }

    private static String[][] rotate(String[][] matrix) {
        int col;
        int row;
        int n = matrix.length;
        String[][] m = new String[n][n];
        for (row = 0; row < n; ++row) {
            for (col = 0; col < n; ++col) {
                m[row][col] = matrix[n - 1 - col][row];
            }
        }
        for (row = 0; row < n; ++row) {
            for (col = 0; col < n; ++col) {
                matrix[row][col] = m[row][col];
            }
        }
        return matrix;
    }

    private static byte[] mirror(byte[] input) {
        byte[] newArray = new byte[input.length];
        for (int i = 0; i <= input.length - 2; i += 2) {
            newArray[i] = input[input.length - 2 - i];
            newArray[i + 1] = input[input.length - 2 + 1 - i];
        }
        return newArray;
    }

    private static byte[] mirror(byte[] input, int byteNumber) {
        byte[] newArray;
        block4: {
            block5: {
                block3: {
                    newArray = new byte[input.length];
                    if (byteNumber != 2) break block3;
                    for (int i = 0; i <= input.length - 2; i += 2) {
                        newArray[i] = input[input.length - 2 - i];
                        newArray[i + 1] = input[input.length - 2 + 1 - i];
                    }
                    break block4;
                }
                if (byteNumber != 3) break block5;
                for (int i = 0; i <= input.length - 3; i += 3) {
                    newArray[i] = input[input.length - 3 - i];
                    newArray[i + 1] = input[input.length - 3 + 1 - i];
                    newArray[i + 2] = input[input.length - 3 + 2 - i];
                }
                break block4;
            }
            if (byteNumber != 4) break block4;
            for (int i = 0; i <= input.length - 4; i += 4) {
                newArray[i] = input[input.length - 4 - i];
                newArray[i + 1] = input[input.length - 4 + 1 - i];
                newArray[i + 2] = input[input.length - 4 + 2 - i];
                newArray[i + 3] = input[input.length - 4 + 3 - i];
            }
        }
        return newArray;
    }

    public static List<String> mirrorCoolledUTextColors(List<String> allTextColors) {
        ArrayList<String> result = new ArrayList<String>();
        int count = allTextColors.size() / 2;
        for (int i = count - 1; i >= 0; --i) {
            int index = i * 2;
            result.add(allTextColors.get(index));
            result.add(allTextColors.get(index + 1));
        }
        return result;
    }

    private static byte[] rotate(int degree, byte[] input) {
        byte[] output = null;
        if (degree == 0 || degree == 360) {
            output = input;
        } else if (degree == 90) {
            output = CreateDataUtils.rotate90Degree(input);
        } else if (degree == 180) {
            output = CreateDataUtils.rotate90Degree(CreateDataUtils.rotate90Degree(input));
        } else if (degree == 270) {
            output = CreateDataUtils.rotate90Degree(CreateDataUtils.rotate90Degree(CreateDataUtils.rotate90Degree(input)));
        }
        return output;
    }

    private List<String> deleteEmptyColorForImageData(List<String> imageData, int showRow) {
        List<String> output = null;
        return output;
    }

    public static List<BaseUtils.DrawItem> rotate(int degree, List<BaseUtils.DrawItem> input, int showRow) {
        List<BaseUtils.DrawItem> output = null;
        if (degree == 0 || degree == 360) {
            output = input;
        } else if (degree == 90) {
            output = CreateDataUtils.rotate90Degree(input, showRow);
        } else if (degree == 180) {
            output = CreateDataUtils.rotate90Degree(CreateDataUtils.rotate90Degree(input, showRow), showRow);
        } else if (degree == 270) {
            output = CreateDataUtils.rotate90Degree(CreateDataUtils.rotate90Degree(CreateDataUtils.rotate90Degree(input, showRow), showRow), showRow);
        }
        return output;
    }

    private static List<BaseUtils.DrawItem> rotate90Degree(List<BaseUtils.DrawItem> input, int showRow) {
        int i;
        int mTempRow = showRow;
        int mTempColumn = showRow;
        int count = mTempRow * mTempColumn;
        ArrayList<BaseUtils.DrawItem> mTempData = new ArrayList<BaseUtils.DrawItem>();
        for (int i2 = 0; i2 < count; ++i2) {
            mTempData.add(new BaseUtils.DrawItem());
        }
        ArrayList<BaseUtils.DrawItem> newSelectedDrawItems = new ArrayList<BaseUtils.DrawItem>();
        for (i = mTempColumn - 1; i >= 0; --i) {
            for (int j = 0; j < mTempRow; ++j) {
                int index = j * mTempColumn + i;
                BaseUtils.DrawItem item = (BaseUtils.DrawItem)mTempData.get(index);
                newSelectedDrawItems.add(item);
            }
        }
        for (i = 0; i < newSelectedDrawItems.size(); ++i) {
            ((BaseUtils.DrawItem)newSelectedDrawItems.get((int)i)).color = input.get((int)i).color;
        }
        return mTempData;
    }

    private static byte[] rotate(int degree, byte[] input, int textSize) {
        byte[] output = null;
        if (degree == 0 || degree == 360) {
            output = input;
        } else if (degree == 90) {
            output = CreateDataUtils.rotate90Degree(input, textSize);
        } else if (degree == 180) {
            output = CreateDataUtils.rotate90Degree(CreateDataUtils.rotate90Degree(input, textSize), textSize);
        } else if (degree == 270) {
            output = CreateDataUtils.rotate90Degree(CreateDataUtils.rotate90Degree(CreateDataUtils.rotate90Degree(input, textSize), textSize), textSize);
        }
        return output;
    }

    private static byte[] rotate90Degree(byte[] input, int textSize) {
        int i;
        int column = textSize;
        int row = textSize;
        ArrayList<String> showData = new ArrayList<String>();
        showData.addAll(CreateDataUtils.byte2hex(input));
        ArrayList<String> result = new ArrayList<String>();
        for (i = 0; i < column * row; ++i) {
            result.add(String.valueOf(false));
        }
        for (i = 0; i < showData.size(); ++i) {
            int showValue = Integer.parseInt((String)showData.get(i), 16);
            int m = row / 8 + (row % 8 > 0 ? 1 : 0);
            int newColumn = i / m;
            int newRow = i % m;
            if (newRow < m - 1) {
                for (int k = 0; k < 8; ++k) {
                    int index = (newRow * 8 + k) * column + newColumn;
                    int value = showValue << k & 0x80;
                    result.set(index, String.valueOf(value == 128));
                }
                continue;
            }
            int temp = row % 8 == 0 ? 8 : row % 8;
            for (int k = 0; k < temp; ++k) {
                int index = (newRow * 8 + k) * column + newColumn;
                int value = showValue << k & 0x80;
                result.set(index, String.valueOf(value == 128));
            }
        }
        String[][] result0Degrees = new String[column][row];
        for (int i2 = 0; i2 < result0Degrees.length; ++i2) {
            for (int j = 0; j < result0Degrees[i2].length; ++j) {
                result0Degrees[i2][j] = (String)result.get(i2 * column + j);
            }
        }
        String[][] resultsRotate90 = CreateDataUtils.rotate(result0Degrees);
        ArrayList<String> listStringRotate90 = new ArrayList<String>();
        for (int i3 = 0; i3 < resultsRotate90.length; ++i3) {
            for (int j = 0; j < resultsRotate90[i3].length; ++j) {
                listStringRotate90.add(result0Degrees[i3][j]);
            }
        }
        ArrayList<String> listHexStringRotate90 = new ArrayList<String>();
        for (int i4 = 0; i4 < column; ++i4) {
            int newRow = row / 8 + (row % 8 > 0 ? 1 : 0);
            for (int j = 0; j < newRow; ++j) {
                int resultInt = 0;
                int target = 0;
                if (j < newRow - 1) {
                    target = 8;
                } else if (j == newRow - 1) {
                    target = row % 8 > 0 ? row % 8 : 8;
                }
                for (int k = 0; k < target; ++k) {
                    int index = (j * 8 + k) * column + i4;
                    boolean flag = Boolean.valueOf((String)listStringRotate90.get(index));
                    boolean temp = flag;
                    int tempValue = (int)((double)temp * Math.pow(2.0, 7 - k));
                    resultInt += tempValue;
                }
                listHexStringRotate90.add(CreateDataUtils.getHexStringForInt(resultInt));
            }
        }
        byte[] finalResult = null;
        for (String str : listHexStringRotate90) {
            byte[] tempData = HexUtil.hexStringToBytes(str);
            if (null == finalResult) {
                finalResult = tempData;
                continue;
            }
            finalResult = CreateDataUtils.concat(finalResult, tempData);
        }
        return finalResult;
    }

    private static byte[] rotate90Degree(byte[] input) {
        int i;
        int column = 16;
        int row = 16;
        ArrayList<String> showData = new ArrayList<String>();
        showData.addAll(CreateDataUtils.byte2hex(input));
        ArrayList<String> result = new ArrayList<String>();
        for (i = 0; i < column * row; ++i) {
            result.add(String.valueOf(false));
        }
        for (i = 0; i < showData.size(); ++i) {
            int showValue = Integer.parseInt((String)showData.get(i), 16);
            int m = row / 8 + (row % 8 > 0 ? 1 : 0);
            int newColumn = i / m;
            int newRow = i % m;
            if (newRow < m - 1) {
                for (int k = 0; k < 8; ++k) {
                    int index = (newRow * 8 + k) * column + newColumn;
                    int value = showValue << k & 0x80;
                    result.set(index, String.valueOf(value == 128));
                }
                continue;
            }
            int temp = row % 8 == 0 ? 8 : row % 8;
            for (int k = 0; k < temp; ++k) {
                int index = (newRow * 8 + k) * column + newColumn;
                int value = showValue << k & 0x80;
                result.set(index, String.valueOf(value == 128));
            }
        }
        String[][] result0Degrees = new String[column][row];
        for (int i2 = 0; i2 < result0Degrees.length; ++i2) {
            for (int j = 0; j < result0Degrees[i2].length; ++j) {
                result0Degrees[i2][j] = (String)result.get(i2 * column + j);
            }
        }
        String[][] resultsRotate90 = CreateDataUtils.rotate(result0Degrees);
        ArrayList<String> listStringRotate90 = new ArrayList<String>();
        for (int i3 = 0; i3 < resultsRotate90.length; ++i3) {
            for (int j = 0; j < resultsRotate90[i3].length; ++j) {
                listStringRotate90.add(result0Degrees[i3][j]);
            }
        }
        ArrayList<String> listHexStringRotate90 = new ArrayList<String>();
        for (int i4 = 0; i4 < column; ++i4) {
            int newRow = row / 8 + (row % 8 > 0 ? 1 : 0);
            for (int j = 0; j < newRow; ++j) {
                int resultInt = 0;
                int target = 0;
                if (j < newRow - 1) {
                    target = 8;
                } else if (j == newRow - 1) {
                    target = row % 8 > 0 ? row % 8 : 8;
                }
                for (int k = 0; k < target; ++k) {
                    int index = (j * 8 + k) * column + i4;
                    boolean flag = Boolean.valueOf((String)listStringRotate90.get(index));
                    boolean temp = flag;
                    int tempValue = (int)((double)temp * Math.pow(2.0, 7 - k));
                    resultInt += tempValue;
                }
                listHexStringRotate90.add(CreateDataUtils.getHexStringForInt(resultInt));
            }
        }
        byte[] finalResult = null;
        for (String str : listHexStringRotate90) {
            byte[] tempData = HexUtil.hexStringToBytes(str);
            if (null == finalResult) {
                finalResult = tempData;
                continue;
            }
            finalResult = CreateDataUtils.concat(finalResult, tempData);
        }
        return finalResult;
    }

    public static byte[] concat(byte[] first, byte[] second) {
        byte[] result = Arrays.copyOf(first, first.length + second.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }

    private static String getHexStringForInt(int dir) {
        String resultStr = Integer.toHexString(dir);
        if (resultStr.length() == 1) {
            resultStr = "0" + resultStr;
        } else if (resultStr.length() == 2) {
            // empty if block
        }
        return resultStr;
    }

    public static byte[] addEmptyColumnForEmoji(byte[] data) {
        byte[] tempData = new byte[]{0, 0};
        data = CreateDataUtils.concat(data, tempData);
        return data;
    }

    public static List<String> addEmptyColumnForImageDataToTheLeft1(List<String> data, int showRow) {
        ArrayList<String> result = new ArrayList<String>();
        for (int i = 0; i < showRow; ++i) {
            result.addAll(ColorUtils.getColorDataWithColorWithRGB444Transfer(-16777216));
        }
        if (data.size() > 0) {
            result.addAll(data);
        }
        return result;
    }

    public static List<String> addEmptyColumnForImageDataToTheLeft1(List<String> data, int spacingNumber, int showRow) {
        List<String> result = new ArrayList<String>();
        for (int i = 0; i < spacingNumber; ++i) {
            result = CreateDataUtils.addEmptyColumnForImageDataToTheLeft1(result, showRow);
        }
        result.addAll(data);
        return result;
    }

    public static byte[] addEmptyColumnForData8ToTheRight(byte[] data) {
        byte[] tempData = new byte[]{0};
        data = CreateDataUtils.concat(data, tempData);
        return data;
    }

    public static byte[] addEmptyColumnForData8ToTheRight(byte[] data, int spacingNumber) {
        byte[] tempData = new byte[]{0};
        for (int i = 0; i < spacingNumber; ++i) {
            data = CreateDataUtils.concat(data, tempData);
        }
        return data;
    }

    public static byte[] addEmptyColumnForData8ToTheLeft(byte[] data) {
        byte[] tempData = new byte[]{0};
        data = CreateDataUtils.concat(tempData, data);
        return data;
    }

    public static byte[] addEmptyColumnForData8ToTheLeft(byte[] data, int spacingNumber) {
        byte[] tempData = new byte[]{0};
        for (int i = 0; i < spacingNumber; ++i) {
            data = CreateDataUtils.concat(tempData, data);
        }
        return data;
    }

    public static byte[] addEmptyColumnForData16ToTheRight(byte[] data) {
        byte[] tempData = new byte[]{0, 0};
        data = CreateDataUtils.concat(data, tempData);
        return data;
    }

    public static byte[] addEmptyColumnForData16ToTheRight(byte[] data, int spacingNumber) {
        byte[] tempData = new byte[]{0, 0};
        for (int i = 0; i < spacingNumber; ++i) {
            data = CreateDataUtils.concat(data, tempData);
        }
        return data;
    }

    public static byte[] addEmptyColumnForData16ToTheLeft(byte[] data) {
        byte[] tempData = new byte[]{0, 0};
        data = CreateDataUtils.concat(tempData, data);
        return data;
    }

    public static byte[] addEmptyColumnForData16ToTheLeft(byte[] data, int spacingNumber) {
        byte[] tempData = new byte[]{0, 0};
        for (int i = 0; i < spacingNumber; ++i) {
            data = CreateDataUtils.concat(tempData, data);
        }
        return data;
    }

    public static byte[] addEmptyColumnForData24ToTheLeft(byte[] data) {
        byte[] tempData = new byte[]{0, 0, 0};
        data = CreateDataUtils.concat(tempData, data);
        return data;
    }

    public static byte[] addEmptyColumnForData24ToTheLeft(byte[] data, int spacingNumber) {
        byte[] tempData = new byte[]{0, 0, 0};
        for (int i = 0; i < spacingNumber; ++i) {
            data = CreateDataUtils.concat(tempData, data);
        }
        return data;
    }

    public static byte[] addEmptyColumnForData24ToTheRight(byte[] data) {
        byte[] tempData = new byte[]{0, 0, 0};
        data = CreateDataUtils.concat(data, tempData);
        return data;
    }

    public static byte[] addEmptyColumnForData24ToTheRight(byte[] data, int spacingNumber) {
        byte[] tempData = new byte[]{0, 0, 0};
        for (int i = 0; i < spacingNumber; ++i) {
            data = CreateDataUtils.concat(data, tempData);
        }
        return data;
    }

    public static byte[] addEmptyColumnForData32ToTheRight(byte[] data) {
        byte[] tempData = new byte[]{0, 0, 0, 0};
        data = CreateDataUtils.concat(data, tempData);
        return data;
    }

    public static byte[] addEmptyColumnForData32ToTheRight(byte[] data, int spacingNumber) {
        byte[] tempData = new byte[]{0, 0, 0, 0};
        for (int i = 0; i < spacingNumber; ++i) {
            data = CreateDataUtils.concat(data, tempData);
        }
        return data;
    }

    public static byte[] addEmptyColumnForData32ToTheLeft(byte[] data) {
        byte[] tempData = new byte[]{0, 0, 0, 0};
        data = CreateDataUtils.concat(tempData, data);
        return data;
    }

    public static byte[] addEmptyColumnForData32ToTheLeft(byte[] data, int spacingNumber) {
        byte[] tempData = new byte[]{0, 0, 0, 0};
        for (int i = 0; i < spacingNumber; ++i) {
            data = CreateDataUtils.concat(tempData, data);
        }
        return data;
    }

    public static byte[] addTwoEmptyColumnForData32ToTheRight(byte[] data) {
        byte[] tempData = new byte[]{0, 0, 0, 0, 0, 0, 0, 0};
        data = CreateDataUtils.concat(data, tempData);
        return data;
    }

    public static byte[] addTwoEmptyColumnForData24ToTheRight(byte[] data) {
        byte[] tempData = new byte[]{0, 0, 0, 0, 0, 0};
        data = CreateDataUtils.concat(data, tempData);
        return data;
    }

    public static byte[] addTwoEmptyColumnForData32ToTheLeft(byte[] data) {
        byte[] tempData = new byte[]{0, 0, 0, 0, 0, 0, 0, 0};
        data = CreateDataUtils.concat(tempData, data);
        return data;
    }

    public static byte[] addTwoEmptyColumnForData24ToTheLeft(byte[] data) {
        byte[] tempData = new byte[]{0, 0, 0, 0, 0, 0};
        data = CreateDataUtils.concat(tempData, data);
        return data;
    }

    public static List<BaseUtils.DrawItem> addEmptyColumnForDrawItemsToTheLeft(List<BaseUtils.DrawItem> data, int showRow, int spacingNumber) {
        ArrayList<BaseUtils.DrawItem> result = new ArrayList<BaseUtils.DrawItem>();
        for (int i = 0; i < spacingNumber; ++i) {
            for (int j = 0; j < showRow; ++j) {
                result.add(new BaseUtils.DrawItem());
            }
        }
        result.addAll(data);
        return result;
    }

    public static List<BaseUtils.DrawItem> addEmptyColumnForDrawItemsToTheRight(List<BaseUtils.DrawItem> data, int showRow, int spacingNumber) {
        ArrayList<BaseUtils.DrawItem> result = new ArrayList<BaseUtils.DrawItem>();
        result.addAll(data);
        for (int i = 0; i < spacingNumber; ++i) {
            for (int j = 0; j < showRow; ++j) {
                result.add(new BaseUtils.DrawItem());
            }
        }
        return result;
    }

    public static List<String> addEmptyColumnForImageDataToTheRight(List<String> data, int showRow, int spacingNumber) {
        ArrayList<String> result = new ArrayList<String>();
        result.addAll(data);
        for (int i = 0; i < spacingNumber; ++i) {
            for (int j = 0; j < showRow; ++j) {
                result.addAll(ColorUtils.getColorDataWithColorWithRGB444Transfer(0));
            }
        }
        return result;
    }

    public static List<String> addEmptyColumnForImageDataToTheLeft(List<String> data, int showRow, int spacingNumber) {
        ArrayList<String> result = new ArrayList<String>();
        for (int i = 0; i < spacingNumber; ++i) {
            for (int j = 0; j < showRow; ++j) {
                result.addAll(ColorUtils.getColorDataWithColorWithRGB444Transfer(0));
            }
        }
        result.addAll(data);
        return result;
    }

    public static byte[] transfer24FontTo32(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 3 == 2) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 4; i2 += 4) {
            byte tempValue1 = (byte)((0xF & data[i2]) << 4);
            byte tempValue2 = (byte)((0xF & data[i2 + 1]) << 4);
            byte tempValue3 = (byte)((0xF & data[i2 + 2]) << 4);
            data[i2] = (byte)((data[i2] & 0xFF) >>> 4);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 4);
            data[i2 + 1] = (byte)(data[i2 + 1] | tempValue1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 4);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue2);
            data[i2 + 3] = (byte)((data[i2 + 3] & 0xFF) >>> 4);
            data[i2 + 3] = (byte)(data[i2 + 3] | tempValue3);
        }
        byte[] newTempData = new byte[]{0, 0, 0, 0};
        for (i = 0; i < 4; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 4; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer20FontTo32(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 3 == 2) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 4; i2 += 4) {
            byte tempValue1 = (byte)((0x3F & data[i2]) << 2);
            byte tempValue2 = (byte)((0x3F & data[i2 + 1]) << 2);
            byte tempValue3 = (byte)((0x3F & data[i2 + 2]) << 2);
            data[i2] = (byte)((data[i2] & 0xFF) >>> 6);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 6);
            data[i2 + 1] = (byte)(data[i2 + 1] | tempValue1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 6);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue2);
            data[i2 + 3] = (byte)((data[i2 + 3] & 0xFF) >>> 6);
            data[i2 + 3] = (byte)(data[i2 + 3] | tempValue3);
        }
        byte[] newTempData = new byte[]{0, 0, 0, 0};
        for (i = 0; i < 6; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 6; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer16FontTo32(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0, 0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 2 == 1) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 4; i2 += 4) {
            void tempValue1 = data[i2];
            void tempValue2 = data[i2 + 1];
            data[i2] = 0;
            data[i2 + 1] = tempValue1;
            data[i2 + 2] = tempValue2;
            data[i2 + 3] = 0;
        }
        byte[] newTempData = new byte[]{0, 0, 0, 0};
        for (i = 0; i < 8; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 8; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer14FontTo32(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0, 0};
        for (i2 = 0; i2 < input.length; ++i2) {
            if (i2 % 2 == 1) {
                byte[] tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            byte[] tempData2 = new byte[]{input[i2]};
            data = null == data ? tempData2 : CreateDataUtils.concat(data, tempData2);
        }
        for (i2 = 0; i2 <= data.length - 4; i2 += 4) {
            void tempValue1 = data[i2];
            void tempValue2 = data[i2 + 1];
            data[i2] = 0;
            data[i2 + 1] = tempValue1;
            data[i2 + 2] = tempValue2;
            data[i2 + 3] = 0;
        }
        for (i2 = 0; i2 <= data.length - 4; i2 += 4) {
            byte tempValue = (byte)((1 & data[i2 + 1]) << 7);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 1);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue);
        }
        byte[] newTempData = new byte[]{0, 0, 0, 0};
        for (i = 0; i < 9; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 9; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer12FontTo32(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0, 0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 2 == 1) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 4; i2 += 4) {
            void tempValue1 = data[i2];
            void tempValue2 = data[i2 + 1];
            data[i2] = 0;
            data[i2 + 1] = tempValue1;
            data[i2 + 2] = tempValue2;
            data[i2 + 3] = 0;
        }
        for (i2 = 0; i2 <= data.length - 4; i2 += 4) {
            byte tempValue = (byte)((3 & data[i2 + 1]) << 6);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 2);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 2);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue);
        }
        byte[] newTempData = new byte[]{0, 0, 0, 0};
        for (i = 0; i < 10; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 10; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer20FontTo24(byte[] input) {
        int i;
        byte[] data = input;
        for (int i2 = 0; i2 <= data.length - 3; i2 += 3) {
            byte tempValue1 = (byte)((0xF & data[i2]) << 6);
            byte tempValue2 = (byte)((0xF & data[i2 + 1]) << 6);
            data[i2] = (byte)((data[i2] & 0xFF) >>> 2);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 2);
            data[i2 + 1] = (byte)(data[i2 + 1] | tempValue1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 2);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue2);
        }
        byte[] newTempData = new byte[]{0, 0, 0};
        for (i = 0; i < 2; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 2; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer16FontTo24(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 2 == 1) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 3; i2 += 3) {
            byte tempValue1 = (byte)((0xF & data[i2]) << 4);
            byte tempValue2 = (byte)((0xF & data[i2 + 1]) << 4);
            data[i2] = (byte)((data[i2] & 0xFF) >>> 4);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 4);
            data[i2 + 1] = (byte)(data[i2 + 1] | tempValue1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 4);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue2);
        }
        byte[] newTempData = new byte[]{0, 0, 0};
        for (i = 0; i < 4; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 4; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer14FontTo24(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 2 == 1) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 3; i2 += 3) {
            byte tempValue1 = (byte)((0x1F & data[i2]) << 3);
            byte tempValue2 = (byte)((0x1F & data[i2 + 1]) << 3);
            data[i2] = (byte)((data[i2] & 0xFF) >>> 5);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 5);
            data[i2 + 1] = (byte)(data[i2 + 1] | tempValue1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 5);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue2);
        }
        byte[] newTempData = new byte[]{0, 0, 0};
        for (i = 0; i < 5; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 5; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer12FontTo24(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 2 == 1) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 3; i2 += 3) {
            byte tempValue1 = (byte)((0x3F & data[i2]) << 2);
            byte tempValue2 = (byte)((0x3F & data[i2 + 1]) << 2);
            data[i2] = (byte)((data[i2] & 0xFF) >>> 6);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 6);
            data[i2 + 1] = (byte)(data[i2 + 1] | tempValue1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 6);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue2);
        }
        byte[] newTempData = new byte[]{0, 0, 0};
        for (i = 0; i < 6; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 6; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer16FontTo20(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 2 == 1) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 3; i2 += 3) {
            byte tempValue1 = (byte)((0xF & data[i2]) << 6);
            byte tempValue2 = (byte)((0xF & data[i2 + 1]) << 6);
            data[i2] = (byte)((data[i2] & 0xFF) >>> 2);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 2);
            data[i2 + 1] = (byte)(data[i2 + 1] | tempValue1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 2);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue2);
        }
        byte[] newTempData = new byte[]{0, 0, 0};
        for (i = 0; i < 2; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 2; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer14FontTo20(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 2 == 1) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 3; i2 += 3) {
            byte tempValue1 = (byte)((0x1F & data[i2]) << 5);
            byte tempValue2 = (byte)((0x1F & data[i2 + 1]) << 5);
            data[i2] = (byte)((data[i2] & 0xFF) >>> 3);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 3);
            data[i2 + 1] = (byte)(data[i2 + 1] | tempValue1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 3);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue2);
        }
        byte[] newTempData = new byte[]{0, 0, 0};
        for (i = 0; i < 3; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 3; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer12FontTo20(byte[] input) {
        int i;
        int i2;
        byte[] data = null;
        byte[] emptyData = new byte[]{0};
        for (i2 = 0; i2 < input.length; ++i2) {
            byte[] tempData;
            if (i2 % 2 == 1) {
                tempData = new byte[]{input[i2]};
                data = CreateDataUtils.concat(data, tempData);
                data = CreateDataUtils.concat(data, emptyData);
                continue;
            }
            tempData = new byte[]{input[i2]};
            data = null == data ? tempData : CreateDataUtils.concat(data, tempData);
        }
        for (i2 = 0; i2 <= data.length - 3; i2 += 3) {
            byte tempValue1 = (byte)((0x3F & data[i2]) << 4);
            byte tempValue2 = (byte)((0x3F & data[i2 + 1]) << 4);
            data[i2] = (byte)((data[i2] & 0xFF) >>> 4);
            data[i2 + 1] = (byte)((data[i2 + 1] & 0xFF) >>> 4);
            data[i2 + 1] = (byte)(data[i2 + 1] | tempValue1);
            data[i2 + 2] = (byte)((data[i2 + 2] & 0xFF) >>> 4);
            data[i2 + 2] = (byte)(data[i2 + 2] | tempValue2);
        }
        byte[] newTempData = new byte[]{0, 0, 0};
        for (i = 0; i < 4; ++i) {
            data = CreateDataUtils.concat(newTempData, data);
        }
        for (i = 0; i < 4; ++i) {
            data = CreateDataUtils.concat(data, newTempData);
        }
        return data;
    }

    public static byte[] transfer14FontTo16(byte[] input) {
        byte[] data = input;
        for (int i = 0; i <= data.length - 2; i += 2) {
            byte tempValue1 = (byte)((1 & data[i]) << 7);
            data[i] = (byte)((data[i] & 0xFF) >>> 1);
            data[i + 1] = (byte)((data[i + 1] & 0xFF) >>> 1);
            data[i + 1] = (byte)(data[i + 1] | tempValue1);
        }
        byte[] newTempData = new byte[]{0, 0};
        data = CreateDataUtils.concat(newTempData, data);
        data = CreateDataUtils.concat(data, newTempData);
        return data;
    }

    public static byte[] transfer12FontTo16(byte[] input) {
        byte[] data = input;
        for (int i = 0; i <= data.length - 2; i += 2) {
            byte tempValue1 = (byte)((3 & data[i]) << 6);
            data[i] = (byte)((data[i] & 0xFF) >>> 2);
            data[i + 1] = (byte)((data[i + 1] & 0xFF) >>> 2);
            data[i + 1] = (byte)(data[i + 1] | tempValue1);
        }
        byte[] newTempData = new byte[]{0, 0, 0, 0};
        data = CreateDataUtils.concat(newTempData, data);
        data = CreateDataUtils.concat(data, newTempData);
        return data;
    }

    public static byte[] transfer12FontTo14(byte[] input) {
        byte[] data = input;
        for (int i = 0; i <= data.length - 2; i += 2) {
            byte tempValue1 = (byte)((1 & data[i]) << 7);
            data[i] = (byte)((data[i] & 0xFF) >>> 1);
            data[i + 1] = (byte)((data[i + 1] & 0xFF) >>> 1);
            data[i + 1] = (byte)(data[i + 1] | tempValue1);
        }
        byte[] newTempData = new byte[]{0, 0};
        data = CreateDataUtils.concat(newTempData, data);
        data = CreateDataUtils.concat(data, newTempData);
        return data;
    }

    public static byte[] addEmptyColumnForEmojiFor1632A(byte[] data) {
        byte[] tempData = new byte[16];
        for (int i = 0; i < tempData.length; ++i) {
            tempData[i] = 0;
        }
        data = CreateDataUtils.concat(data, tempData);
        return data;
    }

    private static byte[] deleteEmptyColumnFor8(byte[] data) {
        int i;
        byte[] result = null;
        int indexFromLeft = 0;
        int indexFromRight = data.length - 1;
        boolean isAllEmpty = true;
        for (i = 0; i <= data.length - 1; ++i) {
            if (data[i] == 0) continue;
            isAllEmpty = false;
            break;
        }
        if (isAllEmpty) {
            for (i = 0; i < 8; ++i) {
                byte[] temp = new byte[]{0};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            }
        } else {
            for (i = 0; i <= data.length - 1; ++i) {
                if (data[i] == 0) continue;
                indexFromLeft = i;
                break;
            }
            for (i = data.length - 1; i >= 0; --i) {
                if (data[i] == 0) continue;
                indexFromRight = i;
                break;
            }
            if (indexFromLeft < indexFromRight) {
                for (i = indexFromLeft; i <= indexFromRight; ++i) {
                    byte[] temp = new byte[]{data[i]};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            } else if (indexFromLeft == indexFromRight) {
                byte[] temp = new byte[]{data[indexFromLeft]};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            } else if (indexFromLeft > indexFromRight) {
                for (i = 0; i < 8; ++i) {
                    byte[] temp = new byte[]{0};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            }
        }
        if (null == result) {
            return data;
        }
        return result;
    }

    public static byte[] deleteEmptyColumnFor12(byte[] data) {
        int i;
        byte[] result = null;
        int indexFromLeft = 0;
        int indexFromRight = data.length - 2;
        boolean isAllEmpty = true;
        for (i = 0; i <= data.length - 2; i += 2) {
            if (data[i] == 0 && data[i + 1] == 0) continue;
            isAllEmpty = false;
            break;
        }
        if (isAllEmpty) {
            for (i = 0; i < 8; ++i) {
                byte[] temp = new byte[]{0, 0};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            }
        } else {
            for (i = 0; i <= data.length - 2; i += 2) {
                if (data[i] == 0 && data[i + 1] == 0) continue;
                indexFromLeft = i;
                break;
            }
            for (i = data.length - 2; i >= 0; i -= 2) {
                if (data[i] == 0 && data[i + 1] == 0) continue;
                indexFromRight = i;
                break;
            }
            if (indexFromLeft < indexFromRight) {
                for (i = indexFromLeft; i <= indexFromRight; i += 2) {
                    byte[] temp = new byte[]{data[i], data[i + 1]};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            } else if (indexFromLeft == indexFromRight) {
                byte[] temp = new byte[]{data[indexFromLeft], data[indexFromLeft + 1]};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            } else if (indexFromLeft > indexFromRight) {
                for (i = 0; i < 6; ++i) {
                    byte[] temp = new byte[]{0, 0};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            }
        }
        if (null == result) {
            return data;
        }
        return result;
    }

    private static byte[] deleteEmptyColumnFor14(byte[] data) {
        int i;
        byte[] result = null;
        int indexFromLeft = 0;
        int indexFromRight = data.length - 2;
        boolean isAllEmpty = true;
        for (i = 0; i <= data.length - 2; i += 2) {
            if (data[i] == 0 && data[i + 1] == 0) continue;
            isAllEmpty = false;
            break;
        }
        if (isAllEmpty) {
            for (i = 0; i < 7; ++i) {
                byte[] temp = new byte[]{0, 0};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            }
        } else {
            for (i = 0; i <= data.length - 2; i += 2) {
                if (data[i] == 0 && data[i + 1] == 0) continue;
                indexFromLeft = i;
                break;
            }
            for (i = data.length - 2; i >= 0; i -= 2) {
                if (data[i] == 0 && data[i + 1] == 0) continue;
                indexFromRight = i;
                break;
            }
            if (indexFromLeft < indexFromRight) {
                for (i = indexFromLeft; i <= indexFromRight; i += 2) {
                    byte[] temp = new byte[]{data[i], data[i + 1]};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            } else if (indexFromLeft == indexFromRight) {
                byte[] temp = new byte[]{data[indexFromLeft], data[indexFromLeft + 1]};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            } else if (indexFromLeft > indexFromRight) {
                for (i = 0; i < 7; ++i) {
                    byte[] temp = new byte[]{0, 0};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            }
        }
        if (null == result) {
            return data;
        }
        return result;
    }

    private static byte[] deleteEmptyColumnFor16(byte[] data) {
        int i;
        byte[] result = null;
        int indexFromLeft = 0;
        int indexFromRight = data.length - 2;
        boolean isAllEmpty = true;
        for (i = 0; i <= data.length - 2; i += 2) {
            if (data[i] == 0 && data[i + 1] == 0) continue;
            isAllEmpty = false;
            break;
        }
        if (isAllEmpty) {
            for (i = 0; i < 8; ++i) {
                byte[] temp = new byte[]{0, 0};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            }
        } else {
            for (i = 0; i <= data.length - 2; i += 2) {
                if (data[i] == 0 && data[i + 1] == 0) continue;
                indexFromLeft = i;
                break;
            }
            for (i = data.length - 2; i >= 0; i -= 2) {
                if (data[i] == 0 && data[i + 1] == 0) continue;
                indexFromRight = i;
                break;
            }
            if (indexFromLeft < indexFromRight) {
                for (i = indexFromLeft; i <= indexFromRight; i += 2) {
                    byte[] temp = new byte[]{data[i], data[i + 1]};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            } else if (indexFromLeft == indexFromRight) {
                byte[] temp = new byte[]{data[indexFromLeft], data[indexFromLeft + 1]};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            } else if (indexFromLeft > indexFromRight) {
                for (i = 0; i < 8; ++i) {
                    byte[] temp = new byte[]{0, 0};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            }
        }
        if (null == result) {
            return data;
        }
        return result;
    }

    private static byte[] deleteEmptyColumnFor24(byte[] data) {
        int i;
        byte[] result = null;
        int indexFromLeft = 0;
        int indexFromRight = data.length - 3;
        boolean isAllEmpty = true;
        for (i = 0; i <= data.length - 3; i += 3) {
            if (data[i] == 0 && data[i + 1] == 0 && data[i + 2] == 0) continue;
            isAllEmpty = false;
            break;
        }
        if (isAllEmpty) {
            for (i = 0; i < 12; ++i) {
                byte[] temp = new byte[]{0, 0, 0};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            }
        } else {
            for (i = 0; i <= data.length - 3; i += 3) {
                if (data[i] == 0 && data[i + 1] == 0 && data[i + 2] == 0) continue;
                indexFromLeft = i;
                break;
            }
            for (i = data.length - 3; i >= 0; i -= 3) {
                if (data[i] == 0 && data[i + 1] == 0 && data[i + 2] == 0) continue;
                indexFromRight = i;
                break;
            }
            if (indexFromLeft < indexFromRight) {
                for (i = indexFromLeft; i <= indexFromRight; i += 3) {
                    byte[] temp = new byte[]{data[i], data[i + 1], data[i + 2]};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            } else if (indexFromLeft == indexFromRight) {
                byte[] temp = new byte[]{data[indexFromLeft], data[indexFromLeft + 1], data[indexFromLeft + 2]};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            } else if (indexFromLeft > indexFromRight) {
                for (i = 0; i < 12; ++i) {
                    byte[] temp = new byte[]{0, 0, 0};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            }
        }
        if (null == result) {
            return data;
        }
        return result;
    }

    private static byte[] deleteEmptyColumnFor32(byte[] data) {
        int i;
        byte[] result = null;
        int indexFromLeft = 0;
        int indexFromRight = data.length - 4;
        boolean isAllEmpty = true;
        for (i = 0; i <= data.length - 4; i += 4) {
            if (data[i] == 0 && data[i + 1] == 0 && data[i + 2] == 0 && data[i + 3] == 0) continue;
            isAllEmpty = false;
            break;
        }
        if (isAllEmpty) {
            for (i = 0; i < 16; ++i) {
                byte[] temp = new byte[]{0, 0, 0, 0};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            }
        } else {
            for (i = 0; i <= data.length - 4; i += 4) {
                if (data[i] == 0 && data[i + 1] == 0 && data[i + 2] == 0 && data[i + 3] == 0) continue;
                indexFromLeft = i;
                break;
            }
            for (i = data.length - 4; i >= 0; i -= 4) {
                if (data[i] == 0 && data[i + 1] == 0 && data[i + 2] == 0 && data[i + 3] == 0) continue;
                indexFromRight = i;
                break;
            }
            if (indexFromLeft < indexFromRight) {
                for (i = indexFromLeft; i <= indexFromRight; i += 4) {
                    byte[] temp = new byte[]{data[i], data[i + 1], data[i + 2], data[i + 3]};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            } else if (indexFromLeft == indexFromRight) {
                byte[] temp = new byte[]{data[indexFromLeft], data[indexFromLeft + 1], data[indexFromLeft + 2], data[indexFromLeft + 3]};
                result = null == result ? temp : CreateDataUtils.concat(result, temp);
            } else if (indexFromLeft > indexFromRight) {
                for (i = 0; i < 16; ++i) {
                    byte[] temp = new byte[]{0, 0, 0, 0};
                    result = null == result ? temp : CreateDataUtils.concat(result, temp);
                }
            }
        }
        if (null == result) {
            return data;
        }
        return result;
    }

    public static byte[] addStaticDataForCoolledux32(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result = new byte[]{};
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 4;
            int tempCurrentColumn = currentLength / 4 % column;
            if (tempCurrentColumn == 0) {
                result = inputData;
            } else {
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] addStaticDataForCoolledux24(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result = new byte[]{};
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 3;
            int tempCurrentColumn = currentLength / 3 % column;
            if (tempCurrentColumn == 0) {
                result = inputData;
            } else {
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] addStaticDataForCoolledux16(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result = new byte[]{};
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            if (tempCurrentColumn == 0) {
                result = inputData;
            } else {
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] addStaticDataForCoolledux14(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result = new byte[]{};
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            if (tempCurrentColumn == 0) {
                result = inputData;
            } else {
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] addStaticDataForCoolledux12(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result = new byte[]{};
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            if (tempCurrentColumn == 0) {
                result = inputData;
            } else {
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] addStaticDataForCoolledux8(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result = new byte[]{};
        if (null == currentData) {
            result = inputData;
        } else {
            int inputLength;
            int currentLength = currentData.length;
            int inputColumn = inputLength = inputData.length;
            int tempCurrentColumn = currentLength % column;
            if (tempCurrentColumn == 0) {
                result = inputData;
            } else {
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static List<String> addStaticDataForCoolledux12(List<String> imageData, byte[] currentData, byte[] inputData, int column, int spacingNumber, int showRow) {
        List<Object> result = new ArrayList();
        if (null == currentData) {
            result = imageData;
        } else {
            int currentRestColumn;
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            result = tempCurrentColumn == 0 ? imageData : ((currentRestColumn = column - tempCurrentColumn) < inputColumn + spacingNumber ? CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, currentRestColumn) : CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, spacingNumber));
        }
        return result;
    }

    public static List<String> addStaticDataForCoolledux14(List<String> imageData, byte[] currentData, byte[] inputData, int column, int spacingNumber, int showRow) {
        List<Object> result = new ArrayList();
        if (null == currentData) {
            result = imageData;
        } else {
            int currentRestColumn;
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            result = tempCurrentColumn == 0 ? imageData : ((currentRestColumn = column - tempCurrentColumn) < inputColumn + spacingNumber ? CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, currentRestColumn) : CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, spacingNumber));
        }
        return result;
    }

    public static List<String> addStaticDataForCoolledux16(List<String> imageData, byte[] currentData, byte[] inputData, int column, int spacingNumber, int showRow) {
        List<Object> result = new ArrayList();
        if (null == currentData) {
            result = imageData;
        } else {
            int currentRestColumn;
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            result = tempCurrentColumn == 0 ? imageData : ((currentRestColumn = column - tempCurrentColumn) < inputColumn + spacingNumber ? CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, currentRestColumn) : CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, spacingNumber));
        }
        return result;
    }

    public static List<String> addStaticDataForCoolledux24(List<String> imageData, byte[] currentData, byte[] inputData, int column, int spacingNumber, int showRow) {
        List<Object> result = new ArrayList();
        if (null == currentData) {
            result = imageData;
        } else {
            int currentRestColumn;
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 3;
            int tempCurrentColumn = currentLength / 3 % column;
            result = tempCurrentColumn == 0 ? imageData : ((currentRestColumn = column - tempCurrentColumn) < inputColumn + spacingNumber ? CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, currentRestColumn) : CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, spacingNumber));
        }
        return result;
    }

    public static List<String> addStaticDataForCoolledux32(List<String> imageData, byte[] currentData, byte[] inputData, int column, int spacingNumber, int showRow) {
        List<Object> result = new ArrayList();
        if (null == currentData) {
            result = imageData;
        } else {
            int currentRestColumn;
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 4;
            int tempCurrentColumn = currentLength / 4 % column;
            result = tempCurrentColumn == 0 ? imageData : ((currentRestColumn = column - tempCurrentColumn) < inputColumn + spacingNumber ? CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, currentRestColumn) : CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, spacingNumber));
        }
        return result;
    }

    public static byte[] checkSegment16(byte[] currentData, byte[] inputData, int column) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + 1) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment16(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment14(byte[] currentData, byte[] inputData, int column) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + 1) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment8(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int inputLength;
            int currentLength = currentData.length;
            int inputColumn = inputLength = inputData.length;
            int tempCurrentColumn = currentLength % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment14(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment12(byte[] currentData, byte[] inputData, int column) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + 1) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment12(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 2;
            int tempCurrentColumn = currentLength / 2 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment24(byte[] currentData, byte[] inputData, int column) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 3;
            int tempCurrentColumn = currentLength / 3 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + 1) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment24(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 3;
            int tempCurrentColumn = currentLength / 3 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment32(byte[] currentData, byte[] inputData, int column) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 4;
            int tempCurrentColumn = currentLength / 4 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + 1) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static byte[] checkSegment32(byte[] currentData, byte[] inputData, int column, int spacingNumber) {
        byte[] result;
        if (null == currentData) {
            result = inputData;
        } else {
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / 4;
            int tempCurrentColumn = currentLength / 4 % column;
            if (tempCurrentColumn == 0) {
                result = CreateDataUtils.concat(currentData, inputData);
            } else {
                result = currentData;
                int currentRestColumn = column - tempCurrentColumn;
                if (currentRestColumn < inputColumn + spacingNumber) {
                    for (int i = 0; i < currentRestColumn; ++i) {
                        result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
                    }
                    result = CreateDataUtils.concat(result, inputData);
                } else {
                    result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result, spacingNumber);
                    result = CreateDataUtils.concat(result, inputData);
                }
            }
        }
        return result;
    }

    public static List<byte[]> splitBytes(byte[] input, int column) {
        int count = 2 * column;
        ArrayList<byte[]> result = new ArrayList<byte[]>();
        if (input == null || column <= 0 || input.length % count != 0) {
            return result;
        }
        int numberOfChunks = input.length / count;
        for (int i = 0; i < numberOfChunks; ++i) {
            byte[] chunk = new byte[count];
            System.arraycopy(input, i * count, chunk, 0, count);
            result.add(chunk);
        }
        return result;
    }

    public static List<byte[]> splitBytes(byte[] input, int column, int byteNumber) {
        int i;
        int count = byteNumber * column;
        ArrayList<byte[]> result = new ArrayList<byte[]>();
        if (input.length % count != 0) {
            int rest = count - input.length % count;
            for (i = 0; i < rest; ++i) {
                byte[] tempData = new byte[]{0};
                input = CreateDataUtils.concat(input, tempData);
            }
        }
        if (input == null || column <= 0) {
            return result;
        }
        int numberOfChunks = input.length / count;
        if (numberOfChunks == 0) {
            result.add(input);
        } else {
            for (i = 0; i < numberOfChunks; ++i) {
                byte[] chunk = new byte[count];
                System.arraycopy(input, i * count, chunk, 0, count);
                result.add(chunk);
            }
        }
        return result;
    }

    private static byte[] addAllSpiltedBytes(List<byte[]> input) {
        byte[] result = new byte[]{};
        for (byte[] temp : input) {
            result = CreateDataUtils.concat(result, CreateDataUtils.mirror(temp));
        }
        return result;
    }

    private static byte[] addAllSpiltedBytes(List<byte[]> input, int byteNumber) {
        byte[] result = new byte[]{};
        for (byte[] temp : input) {
            result = CreateDataUtils.concat(result, CreateDataUtils.mirror(temp, byteNumber));
        }
        return result;
    }

    private static List<byte[]> getSingleTextEmojiData(List<byte[]> input, int byteNumber) {
        ArrayList<byte[]> result = new ArrayList<byte[]>();
        ArrayList<byte[]> mirroredInput = new ArrayList<byte[]>();
        for (byte[] temp : input) {
            mirroredInput.add(CreateDataUtils.mirror(temp, byteNumber));
        }
        return result;
    }

    private static byte[] dealSegmentResult16(byte[] input, int column) {
        byte[] result;
        int inputColumn = input.length / 2;
        int restCount = input.length % (2 * column);
        int count = input.length / (2 * column);
        if (restCount == 0) {
            result = input;
        } else if (count == 0) {
            result = input;
            int restColumn = column - inputColumn % column;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheLeft(result);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
        } else {
            int resultLength = 2 * column * count;
            result = new byte[resultLength];
            for (int i = 0; i < resultLength; ++i) {
                result[i] = input[i];
            }
            int restInputLength = input.length - resultLength;
            byte[] restInput = new byte[restInputLength];
            for (int i = 0; i < restInputLength; ++i) {
                restInput[i] = input[resultLength + i];
            }
            int restColumn = column - restInputLength / 2;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData16ToTheLeft(restInput);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                restInput = CreateDataUtils.addEmptyColumnForData16ToTheLeft(restInput);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData16ToTheRight(restInput);
            }
            result = CreateDataUtils.concat(result, restInput);
        }
        return result;
    }

    private static byte[] dealSegmentResult14(byte[] input, int column) {
        byte[] result;
        int inputColumn = input.length / 2;
        int restCount = input.length % (2 * column);
        int count = input.length / (2 * column);
        if (restCount == 0) {
            result = input;
        } else if (count == 0) {
            result = input;
            int restColumn = column - inputColumn % column;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheLeft(result);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
        } else {
            int resultLength = 2 * column * count;
            result = new byte[resultLength];
            for (int i = 0; i < resultLength; ++i) {
                result[i] = input[i];
            }
            int restInputLength = input.length - resultLength;
            byte[] restInput = new byte[restInputLength];
            for (int i = 0; i < restInputLength; ++i) {
                restInput[i] = input[resultLength + i];
            }
            int restColumn = column - restInputLength / 2;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData16ToTheLeft(restInput);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                restInput = CreateDataUtils.addEmptyColumnForData16ToTheLeft(restInput);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData16ToTheRight(restInput);
            }
            result = CreateDataUtils.concat(result, restInput);
        }
        return result;
    }

    private static byte[] dealSegmentResult12(byte[] input, int column) {
        byte[] result;
        int inputColumn = input.length / 2;
        int restCount = input.length % (2 * column);
        int count = input.length / (2 * column);
        if (restCount == 0) {
            result = input;
        } else if (count == 0) {
            result = input;
            int restColumn = column - inputColumn % column;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheLeft(result);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
        } else {
            int resultLength = 2 * column * count;
            result = new byte[resultLength];
            for (int i = 0; i < resultLength; ++i) {
                result[i] = input[i];
            }
            int restInputLength = input.length - resultLength;
            byte[] restInput = new byte[restInputLength];
            for (int i = 0; i < restInputLength; ++i) {
                restInput[i] = input[resultLength + i];
            }
            int restColumn = column - restInputLength / 2;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData16ToTheLeft(restInput);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                restInput = CreateDataUtils.addEmptyColumnForData16ToTheLeft(restInput);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData16ToTheRight(restInput);
            }
            result = CreateDataUtils.concat(result, restInput);
        }
        return result;
    }

    private static byte[] dealSegmentResult8(byte[] input, int column) {
        byte[] result;
        int inputColumn = input.length;
        int restCount = input.length % column;
        int count = input.length / column;
        if (restCount == 0) {
            result = input;
        } else if (count == 0) {
            result = input;
            int restColumn = column - inputColumn % column;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData8ToTheLeft(result);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result);
            }
        } else {
            int resultLength = column * count;
            result = new byte[resultLength];
            for (int i = 0; i < resultLength; ++i) {
                result[i] = input[i];
            }
            int restInputLength = input.length - resultLength;
            byte[] restInput = new byte[restInputLength];
            for (int i = 0; i < restInputLength; ++i) {
                restInput[i] = input[resultLength + i];
            }
            int restColumn = column - restInputLength;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData8ToTheLeft(restInput);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                restInput = CreateDataUtils.addEmptyColumnForData8ToTheLeft(restInput);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData8ToTheRight(restInput);
            }
            result = CreateDataUtils.concat(result, restInput);
        }
        return result;
    }

    private static byte[] dealSegmentResult24(byte[] input, int column) {
        byte[] result;
        int inputColumn = input.length / 3;
        int restCount = input.length % (3 * column);
        int count = input.length / (3 * column);
        if (restCount == 0) {
            result = input;
        } else if (count == 0) {
            result = input;
            int restColumn = column - inputColumn % column;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData24ToTheLeft(result);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
            }
        } else {
            int resultLength = 3 * column * count;
            result = new byte[resultLength];
            for (int i = 0; i < resultLength; ++i) {
                result[i] = input[i];
            }
            int restInputLength = input.length - resultLength;
            byte[] restInput = new byte[restInputLength];
            for (int i = 0; i < restInputLength; ++i) {
                restInput[i] = input[resultLength + i];
            }
            int restColumn = column - restInputLength / 3;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData24ToTheLeft(restInput);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                restInput = CreateDataUtils.addEmptyColumnForData24ToTheLeft(restInput);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData24ToTheRight(restInput);
            }
            result = CreateDataUtils.concat(result, restInput);
        }
        return result;
    }

    private static byte[] dealSegmentResult32(byte[] input, int column) {
        byte[] result;
        int inputColumn = input.length / 4;
        int restCount = input.length % (4 * column);
        int count = input.length / (4 * column);
        if (restCount == 0) {
            result = input;
        } else if (count == 0) {
            result = input;
            int restColumn = column - inputColumn % column;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData32ToTheLeft(result);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
            }
        } else {
            int resultLength = 4 * column * count;
            result = new byte[resultLength];
            for (int i = 0; i < resultLength; ++i) {
                result[i] = input[i];
            }
            int restInputLength = input.length - resultLength;
            byte[] restInput = new byte[restInputLength];
            for (int i = 0; i < restInputLength; ++i) {
                restInput[i] = input[resultLength + i];
            }
            int restColumn = column - restInputLength / 4;
            int halfRestColumn = restColumn / 2;
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData32ToTheLeft(restInput);
            }
            int isDouble = restColumn % 2;
            if (isDouble != 0) {
                restInput = CreateDataUtils.addEmptyColumnForData32ToTheLeft(restInput);
            }
            for (int i = 0; i < halfRestColumn; ++i) {
                restInput = CreateDataUtils.addEmptyColumnForData32ToTheRight(restInput);
            }
            result = CreateDataUtils.concat(result, restInput);
        }
        return result;
    }

    private static byte[] processBytesCentered8(byte[] input) {
        byte[] result = input;
        int restColumn = 8 - input.length;
        if (restColumn > 0) {
            int halfNumber = restColumn / 2;
            int halfRestNumber = restColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData8ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(90, result, 8);
        int newRestColumn = 8 - (result = CreateDataUtils.deleteEmptyColumnFor8(result)).length;
        if (newRestColumn > 0) {
            int halfNumber = newRestColumn / 2;
            int halfRestNumber = newRestColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData8ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData8ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(270, result, 8);
        result = CreateDataUtils.deleteEmptyColumnFor8(result);
        return result;
    }

    private static byte[] processBytesCentered(byte[] input) {
        byte[] result = input;
        int restColumn = 16 - input.length / 2;
        if (restColumn > 0) {
            int halfNumber = restColumn / 2;
            int halfRestNumber = restColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(90, result);
        int newRestColumn = 16 - (result = CreateDataUtils.deleteEmptyColumnFor16(result)).length / 2;
        if (newRestColumn > 0) {
            int halfNumber = newRestColumn / 2;
            int halfRestNumber = newRestColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(270, result);
        result = CreateDataUtils.deleteEmptyColumnFor16(result);
        return result;
    }

    private static byte[] processBytesCentered12(byte[] input) {
        byte[] result = input;
        int restColumn = 12 - input.length / 2;
        if (restColumn > 0) {
            int halfNumber = restColumn / 2;
            int halfRestNumber = restColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(90, result, 12);
        int newRestColumn = 12 - (result = CreateDataUtils.deleteEmptyColumnFor14(result)).length / 2;
        if (newRestColumn > 0) {
            int halfNumber = newRestColumn / 2;
            int halfRestNumber = newRestColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(270, result, 12);
        result = CreateDataUtils.deleteEmptyColumnFor12(result);
        return result;
    }

    private static byte[] processBytesCentered14(byte[] input) {
        byte[] result = input;
        int restColumn = 14 - input.length / 2;
        if (restColumn > 0) {
            int halfNumber = restColumn / 2;
            int halfRestNumber = restColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(90, result, 14);
        int newRestColumn = 14 - (result = CreateDataUtils.deleteEmptyColumnFor14(result)).length / 2;
        if (newRestColumn > 0) {
            int halfNumber = newRestColumn / 2;
            int halfRestNumber = newRestColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData16ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData16ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(270, result, 14);
        result = CreateDataUtils.deleteEmptyColumnFor14(result);
        return result;
    }

    private static byte[] processBytesCentered20(byte[] input) {
        byte[] result = input;
        int restColumn = 20 - input.length / 3;
        if (restColumn > 0) {
            int halfNumber = restColumn / 2;
            int halfRestNumber = restColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(90, result, 20);
        int newRestColumn = 20 - (result = CreateDataUtils.deleteEmptyColumnFor24(result)).length / 3;
        if (newRestColumn > 0) {
            int halfNumber = newRestColumn / 2;
            int halfRestNumber = newRestColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(270, result, 20);
        result = CreateDataUtils.deleteEmptyColumnFor24(result);
        return result;
    }

    private static byte[] processBytesCentered24(byte[] input) {
        byte[] result = input;
        int restColumn = 24 - input.length / 3;
        if (restColumn > 0) {
            int halfNumber = restColumn / 2;
            int halfRestNumber = restColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(90, result, 24);
        int newRestColumn = 24 - (result = CreateDataUtils.deleteEmptyColumnFor24(result)).length / 3;
        if (newRestColumn > 0) {
            int halfNumber = newRestColumn / 2;
            int halfRestNumber = newRestColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData24ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData24ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(270, result, 24);
        result = CreateDataUtils.deleteEmptyColumnFor24(result);
        return result;
    }

    private static byte[] processBytesCentered32(byte[] input) {
        byte[] result = input;
        int restColumn = 32 - input.length / 4;
        if (restColumn > 0) {
            int halfNumber = restColumn / 2;
            int halfRestNumber = restColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData32ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(90, result, 32);
        int newRestColumn = 32 - (result = CreateDataUtils.deleteEmptyColumnFor32(result)).length / 4;
        if (newRestColumn > 0) {
            int halfNumber = newRestColumn / 2;
            int halfRestNumber = newRestColumn % 2;
            if (halfNumber > 0) {
                int i;
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
                }
                for (i = 0; i < halfNumber; ++i) {
                    result = CreateDataUtils.addEmptyColumnForData32ToTheLeft(result);
                }
            }
            if (halfRestNumber > 0) {
                result = CreateDataUtils.addEmptyColumnForData32ToTheRight(result);
            }
        }
        result = CreateDataUtils.rotate(270, result, 32);
        result = CreateDataUtils.deleteEmptyColumnFor32(result);
        return result;
    }

    private static List<String> byte2hex(byte[] buffer) {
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

    private byte[] checkData3214(byte[] input) {
        byte[] data = input;
        for (int i = 0; i <= input.length - 2; i += 2) {
            byte tempValue = (byte)((1 & data[i]) << 7);
            data[i] = (byte)((data[i] & 0xFF) >>> 1);
            data[i + 1] = (byte)((data[i + 1] & 0xFF) >>> 1);
            data[i + 1] = (byte)(data[i + 1] | tempValue);
        }
        return data;
    }

    private boolean copyFontLibFileToCache(String fileName) {
        File file = new File(this.mContext.getCacheDir(), fileName);
        if (file.exists()) {
            return true;
        }
        SdkLog.i(TAG, "readFont>>>font lib not exists in cache, copy!" + fileName);
        try {
            int bytesRead;
            InputStream inputStream = this.mContext.getResources().getAssets().open(fileName);
            File outputFile = new File(this.mContext.getCacheDir(), fileName);
            FileOutputStream outputStream = new FileOutputStream(outputFile);
            byte[] buffer = new byte[1024];
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                ((OutputStream)outputStream).write(buffer, 0, bytesRead);
            }
            ((OutputStream)outputStream).close();
            inputStream.close();
            return true;
        }
        catch (Exception e) {
            SdkLog.i(TAG, "copyFontLibFileToCache>>>" + e.getMessage());
            return false;
        }
    }

    private byte[] readFontData(char char_num, int fontSize) {
        int temp = fontSize % 8;
        int rest = temp > 0 ? 1 : 0;
        int fontByteSize = (fontSize / 8 + rest) * fontSize;
        SdkLog.i(TAG, "readFontData>>>fontByteSize>>>" + fontByteSize);
        byte[] data = new byte[fontByteSize];
        if (this.mFontLibFileStream == null) {
            return data;
        }
        try {
            this.mFontLibFileStream.seek(char_num * fontByteSize);
            this.mFontLibFileStream.read(data, 0, fontByteSize);
        }
        catch (Exception e) {
            SdkLog.i(TAG, "readFontData>>>" + e.getMessage());
        }
        return data;
    }

    private void startReadFontData(int fontSize, boolean isBold) {
        String fileName = this.getFontLibName(fontSize, isBold);
        if (fileName != null) {
            try {
                File file = new File(this.mContext.getCacheDir(), fileName);
                if (!file.exists()) {
                    if (this.copyFontLibFileToCache(fileName)) {
                        file = new File(this.mContext.getCacheDir(), fileName);
                    } else {
                        return;
                    }
                }
                this.mFontLibFileStream = new RandomAccessFile(file, "r");
            }
            catch (Exception e) {
                SdkLog.i(TAG, "startReadFontData>>>" + e.getMessage());
            }
        }
    }

    public void release() {
        if (this.mFontLibFileStream != null) {
            try {
                this.mFontLibFileStream.close();
            }
            catch (IOException e) {
                SdkLog.i(TAG, "release>>>" + e.getMessage());
            }
            this.mFontLibFileStream = null;
        }
    }

    private String getFontLibName(int fontSize, boolean isBold) {
        String fileName = null;
        if (fontSize == 24) {
            fileName = isBold ? UNICODE32_24_BOLD : UNICODE32_24;
        } else if (fontSize == 20) {
            fileName = isBold ? UNICODE_20_BOLD : UNICODE_20;
        } else if (fontSize == 16) {
            fileName = isBold ? UNICODE32_16_BOLD : UNICODE32_16;
        } else if (fontSize == 14) {
            fileName = isBold ? UNICODE32_14_BOLD : UNICODE32_14;
        } else if (fontSize == 32) {
            fileName = isBold ? UNICODE32_32_BOLD : UNICODE32_32;
        } else if (fontSize == 12) {
            fileName = UNICODE12;
        } else if (fontSize == 8) {
            fileName = isBold ? UNICODE8_BOLD : UNICODE8;
        }
        return fileName;
    }

    public List<String> getFontByteDataCoolleduxForEmoji(Jotus.CoolleduxTextContentProgramContent textContent) {
        int textType;
        ArrayList<String> resultData = new ArrayList<String>();
        int allTextWidth = 0;
        ArrayList<String> allTextData = new ArrayList<String>();
        int width = textContent.showWidth;
        int showRow = textContent.showHeight;
        int textSpacing = textContent.textSpacing;
        List<BaseUtils.TextEmojiItem> textEmojis = textContent.textEmojiItems.textEmojiItems;
        int mode = textContent.mode;
        boolean notLeftRightMode = mode == 1 || mode == 4 || mode == 5 || mode == 6 || mode == 7 || mode == 8 || mode == 9 || mode == 10 || mode == 11 || mode == 12 || mode == 13;
        int textSize = textContent.textSize;
        byte[] data = new byte[]{};
        ArrayList<byte[]> staticDatas = new ArrayList<byte[]>();
        ArrayList<UXDataItem> listUXDataItem = new ArrayList<UXDataItem>();
        for (BaseUtils.TextEmojiItem item : textEmojis) {
            if (!item.isText) continue;
            this.startReadFontData(item.textSize, item.isBold);
            break;
        }
        for (int i = 0; i < textEmojis.size(); ++i) {
            List<BaseUtils.DrawItem> drawItems;
            List<Object> imageData;
            byte[] temp;
            BaseUtils.TextEmojiItem textEmoji;
            block138: {
                block136: {
                    block152: {
                        block150: {
                            block151: {
                                block147: {
                                    block149: {
                                        block148: {
                                            block143: {
                                                block146: {
                                                    block145: {
                                                        block144: {
                                                            block137: {
                                                                block142: {
                                                                    block141: {
                                                                        block140: {
                                                                            block139: {
                                                                                textEmoji = textEmojis.get(i);
                                                                                temp = null;
                                                                                imageData = new ArrayList();
                                                                                drawItems = new ArrayList<BaseUtils.DrawItem>();
                                                                                textType = 0;
                                                                                if (!textEmoji.isText) break block136;
                                                                                textType = 0;
                                                                                temp = this.readFontData(textEmoji.text.charAt(0), textEmoji.textSize);
                                                                                if (showRow != 32) break block137;
                                                                                if (textEmoji.textSize == 32) break block138;
                                                                                if (textEmoji.textSize != 24) break block139;
                                                                                temp = CreateDataUtils.transfer24FontTo32(temp);
                                                                                break block138;
                                                                            }
                                                                            if (textEmoji.textSize != 20) break block140;
                                                                            temp = CreateDataUtils.transfer20FontTo32(temp);
                                                                            break block138;
                                                                        }
                                                                        if (textEmoji.textSize != 16) break block141;
                                                                        temp = CreateDataUtils.transfer16FontTo32(temp);
                                                                        break block138;
                                                                    }
                                                                    if (textEmoji.textSize != 14) break block142;
                                                                    temp = CreateDataUtils.transfer14FontTo32(temp);
                                                                    break block138;
                                                                }
                                                                if (textEmoji.textSize != 12) break block138;
                                                                temp = CreateDataUtils.transfer12FontTo32(temp);
                                                                break block138;
                                                            }
                                                            if (showRow != 24) break block143;
                                                            if (textEmoji.textSize == 24) break block138;
                                                            if (textEmoji.textSize != 20) break block144;
                                                            temp = CreateDataUtils.transfer20FontTo24(temp);
                                                            break block138;
                                                        }
                                                        if (textEmoji.textSize != 16) break block145;
                                                        temp = CreateDataUtils.transfer16FontTo24(temp);
                                                        break block138;
                                                    }
                                                    if (textEmoji.textSize != 14) break block146;
                                                    temp = CreateDataUtils.transfer14FontTo24(temp);
                                                    break block138;
                                                }
                                                if (textEmoji.textSize != 12) break block138;
                                                temp = CreateDataUtils.transfer12FontTo24(temp);
                                                break block138;
                                            }
                                            if (showRow != 20) break block147;
                                            if (textEmoji.textSize == 20) break block138;
                                            if (textEmoji.textSize != 16) break block148;
                                            temp = CreateDataUtils.transfer16FontTo20(temp);
                                            break block138;
                                        }
                                        if (textEmoji.textSize != 14) break block149;
                                        temp = CreateDataUtils.transfer14FontTo20(temp);
                                        break block138;
                                    }
                                    if (textEmoji.textSize != 12) break block138;
                                    temp = CreateDataUtils.transfer12FontTo20(temp);
                                    break block138;
                                }
                                if (showRow != 16) break block150;
                                if (textEmoji.textSize == 16) break block138;
                                if (textEmoji.textSize != 14) break block151;
                                temp = CreateDataUtils.transfer14FontTo16(temp);
                                break block138;
                            }
                            if (textEmoji.textSize != 12) break block138;
                            temp = CreateDataUtils.transfer12FontTo16(temp);
                            break block138;
                        }
                        if (showRow != 14) break block152;
                        if (textEmoji.textSize != 14 && textEmoji.textSize == 12) {
                            temp = CreateDataUtils.transfer12FontTo14(temp);
                        }
                        break block138;
                    }
                    if (!(showRow == 12 ? textEmoji.textSize == 12 : showRow == 8 && textEmoji.textSize == 8)) break block138;
                    break block138;
                }
                textType = 1;
                List<Object> emojiData = new ArrayList();
                ArrayList<String> hexStrings = new ArrayList<String>();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                Bitmap bitmap = BitmapFactory.decodeResource((Resources)this.mContext.getResources(), (int)textEmoji.imageId, (BitmapFactory.Options)options);
                if (bitmap.getWidth() == showRow && bitmap.getHeight() == showRow) {
                    drawItems = ImageUtils.getDrawItemsFromBitmap(bitmap);
                    emojiData = ImageUtils.getImageData(drawItems, showRow, showRow);
                    imageData = SendDataUtils.getDrawListDataFColor(drawItems, showRow, showRow);
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                } else {
                    Bitmap resultBitmapTemp = ImageUtils.resizeBitmapWithAspectRatio(bitmap, showRow, showRow);
                    Bitmap bitmap2 = ImageUtils.getScaledBitmapWithColumnRow(resultBitmapTemp, showRow, showRow);
                    drawItems = ImageUtils.getDrawItemsFromBitmap(bitmap2);
                    emojiData = ImageUtils.getImageData(drawItems, showRow, showRow);
                    imageData = SendDataUtils.getDrawListDataFColor(drawItems, showRow, showRow);
                    if (resultBitmapTemp != null && !resultBitmapTemp.isRecycled()) {
                        resultBitmapTemp.recycle();
                    }
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                }
                for (String string : emojiData) {
                    hexStrings.add(string);
                }
                for (String string : hexStrings) {
                    byte[] tempData = HexUtil.hexStringToBytes(string);
                    if (null == temp) {
                        temp = tempData;
                        continue;
                    }
                    temp = CreateDataUtils.concat(temp, tempData);
                }
            }
            temp = CreateDataUtils.rotate(textEmoji.rotate, temp, showRow);
            if (textType == 1) {
                List<BaseUtils.DrawItem> tempDrawItems = CreateDataUtils.rotate(textEmoji.rotate, drawItems, showRow);
                imageData = SendDataUtils.getDrawListDataColorAndDeleteEmptyColumn(tempDrawItems, showRow, showRow);
            }
            if (showRow == 8) {
                temp = CreateDataUtils.deleteEmptyColumnFor8(temp);
            } else if (showRow == 12) {
                temp = CreateDataUtils.deleteEmptyColumnFor12(temp);
            } else if (showRow == 14) {
                temp = CreateDataUtils.deleteEmptyColumnFor14(temp);
            } else if (showRow == 16) {
                temp = CreateDataUtils.deleteEmptyColumnFor16(temp);
            } else if (showRow == 20) {
                temp = CreateDataUtils.deleteEmptyColumnFor24(temp);
            } else if (showRow == 24) {
                temp = CreateDataUtils.deleteEmptyColumnFor24(temp);
            } else if (showRow == 32) {
                temp = CreateDataUtils.deleteEmptyColumnFor32(temp);
            }
            if (textType == 0 && (textEmoji.rotate == 90 || textEmoji.rotate == 270)) {
                if (showRow == 8) {
                    temp = CreateDataUtils.processBytesCentered8(temp);
                } else if (showRow == 12) {
                    temp = CreateDataUtils.processBytesCentered12(temp);
                } else if (showRow == 14) {
                    temp = CreateDataUtils.processBytesCentered14(temp);
                } else if (showRow == 16) {
                    temp = CreateDataUtils.processBytesCentered(temp);
                } else if (showRow == 20) {
                    temp = CreateDataUtils.processBytesCentered20(temp);
                } else if (showRow == 24) {
                    temp = CreateDataUtils.processBytesCentered24(temp);
                } else if (showRow == 32) {
                    temp = CreateDataUtils.processBytesCentered32(temp);
                }
            }
            if (notLeftRightMode) {
                staticDatas.add(temp);
                UXDataItem uxDataItem = new UXDataItem();
                uxDataItem.textType = textType;
                uxDataItem.textData = temp;
                if (textType == 1) {
                    uxDataItem.imageData = imageData;
                }
                listUXDataItem.add(uxDataItem);
                if (showRow == 8) {
                    data = CreateDataUtils.checkSegment8(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 12) {
                    data = CreateDataUtils.checkSegment12(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 14) {
                    data = CreateDataUtils.checkSegment14(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 16) {
                    data = CreateDataUtils.checkSegment16(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 20) {
                    data = CreateDataUtils.checkSegment24(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 24) {
                    data = CreateDataUtils.checkSegment24(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow != 32) continue;
                data = CreateDataUtils.checkSegment32(data, temp, width, textSpacing);
                continue;
            }
            if (i < textEmojis.size() - 1) {
                if (showRow == 8) {
                    temp = CreateDataUtils.addEmptyColumnForData8ToTheRight(temp, textSpacing);
                } else if (showRow == 12) {
                    temp = CreateDataUtils.addEmptyColumnForData16ToTheRight(temp, textSpacing);
                } else if (showRow == 14) {
                    temp = CreateDataUtils.addEmptyColumnForData16ToTheRight(temp, textSpacing);
                } else if (showRow == 16) {
                    temp = CreateDataUtils.addEmptyColumnForData16ToTheRight(temp, textSpacing);
                } else if (showRow == 20) {
                    temp = CreateDataUtils.addEmptyColumnForData24ToTheRight(temp, textSpacing);
                } else if (showRow == 24) {
                    temp = CreateDataUtils.addEmptyColumnForData24ToTheRight(temp, textSpacing);
                } else if (showRow == 32) {
                    temp = CreateDataUtils.addEmptyColumnForData32ToTheRight(temp, textSpacing);
                }
                if (textType != 0) {
                    imageData = CreateDataUtils.addEmptyColumnForImageDataToTheRight(imageData, showRow, textSpacing);
                }
            }
            if (showRow == 32) {
                allTextWidth += temp.length / 4;
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 4));
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                if (textType == 0) {
                    allTextData.addAll(CreateDataUtils.byte2hex(temp));
                    continue;
                }
                allTextData.addAll(imageData);
                continue;
            }
            if (showRow == 24) {
                allTextWidth += temp.length / 3;
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 3));
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                if (textType == 0) {
                    allTextData.addAll(CreateDataUtils.byte2hex(temp));
                    continue;
                }
                allTextData.addAll(imageData);
                continue;
            }
            if (showRow == 20) {
                allTextWidth += temp.length / 3;
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 3));
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                if (textType == 0) {
                    allTextData.addAll(CreateDataUtils.byte2hex(temp));
                    continue;
                }
                allTextData.addAll(imageData);
                continue;
            }
            if (showRow == 16) {
                allTextWidth += temp.length / 2;
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 2));
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                if (textType == 0) {
                    allTextData.addAll(CreateDataUtils.byte2hex(temp));
                    continue;
                }
                allTextData.addAll(imageData);
                continue;
            }
            if (showRow == 14) {
                allTextWidth += temp.length / 2;
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 2));
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                if (textType == 0) {
                    allTextData.addAll(CreateDataUtils.byte2hex(temp));
                    continue;
                }
                allTextData.addAll(imageData);
                continue;
            }
            if (showRow == 12) {
                allTextWidth += temp.length / 2;
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 2));
                allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                if (textType == 0) {
                    allTextData.addAll(CreateDataUtils.byte2hex(temp));
                    continue;
                }
                allTextData.addAll(imageData);
                continue;
            }
            if (showRow != 8) continue;
            allTextWidth += temp.length;
            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length));
            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
            if (textType == 0) {
                allTextData.addAll(CreateDataUtils.byte2hex(temp));
                continue;
            }
            allTextData.addAll(imageData);
        }
        if (notLeftRightMode) {
            byte[] staticDataTemp;
            List<String> imageData;
            byte[] textData;
            UXDataItem uxDataItem;
            String text;
            BaseUtils.TextEmojiItem textEmoji;
            int lastStartIndex;
            if (showRow == 32) {
                data = CreateDataUtils.getCenteredDataBytes(data, 32, width);
            } else if (showRow == 24) {
                data = CreateDataUtils.getCenteredDataBytes(data, 24, width);
            } else if (showRow == 20) {
                data = CreateDataUtils.getCenteredDataBytes(data, 20, width);
            } else if (showRow == 16) {
                data = CreateDataUtils.getCenteredDataBytes(data, 16, width);
            } else if (showRow == 14) {
                data = CreateDataUtils.getCenteredDataBytes(data, 14, width);
            } else if (showRow == 12) {
                data = CreateDataUtils.getCenteredDataBytes(data, 12, width);
            } else if (showRow == 8) {
                data = CreateDataUtils.getCenteredDataBytes(data, 8, width);
            }
            if (showRow == 32) {
                lastStartIndex = 0;
                block4: for (int i = 0; i < textEmojis.size(); ++i) {
                    int startIndex;
                    textEmoji = textEmojis.get(i);
                    text = textEmoji.text;
                    uxDataItem = (UXDataItem)listUXDataItem.get(i);
                    textType = uxDataItem.textType;
                    textData = uxDataItem.textData;
                    imageData = uxDataItem.imageData;
                    if (" ".equalsIgnoreCase(text) || TextUtils.isEmpty((CharSequence)text)) {
                        allTextWidth += 0;
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(0));
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(uxDataItem.textType));
                        continue;
                    }
                    staticDataTemp = (byte[])staticDatas.get(i);
                    int tempLength = staticDataTemp.length;
                    for (int j = startIndex = lastStartIndex; j <= data.length - 4; j += 4) {
                        boolean isTheSame = true;
                        for (int m = 0; m <= staticDataTemp.length - 4; m += 4) {
                            if (staticDataTemp[m + 0] == data[j + m + 0] && staticDataTemp[m + 1] == data[j + m + 1] && staticDataTemp[m + 2] == data[j + m + 2] && staticDataTemp[m + 3] == data[j + m + 3]) continue;
                            isTheSame = false;
                            break;
                        }
                        if (!isTheSame) continue;
                        int emptyColumn = (j - lastStartIndex) / 4;
                        if (textType == 0) {
                            textData = CreateDataUtils.addEmptyColumnForData32ToTheLeft(textData, emptyColumn);
                        } else if (textType == 1) {
                            imageData = CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, emptyColumn);
                        }
                        lastStartIndex = j + tempLength;
                        tempLength = emptyColumn * 4 + tempLength;
                        for (int n = lastStartIndex; n <= data.length - 4 && data[n + 0] == 0 && data[n + 1] == 0 && data[n + 2] == 0 && data[n + 3] == 0; n += 4) {
                            tempLength += 4;
                            lastStartIndex += 4;
                            if (textType == 0) {
                                textData = CreateDataUtils.addEmptyColumnForData32ToTheRight(textData, 1);
                                continue;
                            }
                            if (textType != 1) continue;
                            imageData = CreateDataUtils.addEmptyColumnForImageDataToTheRight(imageData, showRow, 1);
                        }
                        if (textType == 0) {
                            allTextWidth += tempLength / 4;
                            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 4));
                            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                            allTextData.addAll(CreateDataUtils.byte2hex(textData));
                            continue block4;
                        }
                        if (textType != 1) continue block4;
                        allTextWidth += tempLength / 4;
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 4));
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                        allTextData.addAll(imageData);
                        continue block4;
                    }
                }
            } else if (showRow == 24 || showRow == 20) {
                lastStartIndex = 0;
                block8: for (int i = 0; i < textEmojis.size(); ++i) {
                    int startIndex;
                    textEmoji = textEmojis.get(i);
                    text = textEmoji.text;
                    uxDataItem = (UXDataItem)listUXDataItem.get(i);
                    textType = uxDataItem.textType;
                    textData = uxDataItem.textData;
                    imageData = uxDataItem.imageData;
                    if (" ".equalsIgnoreCase(text) || TextUtils.isEmpty((CharSequence)text)) {
                        allTextWidth += 0;
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(0));
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(uxDataItem.textType));
                        continue;
                    }
                    staticDataTemp = (byte[])staticDatas.get(i);
                    int tempLength = staticDataTemp.length;
                    for (int j = startIndex = lastStartIndex; j <= data.length - 3; j += 3) {
                        boolean isTheSame = true;
                        for (int m = 0; m <= staticDataTemp.length - 3; m += 3) {
                            if (staticDataTemp[m + 0] == data[j + m + 0] && staticDataTemp[m + 1] == data[j + m + 1] && staticDataTemp[m + 2] == data[j + m + 2]) continue;
                            isTheSame = false;
                            break;
                        }
                        if (!isTheSame) continue;
                        int emptyColumn = (j - lastStartIndex) / 3;
                        if (textType == 0) {
                            textData = CreateDataUtils.addEmptyColumnForData24ToTheLeft(textData, emptyColumn);
                        } else if (textType == 1) {
                            imageData = CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, emptyColumn);
                        }
                        lastStartIndex = j + tempLength;
                        tempLength = emptyColumn * 3 + tempLength;
                        for (int n = lastStartIndex; n <= data.length - 3 && data[n + 0] == 0 && data[n + 1] == 0 && data[n + 2] == 0; n += 3) {
                            tempLength += 3;
                            lastStartIndex += 3;
                            if (textType == 0) {
                                textData = CreateDataUtils.addEmptyColumnForData24ToTheRight(textData, 1);
                                continue;
                            }
                            if (textType != 1) continue;
                            imageData = CreateDataUtils.addEmptyColumnForImageDataToTheRight(imageData, showRow, 1);
                        }
                        if (textType == 0) {
                            allTextWidth += tempLength / 3;
                            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 3));
                            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                            allTextData.addAll(CreateDataUtils.byte2hex(textData));
                            continue block8;
                        }
                        if (textType != 1) continue block8;
                        allTextWidth += tempLength / 3;
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 3));
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                        allTextData.addAll(imageData);
                        continue block8;
                    }
                }
            } else if (showRow == 8) {
                lastStartIndex = 0;
                block12: for (int i = 0; i < textEmojis.size(); ++i) {
                    int startIndex;
                    textEmoji = textEmojis.get(i);
                    text = textEmoji.text;
                    uxDataItem = (UXDataItem)listUXDataItem.get(i);
                    textType = uxDataItem.textType;
                    textData = uxDataItem.textData;
                    imageData = uxDataItem.imageData;
                    if (" ".equalsIgnoreCase(text) || TextUtils.isEmpty((CharSequence)text)) {
                        allTextWidth += 0;
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(0));
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(uxDataItem.textType));
                        continue;
                    }
                    staticDataTemp = (byte[])staticDatas.get(i);
                    int tempLength = staticDataTemp.length;
                    for (int j = startIndex = lastStartIndex; j <= data.length - 1; ++j) {
                        boolean isTheSame = true;
                        for (int m = 0; m <= staticDataTemp.length - 1; ++m) {
                            if (staticDataTemp[m + 0] == data[j + m + 0]) continue;
                            isTheSame = false;
                            break;
                        }
                        if (!isTheSame) continue;
                        int emptyColumn = (j - lastStartIndex) / 1;
                        if (textType == 0) {
                            textData = CreateDataUtils.addEmptyColumnForData8ToTheLeft(textData, emptyColumn);
                        } else if (textType == 1) {
                            imageData = CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, emptyColumn);
                        }
                        lastStartIndex = j + tempLength;
                        tempLength = emptyColumn * 1 + tempLength;
                        for (int n = lastStartIndex; n <= data.length - 1 && data[n + 0] == 0; ++n) {
                            ++tempLength;
                            ++lastStartIndex;
                            if (textType == 0) {
                                textData = CreateDataUtils.addEmptyColumnForData8ToTheRight(textData, 1);
                                continue;
                            }
                            if (textType != 1) continue;
                            imageData = CreateDataUtils.addEmptyColumnForImageDataToTheRight(imageData, showRow, 1);
                        }
                        if (textType == 0) {
                            allTextWidth += tempLength / 1;
                            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 1));
                            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                            allTextData.addAll(CreateDataUtils.byte2hex(textData));
                            continue block12;
                        }
                        if (textType != 1) continue block12;
                        allTextWidth += tempLength / 1;
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 1));
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                        allTextData.addAll(imageData);
                        continue block12;
                    }
                }
            } else if (showRow == 16 || showRow == 14 || showRow == 12) {
                lastStartIndex = 0;
                block16: for (int i = 0; i < textEmojis.size(); ++i) {
                    textEmoji = textEmojis.get(i);
                    text = textEmoji.text;
                    uxDataItem = (UXDataItem)listUXDataItem.get(i);
                    textType = uxDataItem.textType;
                    textData = uxDataItem.textData;
                    imageData = uxDataItem.imageData;
                    if (" ".equalsIgnoreCase(text) || TextUtils.isEmpty((CharSequence)text)) {
                        allTextWidth += 0;
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(0));
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(uxDataItem.textType));
                        continue;
                    }
                    staticDataTemp = (byte[])staticDatas.get(i);
                    int tempLength = staticDataTemp.length;
                    for (int j = lastStartIndex; j <= data.length - 2; j += 2) {
                        boolean bl = true;
                        for (int m = 0; m <= staticDataTemp.length - 2; m += 2) {
                            if (staticDataTemp[m + 0] == data[j + m + 0] && staticDataTemp[m + 1] == data[j + m + 1]) continue;
                            bl = false;
                            break;
                        }
                        if (!bl) continue;
                        int emptyColumn = (j - lastStartIndex) / 2;
                        if (textType == 0) {
                            textData = CreateDataUtils.addEmptyColumnForData16ToTheLeft(textData, emptyColumn);
                        } else if (textType == 1) {
                            imageData = CreateDataUtils.addEmptyColumnForImageDataToTheLeft(imageData, showRow, emptyColumn);
                        }
                        lastStartIndex = j + tempLength;
                        tempLength = emptyColumn * 2 + tempLength;
                        for (int n = lastStartIndex; n <= data.length - 2 && data[n + 0] == 0 && data[n + 1] == 0; n += 2) {
                            tempLength += 2;
                            lastStartIndex += 2;
                            if (textType == 0) {
                                textData = CreateDataUtils.addEmptyColumnForData16ToTheRight(textData, 1);
                                continue;
                            }
                            if (textType != 1) continue;
                            imageData = CreateDataUtils.addEmptyColumnForImageDataToTheRight(imageData, showRow, 1);
                        }
                        if (textType == 0) {
                            allTextWidth += tempLength / 2;
                            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 2));
                            allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                            allTextData.addAll(CreateDataUtils.byte2hex(textData));
                            continue block16;
                        }
                        if (textType != 1) continue block16;
                        allTextWidth += tempLength / 2;
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 2));
                        allTextData.addAll(SendDataUtils.getHexListStringForWithOneByte(textType));
                        allTextData.addAll(imageData);
                        continue block16;
                    }
                }
            }
        }
        resultData.addAll(SendDataUtils.getHexListStringForIntWithTwoByte(textEmojis.size()));
        resultData.addAll(SendDataUtils.getHexListStringForIntWithFourByte(allTextWidth));
        resultData.addAll(allTextData);
        this.release();
        return resultData;
    }

    /*
     * WARNING - void declaration
     */
    public BaseUtils.TextColorData getFontByteCustomColorDataCoolleduxForEmoji(Jotus.CoolleduxTextCustomColorProgramContent textCustomColorProgramContent) {
        int width = textCustomColorProgramContent.showWidth;
        int showRow = textCustomColorProgramContent.showHeight;
        int textSpacing = textCustomColorProgramContent.textSpacing;
        List<BaseUtils.TextEmojiItem> textEmojis = textCustomColorProgramContent.textEmojiItems.textEmojiItems;
        BaseUtils.TextColorData textByteData = new BaseUtils.TextColorData();
        int textSize = textCustomColorProgramContent.textSize;
        int mode = textCustomColorProgramContent.mode;
        boolean notLeftRightMode = mode == 1 || mode == 4 || mode == 5 || mode == 6 || mode == 7 || mode == 8 || mode == 9 || mode == 10 || mode == 11 || mode == 12 || mode == 13;
        byte[] data = new byte[]{};
        ArrayList<byte[]> staticDatas = new ArrayList<byte[]>();
        for (BaseUtils.TextEmojiItem item : textEmojis) {
            if (!item.isText) continue;
            this.startReadFontData(item.textSize, item.isBold);
            break;
        }
        for (int i = 0; i < textEmojis.size(); ++i) {
            boolean textType;
            byte[] temp;
            BaseUtils.TextEmojiItem textEmoji;
            block108: {
                block106: {
                    block122: {
                        block120: {
                            block121: {
                                block117: {
                                    block119: {
                                        block118: {
                                            block113: {
                                                block116: {
                                                    block115: {
                                                        block114: {
                                                            block107: {
                                                                block112: {
                                                                    block111: {
                                                                        block110: {
                                                                            block109: {
                                                                                textEmoji = textEmojis.get(i);
                                                                                temp = null;
                                                                                textType = false;
                                                                                if (!textEmoji.isText) break block106;
                                                                                textType = false;
                                                                                temp = this.readFontData(textEmoji.text.charAt(0), textEmoji.textSize);
                                                                                if (showRow != 32) break block107;
                                                                                if (textEmoji.textSize == 32) break block108;
                                                                                if (textEmoji.textSize != 24) break block109;
                                                                                temp = CreateDataUtils.transfer24FontTo32(temp);
                                                                                break block108;
                                                                            }
                                                                            if (textEmoji.textSize != 20) break block110;
                                                                            temp = CreateDataUtils.transfer20FontTo32(temp);
                                                                            break block108;
                                                                        }
                                                                        if (textEmoji.textSize != 16) break block111;
                                                                        temp = CreateDataUtils.transfer16FontTo32(temp);
                                                                        break block108;
                                                                    }
                                                                    if (textEmoji.textSize != 14) break block112;
                                                                    temp = CreateDataUtils.transfer14FontTo32(temp);
                                                                    break block108;
                                                                }
                                                                if (textEmoji.textSize != 12) break block108;
                                                                temp = CreateDataUtils.transfer12FontTo32(temp);
                                                                break block108;
                                                            }
                                                            if (showRow != 24) break block113;
                                                            if (textEmoji.textSize == 24) break block108;
                                                            if (textEmoji.textSize != 20) break block114;
                                                            temp = CreateDataUtils.transfer20FontTo24(temp);
                                                            break block108;
                                                        }
                                                        if (textEmoji.textSize != 16) break block115;
                                                        temp = CreateDataUtils.transfer16FontTo24(temp);
                                                        break block108;
                                                    }
                                                    if (textEmoji.textSize != 14) break block116;
                                                    temp = CreateDataUtils.transfer14FontTo24(temp);
                                                    break block108;
                                                }
                                                if (textEmoji.textSize != 12) break block108;
                                                temp = CreateDataUtils.transfer12FontTo24(temp);
                                                break block108;
                                            }
                                            if (showRow != 20) break block117;
                                            if (textEmoji.textSize == 20) break block108;
                                            if (textEmoji.textSize != 16) break block118;
                                            temp = CreateDataUtils.transfer16FontTo20(temp);
                                            break block108;
                                        }
                                        if (textEmoji.textSize != 14) break block119;
                                        temp = CreateDataUtils.transfer14FontTo20(temp);
                                        break block108;
                                    }
                                    if (textEmoji.textSize != 12) break block108;
                                    temp = CreateDataUtils.transfer12FontTo20(temp);
                                    break block108;
                                }
                                if (showRow != 16) break block120;
                                if (textEmoji.textSize == 16) break block108;
                                if (textEmoji.textSize != 14) break block121;
                                temp = CreateDataUtils.transfer14FontTo16(temp);
                                break block108;
                            }
                            if (textEmoji.textSize != 12) break block108;
                            temp = CreateDataUtils.transfer12FontTo16(temp);
                            break block108;
                        }
                        if (showRow != 14) break block122;
                        if (textEmoji.textSize != 14 && textEmoji.textSize == 12) {
                            temp = CreateDataUtils.transfer12FontTo14(temp);
                        }
                        break block108;
                    }
                    if (!(showRow == 12 ? textEmoji.textSize == 12 : showRow == 8 && textEmoji.textSize == 8)) break block108;
                    break block108;
                }
                textType = true;
                List<Object> emojiData = new ArrayList();
                ArrayList<String> hexStrings = new ArrayList<String>();
                ArrayList<BaseUtils.DrawItem> drawItems = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                Bitmap bitmap = BitmapFactory.decodeResource((Resources)this.mContext.getResources(), (int)textEmoji.imageId, (BitmapFactory.Options)options);
                if (bitmap.getWidth() == showRow && bitmap.getHeight() == showRow) {
                    drawItems = ImageUtils.getDrawItemsFromBitmap(bitmap);
                    emojiData = ImageUtils.getImageData(drawItems, showRow, showRow);
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                } else {
                    Bitmap resultBitmapTemp = ImageUtils.resizeBitmapWithAspectRatio(bitmap, showRow, showRow);
                    Bitmap bitmap2 = ImageUtils.getScaledBitmapWithColumnRow(resultBitmapTemp, showRow, showRow);
                    drawItems = ImageUtils.getDrawItemsFromBitmap(bitmap2);
                    emojiData = ImageUtils.getImageData(drawItems, showRow, showRow);
                    if (resultBitmapTemp != null && !resultBitmapTemp.isRecycled()) {
                        resultBitmapTemp.recycle();
                    }
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                }
                for (String string : emojiData) {
                    hexStrings.add(string);
                }
                for (String string : hexStrings) {
                    byte[] tempData = HexUtil.hexStringToBytes(string);
                    if (null == temp) {
                        temp = tempData;
                        continue;
                    }
                    temp = CreateDataUtils.concat(temp, tempData);
                }
            }
            temp = CreateDataUtils.rotate(textEmoji.rotate, temp, showRow);
            if (showRow == 32) {
                temp = CreateDataUtils.deleteEmptyColumnFor32(temp);
            } else if (showRow == 24) {
                temp = CreateDataUtils.deleteEmptyColumnFor24(temp);
            } else if (showRow == 20) {
                temp = CreateDataUtils.deleteEmptyColumnFor24(temp);
            } else if (showRow == 16) {
                temp = CreateDataUtils.deleteEmptyColumnFor16(temp);
            } else if (showRow == 14) {
                temp = CreateDataUtils.deleteEmptyColumnFor14(temp);
            } else if (showRow == 12) {
                temp = CreateDataUtils.deleteEmptyColumnFor12(temp);
            } else if (showRow == 8) {
                temp = CreateDataUtils.deleteEmptyColumnFor8(temp);
            }
            if (!(textType || textEmoji.rotate != 90 && textEmoji.rotate != 270)) {
                if (showRow == 32) {
                    temp = CreateDataUtils.processBytesCentered32(temp);
                } else if (showRow == 24) {
                    temp = CreateDataUtils.processBytesCentered24(temp);
                } else if (showRow == 20) {
                    temp = CreateDataUtils.processBytesCentered20(temp);
                } else if (showRow == 16) {
                    temp = CreateDataUtils.processBytesCentered(temp);
                } else if (showRow == 14) {
                    temp = CreateDataUtils.processBytesCentered14(temp);
                } else if (showRow == 12) {
                    temp = CreateDataUtils.processBytesCentered12(temp);
                } else if (showRow == 8) {
                    temp = CreateDataUtils.processBytesCentered8(temp);
                }
            }
            if (notLeftRightMode) {
                staticDatas.add(temp);
                if (showRow == 32) {
                    data = CreateDataUtils.checkSegment32(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 24) {
                    data = CreateDataUtils.checkSegment24(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 20) {
                    data = CreateDataUtils.checkSegment24(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 16) {
                    data = CreateDataUtils.checkSegment16(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 14) {
                    data = CreateDataUtils.checkSegment14(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow == 12) {
                    data = CreateDataUtils.checkSegment12(data, temp, width, textSpacing);
                    continue;
                }
                if (showRow != 8) continue;
                data = CreateDataUtils.checkSegment8(data, temp, width, textSpacing);
                continue;
            }
            if (i < textEmojis.size() - 1) {
                if (showRow == 32) {
                    temp = CreateDataUtils.addEmptyColumnForData32ToTheRight(temp, textSpacing);
                } else if (showRow == 24) {
                    temp = CreateDataUtils.addEmptyColumnForData24ToTheRight(temp, textSpacing);
                } else if (showRow == 20) {
                    temp = CreateDataUtils.addEmptyColumnForData24ToTheRight(temp, textSpacing);
                } else if (showRow == 16) {
                    temp = CreateDataUtils.addEmptyColumnForData16ToTheRight(temp, textSpacing);
                } else if (showRow == 14) {
                    temp = CreateDataUtils.addEmptyColumnForData16ToTheRight(temp, textSpacing);
                } else if (showRow == 12) {
                    temp = CreateDataUtils.addEmptyColumnForData16ToTheRight(temp, textSpacing);
                } else if (showRow == 8) {
                    temp = CreateDataUtils.addEmptyColumnForData8ToTheRight(temp, textSpacing);
                }
            }
            if (showRow == 32) {
                textByteData.allTextWidth += temp.length / 4;
                textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 4));
                textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                continue;
            }
            if (showRow == 24) {
                textByteData.allTextWidth += temp.length / 3;
                textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 3));
                textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                continue;
            }
            if (showRow == 20) {
                textByteData.allTextWidth += temp.length / 3;
                textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 3));
                textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                continue;
            }
            if (showRow == 16) {
                textByteData.allTextWidth += temp.length / 2;
                textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 2));
                textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                continue;
            }
            if (showRow == 14) {
                textByteData.allTextWidth += temp.length / 2;
                textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 2));
                textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                continue;
            }
            if (showRow == 12) {
                textByteData.allTextWidth += temp.length / 2;
                textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length / 2));
                textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                continue;
            }
            if (showRow != 8) continue;
            textByteData.allTextWidth += temp.length;
            textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(temp.length));
            textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
        }
        if (notLeftRightMode) {
            byte[] staticDataTemp;
            BaseUtils.TextEmojiItem textEmoji;
            int lastStartIndex;
            if (showRow == 32) {
                data = CreateDataUtils.getCenteredDataBytes(data, 32, width);
            } else if (showRow == 24) {
                data = CreateDataUtils.getCenteredDataBytes(data, 24, width);
            } else if (showRow == 20) {
                data = CreateDataUtils.getCenteredDataBytes(data, 20, width);
            } else if (showRow == 16) {
                data = CreateDataUtils.getCenteredDataBytes(data, 16, width);
            } else if (showRow == 14) {
                data = CreateDataUtils.getCenteredDataBytes(data, 14, width);
            } else if (showRow == 12) {
                data = CreateDataUtils.getCenteredDataBytes(data, 12, width);
            } else if (showRow == 8) {
                data = CreateDataUtils.getCenteredDataBytes(data, 8, width);
            }
            if (showRow == 32) {
                lastStartIndex = 0;
                block4: for (int i = 0; i < textEmojis.size(); ++i) {
                    int startIndex;
                    textEmoji = textEmojis.get(i);
                    String text = textEmoji.text;
                    if (" ".equalsIgnoreCase(text) || TextUtils.isEmpty((CharSequence)text)) {
                        textByteData.allTextWidth += 0;
                        textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(0));
                        textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                        continue;
                    }
                    staticDataTemp = (byte[])staticDatas.get(i);
                    int tempLength = staticDataTemp.length;
                    for (int j = startIndex = lastStartIndex; j <= data.length - 4; j += 4) {
                        void var22_59;
                        boolean isTheSame = true;
                        for (int m = 0; m <= staticDataTemp.length - 4; m += 4) {
                            if (staticDataTemp[m + 0] == data[j + m + 0] && staticDataTemp[m + 1] == data[j + m + 1] && staticDataTemp[m + 2] == data[j + m + 2] && staticDataTemp[m + 3] == data[j + m + 3]) continue;
                            isTheSame = false;
                            break;
                        }
                        if (!isTheSame) continue;
                        int emptyColumn = (j - lastStartIndex) / 4;
                        lastStartIndex = j + tempLength;
                        tempLength = emptyColumn * 4 + tempLength;
                        int n = lastStartIndex;
                        while (var22_59 <= data.length - 4 && data[var22_59 + false] == 0 && data[var22_59 + true] == 0 && data[var22_59 + 2] == 0 && data[var22_59 + 3] == 0) {
                            tempLength += 4;
                            lastStartIndex += 4;
                            var22_59 += 4;
                        }
                        textByteData.allTextWidth += tempLength / 4;
                        textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 4));
                        textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                        continue block4;
                    }
                }
            } else if (showRow == 24 || showRow == 20) {
                lastStartIndex = 0;
                block8: for (int i = 0; i < textEmojis.size(); ++i) {
                    int startIndex;
                    textEmoji = textEmojis.get(i);
                    String text = textEmoji.text;
                    if (" ".equalsIgnoreCase(text) || TextUtils.isEmpty((CharSequence)text)) {
                        textByteData.allTextWidth += 0;
                        textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(0));
                        textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                        continue;
                    }
                    staticDataTemp = (byte[])staticDatas.get(i);
                    int tempLength = staticDataTemp.length;
                    for (int j = startIndex = lastStartIndex; j <= data.length - 3; j += 3) {
                        void var22_61;
                        boolean isTheSame = true;
                        for (int m = 0; m <= staticDataTemp.length - 3; m += 3) {
                            if (staticDataTemp[m + 0] == data[j + m + 0] && staticDataTemp[m + 1] == data[j + m + 1] && staticDataTemp[m + 2] == data[j + m + 2]) continue;
                            isTheSame = false;
                            break;
                        }
                        if (!isTheSame) continue;
                        int emptyColumn = (j - lastStartIndex) / 3;
                        lastStartIndex = j + tempLength;
                        tempLength = emptyColumn * 3 + tempLength;
                        int n = lastStartIndex;
                        while (var22_61 <= data.length - 3 && data[var22_61 + false] == 0 && data[var22_61 + true] == 0 && data[var22_61 + 2] == 0) {
                            tempLength += 3;
                            lastStartIndex += 3;
                            var22_61 += 3;
                        }
                        textByteData.allTextWidth += tempLength / 3;
                        textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 3));
                        textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                        continue block8;
                    }
                }
            } else if (showRow == 8) {
                lastStartIndex = 0;
                block12: for (int i = 0; i < textEmojis.size(); ++i) {
                    int startIndex;
                    textEmoji = textEmojis.get(i);
                    String text = textEmoji.text;
                    if (" ".equalsIgnoreCase(text) || TextUtils.isEmpty((CharSequence)text)) {
                        textByteData.allTextWidth += 0;
                        textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(0));
                        textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                        continue;
                    }
                    staticDataTemp = (byte[])staticDatas.get(i);
                    int tempLength = staticDataTemp.length;
                    for (int j = startIndex = lastStartIndex; j <= data.length - 1; ++j) {
                        void var22_63;
                        boolean isTheSame = true;
                        for (int m = 0; m <= staticDataTemp.length - 1; ++m) {
                            if (staticDataTemp[m + 0] == data[j + m + 0]) continue;
                            isTheSame = false;
                            break;
                        }
                        if (!isTheSame) continue;
                        int emptyColumn = (j - lastStartIndex) / 1;
                        lastStartIndex = j + tempLength;
                        tempLength = emptyColumn * 1 + tempLength;
                        int n = lastStartIndex;
                        while (var22_63 <= data.length - 1 && data[var22_63 + false] == 0) {
                            ++tempLength;
                            ++lastStartIndex;
                            ++var22_63;
                        }
                        textByteData.allTextWidth += tempLength / 1;
                        textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 1));
                        textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                        continue block12;
                    }
                }
            } else if (showRow == 16 || showRow == 14 || showRow == 12) {
                lastStartIndex = 0;
                block16: for (int i = 0; i < textEmojis.size(); ++i) {
                    textEmoji = textEmojis.get(i);
                    String text = textEmoji.text;
                    if (" ".equalsIgnoreCase(text) || TextUtils.isEmpty((CharSequence)text)) {
                        textByteData.allTextWidth += 0;
                        textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(0));
                        textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                        continue;
                    }
                    staticDataTemp = (byte[])staticDatas.get(i);
                    int tempLength = staticDataTemp.length;
                    for (int j = lastStartIndex; j <= data.length - 2; j += 2) {
                        boolean isTheSame = true;
                        for (int m = 0; m <= staticDataTemp.length - 2; m += 2) {
                            if (staticDataTemp[m + 0] == data[j + m + 0] && staticDataTemp[m + 1] == data[j + m + 1]) continue;
                            isTheSame = false;
                            break;
                        }
                        if (!isTheSame) continue;
                        int emptyColumn = (j - lastStartIndex) / 2;
                        lastStartIndex = j + tempLength;
                        tempLength = emptyColumn * 2 + tempLength;
                        for (int n = lastStartIndex; n <= data.length - 2 && data[n + 0] == 0 && data[n + 1] == 0; n += 2) {
                            tempLength += 2;
                            lastStartIndex += 2;
                        }
                        textByteData.allTextWidth += tempLength / 2;
                        textByteData.allTextWidths.addAll(SendDataUtils.getHexListStringForWithOneByte(tempLength / 2));
                        textByteData.allTextColors.addAll(ColorUtils.getColorDataWithColor(textEmoji.color));
                        continue block16;
                    }
                }
            }
        }
        this.release();
        return textByteData;
    }

    public List<BaseUtils.DrawItem> getPreviewForCoolledUx(List<BaseUtils.TextEmojiItem> textEmojis, int showRow, int textSpacing, int column, int mode) {
        if (showRow == 14) {
            showRow = 16;
        }
        boolean notLeftRightMode = mode == 1 || mode == 4 || mode == 5 || mode == 6 || mode == 7 || mode == 8 || mode == 9 || mode == 10 || mode == 11 || mode == 12 || mode == 13;
        ArrayList<BaseUtils.DrawItem> result = new ArrayList<BaseUtils.DrawItem>();
        for (BaseUtils.TextEmojiItem item : textEmojis) {
            if (!item.isText) continue;
            this.startReadFontData(item.textSize, item.isBold);
            break;
        }
        byte[] data = new byte[]{};
        for (int i = 0; i < textEmojis.size(); ++i) {
            byte[] temp;
            boolean textType;
            ArrayList<BaseUtils.DrawItem> drawItems;
            BaseUtils.TextEmojiItem textEmoji;
            block78: {
                block76: {
                    block92: {
                        block90: {
                            block91: {
                                block87: {
                                    block89: {
                                        block88: {
                                            block83: {
                                                block86: {
                                                    block85: {
                                                        block84: {
                                                            block77: {
                                                                block82: {
                                                                    block81: {
                                                                        block80: {
                                                                            block79: {
                                                                                textEmoji = textEmojis.get(i);
                                                                                drawItems = new ArrayList();
                                                                                textType = false;
                                                                                temp = null;
                                                                                if (!textEmoji.isText) break block76;
                                                                                textType = false;
                                                                                temp = this.readFontData(textEmoji.text.charAt(0), textEmoji.textSize);
                                                                                if (showRow != 32) break block77;
                                                                                if (textEmoji.textSize == 32) break block78;
                                                                                if (textEmoji.textSize != 24) break block79;
                                                                                temp = CreateDataUtils.transfer24FontTo32(temp);
                                                                                break block78;
                                                                            }
                                                                            if (textEmoji.textSize != 20) break block80;
                                                                            temp = CreateDataUtils.transfer20FontTo32(temp);
                                                                            break block78;
                                                                        }
                                                                        if (textEmoji.textSize != 16) break block81;
                                                                        temp = CreateDataUtils.transfer16FontTo32(temp);
                                                                        break block78;
                                                                    }
                                                                    if (textEmoji.textSize != 14) break block82;
                                                                    temp = CreateDataUtils.transfer14FontTo32(temp);
                                                                    break block78;
                                                                }
                                                                if (textEmoji.textSize != 12) break block78;
                                                                temp = CreateDataUtils.transfer12FontTo32(temp);
                                                                break block78;
                                                            }
                                                            if (showRow != 24) break block83;
                                                            if (textEmoji.textSize == 24) break block78;
                                                            if (textEmoji.textSize != 20) break block84;
                                                            temp = CreateDataUtils.transfer20FontTo24(temp);
                                                            break block78;
                                                        }
                                                        if (textEmoji.textSize != 16) break block85;
                                                        temp = CreateDataUtils.transfer16FontTo24(temp);
                                                        break block78;
                                                    }
                                                    if (textEmoji.textSize != 14) break block86;
                                                    temp = CreateDataUtils.transfer14FontTo24(temp);
                                                    break block78;
                                                }
                                                if (textEmoji.textSize != 12) break block78;
                                                temp = CreateDataUtils.transfer12FontTo24(temp);
                                                break block78;
                                            }
                                            if (showRow != 20) break block87;
                                            if (textEmoji.textSize == 20) break block78;
                                            if (textEmoji.textSize != 16) break block88;
                                            temp = CreateDataUtils.transfer16FontTo20(temp);
                                            break block78;
                                        }
                                        if (textEmoji.textSize != 14) break block89;
                                        temp = CreateDataUtils.transfer14FontTo20(temp);
                                        break block78;
                                    }
                                    if (textEmoji.textSize != 12) break block78;
                                    temp = CreateDataUtils.transfer12FontTo20(temp);
                                    break block78;
                                }
                                if (showRow != 16) break block90;
                                if (textEmoji.textSize == 16) break block78;
                                if (textEmoji.textSize != 14) break block91;
                                temp = CreateDataUtils.transfer14FontTo16(temp);
                                break block78;
                            }
                            if (textEmoji.textSize != 12) break block78;
                            temp = CreateDataUtils.transfer12FontTo16(temp);
                            break block78;
                        }
                        if (showRow != 14) break block92;
                        if (textEmoji.textSize != 14 && textEmoji.textSize == 12) {
                            temp = CreateDataUtils.transfer12FontTo14(temp);
                        }
                        break block78;
                    }
                    if (!(showRow == 12 ? textEmoji.textSize == 12 : showRow == 8 && textEmoji.textSize == 8)) break block78;
                    break block78;
                }
                textType = true;
                List<Object> emojiData = new ArrayList();
                ArrayList<String> hexStrings = new ArrayList<String>();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                Bitmap bitmap = BitmapFactory.decodeResource((Resources)this.mContext.getResources(), (int)textEmoji.imageId, (BitmapFactory.Options)options);
                if (bitmap.getWidth() == showRow && bitmap.getHeight() == showRow) {
                    drawItems = ImageUtils.getDrawItemsFromBitmap(bitmap);
                    emojiData = ImageUtils.getImageData(drawItems, showRow, showRow);
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                } else {
                    Bitmap resultBitmapTemp = ImageUtils.resizeBitmapWithAspectRatio(bitmap, showRow, showRow);
                    Bitmap bitmap2 = ImageUtils.getScaledBitmapWithColumnRow(resultBitmapTemp, showRow, showRow);
                    drawItems = ImageUtils.getDrawItemsFromBitmap(bitmap);
                    emojiData = ImageUtils.getImageData(drawItems, showRow, showRow);
                    if (resultBitmapTemp != null && !resultBitmapTemp.isRecycled()) {
                        resultBitmapTemp.recycle();
                    }
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                }
                for (String string : emojiData) {
                    hexStrings.add(string);
                }
                for (String string : hexStrings) {
                    byte[] tempData = HexUtil.hexStringToBytes(string);
                    if (null == temp) {
                        temp = tempData;
                        continue;
                    }
                    temp = CreateDataUtils.concat(temp, tempData);
                }
            }
            temp = CreateDataUtils.rotate(textEmoji.rotate, temp, showRow);
            if (showRow == 32) {
                temp = CreateDataUtils.deleteEmptyColumnFor32(temp);
            } else if (showRow == 24) {
                temp = CreateDataUtils.deleteEmptyColumnFor24(temp);
            } else if (showRow == 20) {
                temp = CreateDataUtils.deleteEmptyColumnFor24(temp);
            } else if (showRow == 16) {
                temp = CreateDataUtils.deleteEmptyColumnFor16(temp);
            } else if (showRow == 14) {
                temp = CreateDataUtils.deleteEmptyColumnFor14(temp);
            } else if (showRow == 12) {
                temp = CreateDataUtils.deleteEmptyColumnFor12(temp);
            } else if (showRow == 8) {
                temp = CreateDataUtils.deleteEmptyColumnFor8(temp);
            }
            List<Object> tempDrawItems = new ArrayList();
            if (!textType) {
                if (textEmoji.rotate == 90 || textEmoji.rotate == 270) {
                    if (showRow == 32) {
                        temp = CreateDataUtils.processBytesCentered32(temp);
                    } else if (showRow == 24) {
                        temp = CreateDataUtils.processBytesCentered24(temp);
                    } else if (showRow == 20) {
                        temp = CreateDataUtils.processBytesCentered20(temp);
                    } else if (showRow == 16) {
                        temp = CreateDataUtils.processBytesCentered(temp);
                    } else if (showRow == 14) {
                        temp = CreateDataUtils.processBytesCentered14(temp);
                    } else if (showRow == 12) {
                        temp = CreateDataUtils.processBytesCentered12(temp);
                    } else if (showRow == 8) {
                        temp = CreateDataUtils.processBytesCentered8(temp);
                    }
                }
                if (showRow == 32) {
                    int newColumn = temp.length / 4;
                    tempDrawItems = this.getDrawItemsByTextByteData(temp, newColumn, showRow, textEmoji.color);
                    tempDrawItems = this.getDrawItemsByRow(tempDrawItems, newColumn, showRow);
                } else if (showRow == 24) {
                    int newColumn = temp.length / 3;
                    tempDrawItems = this.getDrawItemsByTextByteData(temp, newColumn, showRow, textEmoji.color);
                    tempDrawItems = this.getDrawItemsByRow(tempDrawItems, newColumn, showRow);
                } else if (showRow == 20) {
                    int newColumn = temp.length / 3;
                    tempDrawItems = this.getDrawItemsByTextByteData(temp, newColumn, showRow, textEmoji.color);
                    tempDrawItems = this.getDrawItemsByRow(tempDrawItems, newColumn, showRow);
                } else if (showRow == 16) {
                    int newColumn = temp.length / 2;
                    tempDrawItems = this.getDrawItemsByTextByteData(temp, newColumn, showRow, textEmoji.color);
                    tempDrawItems = this.getDrawItemsByRow(tempDrawItems, newColumn, showRow);
                } else if (showRow == 14) {
                    int newColumn = temp.length / 2;
                    tempDrawItems = this.getDrawItemsByTextByteData(temp, newColumn, showRow, textEmoji.color);
                    tempDrawItems = this.getDrawItemsByRow(tempDrawItems, newColumn, showRow);
                } else if (showRow == 12) {
                    int newColumn = temp.length / 2;
                    tempDrawItems = this.getDrawItemsByTextByteData(temp, newColumn, showRow, textEmoji.color);
                    tempDrawItems = this.getDrawItemsByRow(tempDrawItems, newColumn, showRow);
                } else if (showRow == 8) {
                    int newColumn = temp.length / 1;
                    tempDrawItems = this.getDrawItemsByTextByteData(temp, newColumn, showRow, textEmoji.color);
                    tempDrawItems = this.getDrawItemsByRow(tempDrawItems, newColumn, showRow);
                }
            } else {
                List<BaseUtils.DrawItem> rotatedDrawItems = CreateDataUtils.rotate(textEmoji.rotate, drawItems, showRow);
                tempDrawItems = SendDataUtils.deleteEmptyColumnForDrawItems(rotatedDrawItems, showRow, showRow);
            }
            if (notLeftRightMode) {
                if (showRow == 32) {
                    if (!textType) {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux32(data, temp, column, textSpacing);
                    } else {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux32(data, temp, column, textSpacing);
                    }
                    data = CreateDataUtils.concat(data, temp);
                    result.addAll(tempDrawItems);
                    continue;
                }
                if (showRow == 24) {
                    if (!textType) {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux24(data, temp, column, textSpacing);
                    } else {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux24(data, temp, column, textSpacing);
                    }
                    data = CreateDataUtils.concat(data, temp);
                    result.addAll(tempDrawItems);
                    continue;
                }
                if (showRow == 20) {
                    if (!textType) {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux24(data, temp, column, textSpacing);
                    } else {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux24(data, temp, column, textSpacing);
                    }
                    data = CreateDataUtils.concat(data, temp);
                    result.addAll(tempDrawItems);
                    continue;
                }
                if (showRow == 16) {
                    if (!textType) {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux16(data, temp, column, textSpacing);
                    } else {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux16(data, temp, column, textSpacing);
                    }
                    data = CreateDataUtils.concat(data, temp);
                    result.addAll(tempDrawItems);
                    continue;
                }
                if (showRow == 14) {
                    if (!textType) {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux14(data, temp, column, textSpacing);
                    } else {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux14(data, temp, column, textSpacing);
                    }
                    data = CreateDataUtils.concat(data, temp);
                    result.addAll(tempDrawItems);
                    continue;
                }
                if (showRow == 12) {
                    if (!textType) {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux12(data, temp, column, textSpacing);
                    } else {
                        tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                        temp = CreateDataUtils.addStaticDataForCoolledux12(data, temp, column, textSpacing);
                    }
                    data = CreateDataUtils.concat(data, temp);
                    result.addAll(tempDrawItems);
                    continue;
                }
                if (showRow != 8) continue;
                if (!textType) {
                    tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                    temp = CreateDataUtils.addStaticDataForCoolledux8(data, temp, column, textSpacing);
                } else {
                    tempDrawItems = CreateDataUtils.addStaticDrawItemsForCoolledux(tempDrawItems, data, temp, column, textSpacing, showRow);
                    temp = CreateDataUtils.addStaticDataForCoolledux8(data, temp, column, textSpacing);
                }
                data = CreateDataUtils.concat(data, temp);
                result.addAll(tempDrawItems);
                continue;
            }
            if (i < textEmojis.size() - 1) {
                tempDrawItems = CreateDataUtils.addEmptyColumnForDrawItemsToTheRight(tempDrawItems, showRow, textSpacing);
            }
            result.addAll(tempDrawItems);
        }
        return result;
    }

    public static List<BaseUtils.DrawItem> addStaticDrawItemsForCoolledux(List<BaseUtils.DrawItem> imageData, byte[] currentData, byte[] inputData, int column, int spacingNumber, int showRow) {
        List<Object> result = new ArrayList();
        int byteNumber = showRow / 8 + (showRow % 8 > 0 ? 1 : 0);
        if (null == currentData) {
            result = imageData;
        } else {
            int currentRestColumn;
            int currentLength = currentData.length;
            int inputLength = inputData.length;
            int inputColumn = inputLength / byteNumber;
            int tempCurrentColumn = currentLength / byteNumber % column;
            result = tempCurrentColumn == 0 ? imageData : ((currentRestColumn = column - tempCurrentColumn) < inputColumn + spacingNumber ? CreateDataUtils.addEmptyColumnForDrawItemsToTheLeft(imageData, showRow, currentRestColumn) : CreateDataUtils.addEmptyColumnForDrawItemsToTheLeft(imageData, showRow, spacingNumber));
        }
        return result;
    }

    public List<BaseUtils.DrawItem> getDrawItemsByTextByteData(byte[] input, int column, int row, int color) {
        List<BaseUtils.DrawItem> result = this.getDrawItemsByTextByteData(input, column, row);
        for (BaseUtils.DrawItem drawItem : result) {
            boolean flag = Boolean.valueOf(drawItem.data);
            if (!flag) continue;
            drawItem.color = color;
        }
        return result;
    }

    public List<BaseUtils.DrawItem> getDrawItemsByTextByteData(byte[] input, int column, int row) {
        ArrayList<String> hexStrings = new ArrayList<String>();
        hexStrings.addAll(SendDataUtils.byte2hex(input));
        List<BaseUtils.DrawItem> result = this.getDrawItems(hexStrings, column, row);
        return result;
    }

    public List<BaseUtils.DrawItem> getDrawItemsByRow(List<BaseUtils.DrawItem> inputDrawItems, int column, int row) {
        ArrayList<BaseUtils.DrawItem> result = new ArrayList<BaseUtils.DrawItem>();
        for (int i = 0; i < column; ++i) {
            for (int j = 0; j < row; ++j) {
                int index = j * column + i;
                BaseUtils.DrawItem drawItem = inputDrawItems.get(index);
                result.add(drawItem);
            }
        }
        return result;
    }

    public List<BaseUtils.DrawItem> getDrawItems(List<String> inputString, int column, int row) {
        ArrayList<Integer> input = new ArrayList<Integer>();
        for (String str : inputString) {
            input.add(Integer.valueOf(str, 16));
        }
        ArrayList<BaseUtils.DrawItem> animationDrawItems = new ArrayList<BaseUtils.DrawItem>();
        for (int m = 0; m < column * row; ++m) {
            animationDrawItems.add(new BaseUtils.DrawItem(String.valueOf(false)));
        }
        for (int i = 0; i < input.size(); ++i) {
            int showValue = (Integer)input.get(i);
            int m = row / 8 + (row % 8 > 0 ? 1 : 0);
            int newColumn = i / m;
            int newRow = i % m;
            if (newRow < m - 1) {
                for (int k = 0; k < 8; ++k) {
                    int index = (newRow * 8 + k) * column + newColumn;
                    int value = showValue << k & 0x80;
                    ((BaseUtils.DrawItem)animationDrawItems.get((int)index)).data = String.valueOf(value == 128);
                }
                continue;
            }
            int temp = row % 8 == 0 ? 8 : row % 8;
            for (int k = 0; k < temp; ++k) {
                int index = (newRow * 8 + k) * column + newColumn;
                int value = showValue << k & 0x80;
                ((BaseUtils.DrawItem)animationDrawItems.get((int)index)).data = String.valueOf(value == 128);
            }
        }
        return animationDrawItems;
    }

    public List<BaseUtils.DrawItem> getDrawItemsByTextSizeAndBold(String text, int fontSize, boolean isBold) {
        this.startReadFontData(fontSize, isBold);
        byte[] temp = this.readFontData(text.charAt(0), fontSize);
        ArrayList<String> hexStrings = new ArrayList<String>();
        hexStrings.addAll(SendDataUtils.byte2hex(temp));
        List<BaseUtils.DrawItem> result = this.getDrawItems(hexStrings, fontSize, fontSize);
        return result;
    }

    private List<List<String>> splitArr(String[] array, int num) {
        int count = array.length % num == 0 ? array.length / num : array.length / num + 1;
        ArrayList<List<String>> arrayList = new ArrayList<List<String>>();
        for (int i = 0; i < count; ++i) {
            int index = i * num;
            ArrayList<String> list = new ArrayList<String>();
            for (int j = 0; j < num && index < array.length; ++j) {
                list.add(array[index++]);
            }
            arrayList.add(list);
        }
        return arrayList;
    }

    public static List<byte[]> splitArray(byte[] array, int num) {
        int count = array.length % num == 0 ? array.length / num : array.length / num + 1;
        ArrayList<byte[]> arrayList = new ArrayList<byte[]>();
        for (int i = 0; i < count; ++i) {
            int index = i * num;
            byte[] list = null;
            for (int j = 0; j < num && index < array.length; ++index, ++j) {
                byte value = array[index];
                byte[] tempByte = new byte[]{value};
                list = null == list ? tempByte : CreateDataUtils.concat(list, tempByte);
            }
            arrayList.add(list);
        }
        return arrayList;
    }

    public static byte[] getCenteredDataBytes(byte[] input, int textSize, int column) {
        byte[] result = null;
        List<Object> dataBytes = new ArrayList();
        if (textSize == 32) {
            dataBytes = CreateDataUtils.splitArray(input, column * 4);
        } else if (textSize == 24) {
            dataBytes = CreateDataUtils.splitArray(input, column * 3);
        } else if (textSize == 20) {
            dataBytes = CreateDataUtils.splitArray(input, column * 3);
        } else if (textSize == 16) {
            dataBytes = CreateDataUtils.splitArray(input, column * 2);
        } else if (textSize == 14) {
            dataBytes = CreateDataUtils.splitArray(input, column * 2);
        } else if (textSize == 12) {
            dataBytes = CreateDataUtils.splitArray(input, column * 2);
        } else if (textSize == 8) {
            dataBytes = CreateDataUtils.splitArray(input, column);
        }
        ArrayList<byte[]> newDataBytes = new ArrayList<byte[]>();
        for (byte[] tempByte : dataBytes) {
            if (textSize == 32) {
                newDataBytes.add(CreateDataUtils.dealDataWithCentered32(tempByte, textSize, column));
                continue;
            }
            if (textSize == 24) {
                newDataBytes.add(CreateDataUtils.dealDataWithCentered24(tempByte, textSize, column));
                continue;
            }
            if (textSize == 20) {
                newDataBytes.add(CreateDataUtils.dealDataWithCentered24(tempByte, textSize, column));
                continue;
            }
            if (textSize == 16) {
                newDataBytes.add(CreateDataUtils.dealDataWithCentered16(tempByte, textSize, column));
                continue;
            }
            if (textSize == 14) {
                newDataBytes.add(CreateDataUtils.dealDataWithCentered14(tempByte, textSize, column));
                continue;
            }
            if (textSize == 12) {
                newDataBytes.add(CreateDataUtils.dealDataWithCentered12(tempByte, textSize, column));
                continue;
            }
            if (textSize != 8) continue;
            newDataBytes.add(CreateDataUtils.dealDataWithCentered8(tempByte, textSize, column));
        }
        for (byte[] tempByte : newDataBytes) {
            if (null == result) {
                result = tempByte;
                continue;
            }
            result = CreateDataUtils.concat(result, tempByte);
        }
        return result;
    }

    public static byte[] dealDataWithCentered32(byte[] input, int textSize, int column) {
        int i;
        byte[] data = null;
        int inputColumn = input.length / 4;
        int leftNotEmptyIndex = 0;
        int rightNotEmptyIndex = inputColumn - 1;
        for (i = 0; i <= inputColumn - 1; ++i) {
            if (input[4 * i] == 0 && input[4 * i + 1] == 0 && input[4 * i + 2] == 0 && input[4 * i + 3] == 0) continue;
            leftNotEmptyIndex = i;
            break;
        }
        for (i = inputColumn - 1; i >= 0; --i) {
            if (input[4 * i] == 0 && input[4 * i + 1] == 0 && input[4 * i + 2] == 0 && input[4 * i + 3] == 0) continue;
            rightNotEmptyIndex = i;
            break;
        }
        if (leftNotEmptyIndex <= rightNotEmptyIndex) {
            for (i = leftNotEmptyIndex; i <= rightNotEmptyIndex; ++i) {
                byte[] tempByte = new byte[]{input[4 * i], input[4 * i + 1], input[4 * i + 2], input[4 * i + 3]};
                data = null == data ? tempByte : CreateDataUtils.concat(data, tempByte);
            }
        }
        return CreateDataUtils.dealSegmentResult32(data, column);
    }

    public static byte[] dealDataWithCentered24(byte[] input, int textSize, int column) {
        int i;
        byte[] data = null;
        int inputColumn = input.length / 3;
        int leftNotEmptyIndex = 0;
        int rightNotEmptyIndex = inputColumn - 1;
        for (i = 0; i <= inputColumn - 1; ++i) {
            if (input[3 * i] == 0 && input[3 * i + 1] == 0 && input[3 * i + 2] == 0) continue;
            leftNotEmptyIndex = i;
            break;
        }
        for (i = inputColumn - 1; i >= 0; --i) {
            if (input[3 * i] == 0 && input[3 * i + 1] == 0 && input[3 * i + 2] == 0) continue;
            rightNotEmptyIndex = i;
            break;
        }
        if (leftNotEmptyIndex <= rightNotEmptyIndex) {
            for (i = leftNotEmptyIndex; i <= rightNotEmptyIndex; ++i) {
                byte[] tempByte = new byte[]{input[3 * i], input[3 * i + 1], input[3 * i + 2]};
                data = null == data ? tempByte : CreateDataUtils.concat(data, tempByte);
            }
        }
        return CreateDataUtils.dealSegmentResult24(data, column);
    }

    public static byte[] dealDataWithCentered16(byte[] input, int textSize, int column) {
        int i;
        byte[] data = null;
        int inputColumn = input.length / 2;
        int leftNotEmptyIndex = 0;
        int rightNotEmptyIndex = inputColumn - 1;
        for (i = 0; i <= inputColumn - 1; ++i) {
            if (input[2 * i] == 0 && input[2 * i + 1] == 0) continue;
            leftNotEmptyIndex = i;
            break;
        }
        for (i = inputColumn - 1; i >= 0; --i) {
            if (input[2 * i] == 0 && input[2 * i + 1] == 0) continue;
            rightNotEmptyIndex = i;
            break;
        }
        if (leftNotEmptyIndex <= rightNotEmptyIndex) {
            for (i = leftNotEmptyIndex; i <= rightNotEmptyIndex; ++i) {
                byte[] tempByte = new byte[]{input[2 * i], input[2 * i + 1]};
                data = null == data ? tempByte : CreateDataUtils.concat(data, tempByte);
            }
        }
        return CreateDataUtils.dealSegmentResult16(data, column);
    }

    public static byte[] dealDataWithCentered14(byte[] input, int textSize, int column) {
        int i;
        byte[] data = null;
        int inputColumn = input.length / 2;
        int leftNotEmptyIndex = 0;
        int rightNotEmptyIndex = inputColumn - 1;
        for (i = 0; i <= inputColumn - 1; ++i) {
            if (input[2 * i] == 0 && input[2 * i + 1] == 0) continue;
            leftNotEmptyIndex = i;
            break;
        }
        for (i = inputColumn - 1; i >= 0; --i) {
            if (input[2 * i] == 0 && input[2 * i + 1] == 0) continue;
            rightNotEmptyIndex = i;
            break;
        }
        if (leftNotEmptyIndex <= rightNotEmptyIndex) {
            for (i = leftNotEmptyIndex; i <= rightNotEmptyIndex; ++i) {
                byte[] tempByte = new byte[]{input[2 * i], input[2 * i + 1]};
                data = null == data ? tempByte : CreateDataUtils.concat(data, tempByte);
            }
        }
        return CreateDataUtils.dealSegmentResult14(data, column);
    }

    public static byte[] dealDataWithCentered12(byte[] input, int textSize, int column) {
        int i;
        byte[] data = null;
        int inputColumn = input.length / 2;
        int leftNotEmptyIndex = 0;
        int rightNotEmptyIndex = inputColumn - 1;
        for (i = 0; i <= inputColumn - 1; ++i) {
            if (input[2 * i] == 0 && input[2 * i + 1] == 0) continue;
            leftNotEmptyIndex = i;
            break;
        }
        for (i = inputColumn - 1; i >= 0; --i) {
            if (input[2 * i] == 0 && input[2 * i + 1] == 0) continue;
            rightNotEmptyIndex = i;
            break;
        }
        if (leftNotEmptyIndex <= rightNotEmptyIndex) {
            for (i = leftNotEmptyIndex; i <= rightNotEmptyIndex; ++i) {
                byte[] tempByte = new byte[]{input[2 * i], input[2 * i + 1]};
                data = null == data ? tempByte : CreateDataUtils.concat(data, tempByte);
            }
        }
        return CreateDataUtils.dealSegmentResult12(data, column);
    }

    public static byte[] dealDataWithCentered8(byte[] input, int textSize, int column) {
        int i;
        byte[] data = null;
        int inputColumn = input.length;
        int leftNotEmptyIndex = 0;
        int rightNotEmptyIndex = inputColumn - 1;
        for (i = 0; i <= inputColumn - 1; ++i) {
            if (input[i] == 0) continue;
            leftNotEmptyIndex = i;
            break;
        }
        for (i = inputColumn - 1; i >= 0; --i) {
            if (input[i] == 0) continue;
            rightNotEmptyIndex = i;
            break;
        }
        if (leftNotEmptyIndex <= rightNotEmptyIndex) {
            for (i = leftNotEmptyIndex; i <= rightNotEmptyIndex; ++i) {
                byte[] tempByte = new byte[]{input[i]};
                data = null == data ? tempByte : CreateDataUtils.concat(data, tempByte);
            }
        }
        return CreateDataUtils.dealSegmentResult8(data, column);
    }

    static class UXDataItem {
        public int textType;
        public byte[] textData;
        public List<String> imageData;

        UXDataItem() {
        }
    }
}

