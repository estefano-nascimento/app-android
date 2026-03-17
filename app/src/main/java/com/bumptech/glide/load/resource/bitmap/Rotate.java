package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes9.dex */
public class Rotate extends BitmapTransformation {
    private static final byte[] FlutterError = "com.bumptech.glide.load.resource.bitmap.Rotate".getBytes(ColorUtils);
    private final int ColorUtilsCompanion;

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap transform(BitmapPool bitmapPool, Bitmap bitmap, int i, int i2) {
        return TransformationUtils.IsEnabledMessageCompanion(bitmap, this.ColorUtilsCompanion);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof Rotate) && this.ColorUtilsCompanion == ((Rotate) obj).ColorUtilsCompanion;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.IsEnabledMessage(-950519196, Util.ColorUtils(this.ColorUtilsCompanion));
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(FlutterError);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.ColorUtilsCompanion).array());
    }
}
