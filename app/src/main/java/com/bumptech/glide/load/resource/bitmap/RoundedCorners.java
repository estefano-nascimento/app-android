package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class RoundedCorners extends BitmapTransformation {
    private static final byte[] IsEnabledMessage = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(ColorUtils);
    private final int FlutterError;

    public RoundedCorners(int i) {
        Preconditions.ColorUtilsCompanion(i > 0, "roundingRadius must be greater than 0.");
        this.FlutterError = i;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected final Bitmap transform(BitmapPool bitmapPool, Bitmap bitmap, int i, int i2) {
        return TransformationUtils.ColorUtilsCompanion(bitmapPool, bitmap, this.FlutterError);
    }

    @Override // com.bumptech.glide.load.Key
    public final boolean equals(Object obj) {
        return (obj instanceof RoundedCorners) && this.FlutterError == ((RoundedCorners) obj).FlutterError;
    }

    @Override // com.bumptech.glide.load.Key
    public final int hashCode() {
        return Util.IsEnabledMessage(-569625254, Util.ColorUtils(this.FlutterError));
    }

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(IsEnabledMessage);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.FlutterError).array());
    }
}
