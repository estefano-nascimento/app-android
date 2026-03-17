package com.tencent.youtu.sdkkitframework.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YTImageData {
    public static final String a = "YTImageData";
    public static final /* synthetic */ boolean b = true;
    public String checksum;
    public int height;
    public byte[] imgData;
    public String imgDataBase64;
    public long timeStamp;
    public int width;

    public YTImageData() {
    }

    public final int[] a(byte[] bArr) {
        int i;
        int length = bArr.length;
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        int i3 = length % 3 != 0 ? 1 : 0;
        int i4 = (length / 3) + i3;
        int[] iArr = new int[i4];
        if (i3 == 0) {
            while (i2 < i4) {
                int i5 = i2 * 3;
                iArr[i2] = ((bArr[i5 + 2] << 16) & 16711680) | (bArr[i5] & 255) | ((bArr[i5 + 1] << 8) & 65280) | (-16777216);
                i2++;
            }
        } else {
            while (true) {
                i = i4 - 1;
                if (i2 >= i) {
                    break;
                }
                int i6 = i2 * 3;
                iArr[i2] = ((bArr[i6 + 2] << 16) & 16711680) | (bArr[i6] & 255) | ((bArr[i6 + 1] << 8) & 65280) | (-16777216);
                i2++;
            }
            iArr[i] = -16777216;
        }
        return iArr;
    }

    public Bitmap bgr2Bitmap() {
        int[] iArrA = a(this.imgData);
        if (!b && iArrA == null) {
            throw new AssertionError();
        }
        int i = this.width;
        return Bitmap.createBitmap(iArrA, 0, i, i, this.height, Bitmap.Config.ARGB_8888);
    }

    public byte[] bgr2JPEG() {
        return bgr2JPEG(100);
    }

    public Object clone() {
        YTImageData yTImageData = new YTImageData();
        yTImageData.imgData = (byte[]) this.imgData.clone();
        yTImageData.width = this.width;
        yTImageData.height = this.height;
        return yTImageData;
    }

    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("img", this.imgData);
            jSONObject.put("checksum", this.checksum);
            return jSONObject;
        } catch (JSONException e) {
            YtLogger.e(a, "video data tojson error", e);
            return new JSONObject();
        }
    }

    public JSONObject toJSON64Img() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("img", this.imgDataBase64);
            jSONObject.put("checksum", this.checksum);
            return jSONObject;
        } catch (JSONException e) {
            YtLogger.e(a, "video data tojson error", e);
            return new JSONObject();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImageData{imgDataSize=");
        sb.append(this.imgData.length);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append('}');
        return sb.toString();
    }

    public void writeImg2LocalDisk(Bitmap bitmap, String str, String str2) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(FileUtils.createFile(str, str2));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public Bitmap yuv2Bitmap() {
        YuvImage yuvImage = new YuvImage(this.imgData, 17, this.width, this.height, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, yuvImage.getWidth(), yuvImage.getHeight()), 95, byteArrayOutputStream);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            YtLogger.e(a, "close error", e);
        }
        return bitmapDecodeByteArray;
    }

    public YTImageData(byte[] bArr, int i, int i2) {
        this.imgData = bArr;
        this.width = i;
        this.height = i2;
    }

    public byte[] bgr2JPEG(int i) {
        int[] iArrA = a((byte[]) this.imgData.clone());
        if (!b && iArrA == null) {
            throw new AssertionError();
        }
        int i2 = this.width;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArrA, 0, i2, i2, this.height, Bitmap.Config.ARGB_8888);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            YtLogger.e(a, "close error", e);
        }
        return byteArray;
    }

    public YTImageData(int i, int i2, String str) {
        this.width = i;
        this.height = i2;
        this.imgDataBase64 = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setImgData(byte[] bArr) {
        this.imgData = bArr;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public int getWidth() {
        return this.width;
    }

    public byte[] getImgData() {
        return this.imgData;
    }

    public int getHeight() {
        return this.height;
    }
}
