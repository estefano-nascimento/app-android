package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* JADX INFO: loaded from: classes4.dex */
public final class GifBitmapProvider implements GifDecoder.BitmapProvider {
    private final ArrayPool FlutterError;
    private final BitmapPool IsEnabledMessage;

    public GifBitmapProvider(BitmapPool bitmapPool, ArrayPool arrayPool) {
        this.IsEnabledMessage = bitmapPool;
        this.FlutterError = arrayPool;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public final Bitmap IsEnabledMessage(int i, int i2, Bitmap.Config config) {
        return this.IsEnabledMessage.ColorUtils(i, i2, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public final void IsEnabledMessage(Bitmap bitmap) {
        this.IsEnabledMessage.FlutterError(bitmap);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public final byte[] IsEnabledMessage(int i) {
        ArrayPool arrayPool = this.FlutterError;
        if (arrayPool == null) {
            return new byte[i];
        }
        return (byte[]) arrayPool.IsEnabledMessageCompanion(i, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public final void IsEnabledMessage(byte[] bArr) {
        ArrayPool arrayPool = this.FlutterError;
        if (arrayPool == null) {
            return;
        }
        arrayPool.FlutterError(bArr);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public final int[] FlutterError(int i) {
        ArrayPool arrayPool = this.FlutterError;
        if (arrayPool == null) {
            return new int[i];
        }
        return (int[]) arrayPool.IsEnabledMessageCompanion(i, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public final void ColorUtilsCompanion(int[] iArr) {
        ArrayPool arrayPool = this.FlutterError;
        if (arrayPool == null) {
            return;
        }
        arrayPool.FlutterError(iArr);
    }
}
