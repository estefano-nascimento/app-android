package com.journeyapps.barcodescanner;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class BarcodeResult {
    private final int ColorUtilsCompanion = 2;
    protected Result FlutterError;
    protected SourceData IsEnabledMessageCompanion;

    public BarcodeResult(Result result, SourceData sourceData) {
        this.FlutterError = result;
        this.IsEnabledMessageCompanion = sourceData;
    }

    public final String ColorUtils() {
        return this.FlutterError.getText();
    }

    public final byte[] FlutterError() {
        return this.FlutterError.getRawBytes();
    }

    public final BarcodeFormat IsEnabledMessage() {
        return this.FlutterError.getBarcodeFormat();
    }

    public final Map<ResultMetadataType, Object> ColorUtilsCompanion() {
        return this.FlutterError.getResultMetadata();
    }

    public String toString() {
        return this.FlutterError.getText();
    }

    public static List<ResultPoint> IsEnabledMessageCompanion(List<ResultPoint> list, SourceData sourceData) {
        ArrayList arrayList = new ArrayList(list.size());
        for (ResultPoint resultPoint : list) {
            float x2 = (resultPoint.getX() * sourceData.Messages_gKt) + sourceData.ColorUtilsCompanion.left;
            float y = resultPoint.getY();
            float f = sourceData.Messages_gKt;
            float f2 = sourceData.ColorUtilsCompanion.top;
            if (sourceData.IsEnabledMessageCompanion) {
                x2 = sourceData.FlutterError.ColorUtilsCompanion - x2;
            }
            arrayList.add(new ResultPoint(x2, (y * f) + f2));
        }
        return arrayList;
    }

    public final Bitmap IsEnabledMessageCompanion() {
        SourceData sourceData = this.IsEnabledMessageCompanion;
        Rect rect = new Rect(0, 0, sourceData.FlutterError.ColorUtilsCompanion, sourceData.FlutterError.ColorUtils);
        YuvImage yuvImage = new YuvImage(sourceData.FlutterError.IsEnabledMessage, sourceData.ColorUtils, sourceData.FlutterError.ColorUtilsCompanion, sourceData.FlutterError.ColorUtils, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 2;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        if (sourceData.IsEnabledMessage == 0) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(sourceData.IsEnabledMessage);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
    }
}
