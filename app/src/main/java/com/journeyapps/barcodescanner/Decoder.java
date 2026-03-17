package com.journeyapps.barcodescanner;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.HybridBinarizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class Decoder implements ResultPointCallback {
    List<ResultPoint> FlutterError = new ArrayList();
    private Reader IsEnabledMessageCompanion;

    public Decoder(Reader reader) {
        this.IsEnabledMessageCompanion = reader;
    }

    public final Result ColorUtilsCompanion(LuminanceSource luminanceSource) {
        return ColorUtils(IsEnabledMessage(luminanceSource));
    }

    protected BinaryBitmap IsEnabledMessage(LuminanceSource luminanceSource) {
        return new BinaryBitmap(new HybridBinarizer(luminanceSource));
    }

    private Result ColorUtils(BinaryBitmap binaryBitmap) {
        this.FlutterError.clear();
        try {
            Reader reader = this.IsEnabledMessageCompanion;
            if (reader instanceof MultiFormatReader) {
                Result resultDecodeWithState = ((MultiFormatReader) reader).decodeWithState(binaryBitmap);
                this.IsEnabledMessageCompanion.reset();
                return resultDecodeWithState;
            }
            Result resultDecode = reader.decode(binaryBitmap);
            this.IsEnabledMessageCompanion.reset();
            return resultDecode;
        } catch (Exception unused) {
            this.IsEnabledMessageCompanion.reset();
            return null;
        } catch (Throwable th) {
            this.IsEnabledMessageCompanion.reset();
            throw th;
        }
    }

    @Override // com.google.zxing.ResultPointCallback
    public void foundPossibleResultPoint(ResultPoint resultPoint) {
        this.FlutterError.add(resultPoint);
    }
}
