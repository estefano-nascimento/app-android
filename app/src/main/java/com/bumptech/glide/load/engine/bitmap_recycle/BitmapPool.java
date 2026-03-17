package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public interface BitmapPool {
    Bitmap ColorUtils(int i, int i2, Bitmap.Config config);

    void ColorUtilsCompanion();

    void FlutterError(Bitmap bitmap);

    Bitmap IsEnabledMessage(int i, int i2, Bitmap.Config config);

    void IsEnabledMessageCompanion(int i);
}
