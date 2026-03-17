package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface GifDecoder {

    public interface BitmapProvider {
        void ColorUtilsCompanion(int[] iArr);

        int[] FlutterError(int i);

        Bitmap IsEnabledMessage(int i, int i2, Bitmap.Config config);

        void IsEnabledMessage(Bitmap bitmap);

        void IsEnabledMessage(byte[] bArr);

        byte[] IsEnabledMessage(int i);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface GifDecodeStatus {
    }

    int ColorUtils();

    void ColorUtilsCompanion();

    int FlutterError();

    ByteBuffer IsEnabledMessage();

    void IsEnabledMessage(Bitmap.Config config);

    void IsEnabledMessageCompanion();

    int Messages_gKt();

    void ToggleMessageCompanion();

    int WakelockPlusApi();

    Bitmap WakelockPlusApiCompanion();
}
