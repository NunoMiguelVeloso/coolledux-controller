/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  android.graphics.Color
 *  androidx.annotation.NonNull
 *  pl.droidsonroids.gif.GifDrawable
 */
package com.jtlkj.sdktools;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import androidx.annotation.NonNull;
import com.jtlkj.sdktools.BaseUtils;
import com.jtlkj.sdktools.SdkLog;
import com.jtlkj.sdktools.SendDataUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import pl.droidsonroids.gif.GifDrawable;

public class ImageUtils {
    private static final String TAG = ImageUtils.class.getSimpleName();
    static Context mContext;

    public static void initialize(@NonNull Context context) {
        mContext = context;
    }

    public static DecoderAnimationItem getAnimationItem(String textImageAddress) {
        DecoderAnimationItem decoderAnimationItem = new DecoderAnimationItem();
        ArrayList<List<BaseUtils.DrawItem>> listDrawItems = new ArrayList<List<BaseUtils.DrawItem>>();
        ArrayList<Bitmap> bitmaps = new ArrayList<Bitmap>();
        ArrayList<Integer> delays = new ArrayList<Integer>();
        try {
            GifDrawable gifDrawable = new GifDrawable(textImageAddress);
            for (int i = 0; i < gifDrawable.getNumberOfFrames(); ++i) {
                bitmaps.add(gifDrawable.seekToFrameAndGet(i));
                delays.add(gifDrawable.getFrameDuration(i));
            }
            for (Bitmap bitmap : bitmaps) {
                listDrawItems.add(ImageUtils.getDrawItemsFromBitmap(bitmap));
            }
            decoderAnimationItem.listDrawItems = listDrawItems;
            decoderAnimationItem.delays = delays;
        }
        catch (IOException e) {
            e.printStackTrace();
            SdkLog.i(TAG, "getAnimationItem>>>>exception>>>" + e.getMessage());
        }
        return decoderAnimationItem;
    }

