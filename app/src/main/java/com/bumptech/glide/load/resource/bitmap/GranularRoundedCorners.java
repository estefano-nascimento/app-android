package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes9.dex */
public final class GranularRoundedCorners extends BitmapTransformation {
    private static final byte[] FlutterError = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners".getBytes(ColorUtils);
    private final float ColorUtilsCompanion;
    private final float IsEnabledMessage;
    private final float IsEnabledMessageCompanion;
    private final float ToggleMessage;

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected final Bitmap transform(BitmapPool bitmapPool, Bitmap bitmap, int i, int i2) {
        return TransformationUtils.FlutterError(bitmapPool, bitmap, this.ColorUtilsCompanion, this.ToggleMessage, this.IsEnabledMessageCompanion, this.IsEnabledMessage);
    }

    @Override // com.bumptech.glide.load.Key
    public final boolean equals(Object obj) {
        if (!(obj instanceof GranularRoundedCorners)) {
            return false;
        }
        GranularRoundedCorners granularRoundedCorners = (GranularRoundedCorners) obj;
        return this.ColorUtilsCompanion == granularRoundedCorners.ColorUtilsCompanion && this.ToggleMessage == granularRoundedCorners.ToggleMessage && this.IsEnabledMessageCompanion == granularRoundedCorners.IsEnabledMessageCompanion && this.IsEnabledMessage == granularRoundedCorners.IsEnabledMessage;
    }

    @Override // com.bumptech.glide.load.Key
    public final int hashCode() {
        return Util.ColorUtilsCompanion(this.IsEnabledMessage, Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion, Util.ColorUtilsCompanion(this.ToggleMessage, Util.IsEnabledMessage(-2013597734, Util.IsEnabledMessageCompanion(this.ColorUtilsCompanion)))));
    }

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(FlutterError);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.ColorUtilsCompanion).putFloat(this.ToggleMessage).putFloat(this.IsEnabledMessageCompanion).putFloat(this.IsEnabledMessage).array());
    }
}
