package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes4.dex */
public class BitmapResource implements Resource<Bitmap>, Initializable {
    private final Bitmap ColorUtils;
    private final BitmapPool FlutterError;

    public static BitmapResource IsEnabledMessage(Bitmap bitmap, BitmapPool bitmapPool) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapResource(bitmap, bitmapPool);
    }

    public BitmapResource(Bitmap bitmap, BitmapPool bitmapPool) {
        this.ColorUtils = (Bitmap) Preconditions.IsEnabledMessageCompanion(bitmap, "Bitmap must not be null");
        this.FlutterError = (BitmapPool) Preconditions.IsEnabledMessageCompanion(bitmapPool, "BitmapPool must not be null");
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Class<Bitmap> ColorUtilsCompanion() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int IsEnabledMessageCompanion() {
        return Util.IsEnabledMessage(this.ColorUtils);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final void IsEnabledMessage() {
        this.FlutterError.FlutterError(this.ColorUtils);
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    public final void ColorUtils() {
        this.ColorUtils.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final /* bridge */ /* synthetic */ Bitmap FlutterError() {
        return this.ColorUtils;
    }
}