    public static DecoderAnimationItem getAnimationItemWithColumnRow(int imageId, int column, int row) {
        SdkLog.i(TAG, "getAnimationItemWithColumnRow>>column>>>" + column + ">>>row>>>" + row);
        DecoderAnimationItem decoderAnimationItem = new DecoderAnimationItem();
        ArrayList<List<BaseUtils.DrawItem>> listDrawItems = new ArrayList<List<BaseUtils.DrawItem>>();
        ArrayList<Bitmap> bitmaps = new ArrayList<Bitmap>();
        ArrayList<Integer> delays = new ArrayList<Integer>();
        try {
            GifDrawable gifDrawable = new GifDrawable(mContext.getResources(), imageId);
            for (int i = 0; i < gifDrawable.getNumberOfFrames(); ++i) {
                bitmaps.add(gifDrawable.seekToFrameAndGet(i));
                delays.add(gifDrawable.getFrameDuration(i));
            }
            for (Bitmap bitmap : bitmaps) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                Bitmap resultBitmapTemp = ImageUtils.resizeBitmapWithAspectRatio(bitmap, column, row);
                Bitmap resultBitmap = ImageUtils.getScaledBitmapWithColumnRow(resultBitmapTemp, column, row);
                listDrawItems.add(ImageUtils.getDrawItemsFromBitmap(resultBitmap));
                if (resultBitmapTemp != null && !resultBitmapTemp.isRecycled()) {
                    resultBitmapTemp.recycle();
                }
                if (resultBitmap == null || resultBitmap.isRecycled()) continue;
                resultBitmap.recycle();
            }
            for (Bitmap bitmap : bitmaps) {
                if (bitmap == null || bitmap.isRecycled()) continue;
                bitmap.recycle();
            }
            decoderAnimationItem.listDrawItems = listDrawItems;
            decoderAnimationItem.delays = delays;
        }
        catch (IOException e) {
            e.printStackTrace();
            SdkLog.i(TAG, "getAnimationItemWithColumnRow>>>>exception>>>" + e.getMessage());
        }
        return decoderAnimationItem;
    }

    public static Bitmap resizeBitmapWithAspectRatio(Bitmap original, int maxWidth, int maxHeight) {
        int width = original.getWidth();
        int height = original.getHeight();
        if (width == maxWidth && height == maxHeight) {
            return original;
        }
        float aspectRatio = (float)width / (float)height;
        int newWidth = maxWidth;
        int newHeight = maxHeight;
        if (width > height) {
            newHeight = Math.round((float)maxWidth / aspectRatio);
        } else {
            newWidth = Math.round((float)maxHeight * aspectRatio);
        }
        return Bitmap.createScaledBitmap((Bitmap)original, (int)newWidth, (int)newHeight, (boolean)false);
    }

    public static Bitmap getScaledBitmapWithColumnRow(Bitmap bitmap, int column, int row) {
        if (bitmap.getWidth() == column && bitmap.getHeight() == row) {
            return bitmap;
        }
        Bitmap resultBitmap = Bitmap.createScaledBitmap((Bitmap)bitmap, (int)column, (int)row, (boolean)true);
        return resultBitmap;
    }

    public static List<BaseUtils.DrawItem> getDrawItemsFromBitmap(Bitmap bitmap) {
        ArrayList<BaseUtils.DrawItem> drawItems = new ArrayList<BaseUtils.DrawItem>();
        for (int i = 0; i < bitmap.getHeight(); ++i) {
            for (int j = 0; j < bitmap.getWidth(); ++j) {
                int color = bitmap.getPixel(j, i);
                BaseUtils.DrawItem drawItem = new BaseUtils.DrawItem();
                drawItem.color = color;
                drawItem.data = "true";
                drawItems.add(drawItem);
            }
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return drawItems;
    }

    public static List<BaseUtils.DrawItem> getDrawItemsFromBitmap(String imageName) {
        ArrayList<BaseUtils.DrawItem> drawItems = new ArrayList<BaseUtils.DrawItem>();
        try {
            int imageId = mContext.getResources().getIdentifier(imageName, "drawable", mContext.getPackageName());
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            Bitmap bitmap = BitmapFactory.decodeResource((Resources)mContext.getResources(), (int)imageId, (BitmapFactory.Options)options);
            for (int i = 0; i < bitmap.getHeight(); ++i) {
                for (int j = 0; j < bitmap.getWidth(); ++j) {
                    int color = bitmap.getPixel(j, i);
                    BaseUtils.DrawItem drawItem = new BaseUtils.DrawItem();
                    drawItem.color = color;
                    drawItem.data = "true";
                    drawItems.add(drawItem);
                }
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
                bitmap = null;
            }
        }
        catch (Exception e) {
            SdkLog.i(TAG, "getDrawItemsFromBitmap>>>exception>>>" + e.getMessage());
        }
        return drawItems;
    }

    public static List<String> getImageData(List<BaseUtils.DrawItem> drawItems, int column, int row) {
        ArrayList<String> result = new ArrayList<String>();
        for (int i = 0; i < column; ++i) {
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
                    int index = (j * 8 + k) * column + i;
                    int color = drawItems.get((int)index).color;
                    int red = Color.red((int)color);
                    int green = Color.green((int)color);
                    int blue = Color.blue((int)color);
                    boolean temp = red != 0 || green != 0 || blue != 0;
                    int tempValue = (int)((double)temp * Math.pow(2.0, 7 - k));
                    resultInt += tempValue;
                }
                result.add(SendDataUtils.getHexStringForInt(resultInt));
            }
        }
        return result;
    }

    public static List<BaseUtils.DrawItem> getDrawItemsFromBitmap(String imageName, int textSize, int showRow) {
        if (textSize != showRow) {
            ArrayList<BaseUtils.DrawItem> drawItems = new ArrayList<BaseUtils.DrawItem>();
            try {
                int color;
                int j;
                int i;
                int startRow;
                int imageId = mContext.getResources().getIdentifier(imageName, "drawable", mContext.getPackageName());
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                Bitmap bitmap = BitmapFactory.decodeResource((Resources)mContext.getResources(), (int)imageId, (BitmapFactory.Options)options);
                Bitmap newBitmap = Bitmap.createBitmap((int)showRow, (int)showRow, (Bitmap.Config)Bitmap.Config.ARGB_8888);
                for (int i2 = 0; i2 < newBitmap.getHeight(); ++i2) {
                    for (int j2 = 0; j2 < newBitmap.getWidth(); ++j2) {
                        newBitmap.setPixel(j2, i2, -16777216);
                    }
                }
                int startColumn = startRow = (showRow - textSize) / 2;
                for (i = startRow; i < newBitmap.getHeight() - startRow; ++i) {
                    for (j = startColumn; j < newBitmap.getWidth() - startColumn; ++j) {
                        color = bitmap.getPixel(j - startColumn, i - startRow);
                        newBitmap.setPixel(j, i, color);
                    }
                }
                for (i = 0; i < newBitmap.getHeight(); ++i) {
                    for (j = 0; j < newBitmap.getWidth(); ++j) {
                        color = newBitmap.getPixel(j, i);
                        BaseUtils.DrawItem drawItem = new BaseUtils.DrawItem();
                        drawItem.color = color;
                        drawItem.data = "true";
                        drawItems.add(drawItem);
                    }
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                    bitmap = null;
                }
                if (newBitmap != null && !newBitmap.isRecycled()) {
                    newBitmap.recycle();
                    newBitmap = null;
                }
            }
            catch (Exception e) {
                SdkLog.i(TAG, "getDrawItemsFromBitmap>>>exception>>>" + e.getMessage());
            }
            return drawItems;
        }
        return ImageUtils.getDrawItemsFromBitmap(imageName);
    }

    public static class DecoderAnimationItem {
        public List<List<BaseUtils.DrawItem>> listDrawItems = new ArrayList<List<BaseUtils.DrawItem>>();
        public int speed;
        public List<Integer> delays;
    }
}

