package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class DrawableTransformation implements Transformation<Drawable> {
    private final Transformation<Bitmap> ColorUtilsCompanion;
    private final boolean IsEnabledMessage;

    public DrawableTransformation(Transformation<Bitmap> transformation, boolean z) {
        this.ColorUtilsCompanion = transformation;
        this.IsEnabledMessage = z;
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<Drawable> transform(Context context, Resource<Drawable> resource, int i, int i2) {
        BitmapPool bitmapPool = Glide.IsEnabledMessageCompanion(context).ColorUtils;
        Drawable drawableFlutterError = resource.FlutterError();
        Resource<Bitmap> resourceIsEnabledMessage = DrawableToBitmapConverter.IsEnabledMessage(bitmapPool, drawableFlutterError, i, i2);
        if (resourceIsEnabledMessage != null) {
            Resource<Bitmap> resourceTransform = this.ColorUtilsCompanion.transform(context, resourceIsEnabledMessage, i, i2);
            if (resourceTransform.equals(resourceIsEnabledMessage)) {
                resourceTransform.IsEnabledMessage();
                return resource;
            }
            return LazyBitmapDrawableResource.IsEnabledMessage(context.getResources(), resourceTransform);
        }
        if (!this.IsEnabledMessage) {
            return resource;
        }
        StringBuilder sb = new StringBuilder("Unable to convert ");
        sb.append(drawableFlutterError);
        sb.append(" to a Bitmap");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof DrawableTransformation) {
            return this.ColorUtilsCompanion.equals(((DrawableTransformation) obj).ColorUtilsCompanion);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.ColorUtilsCompanion.updateDiskCacheKey(messageDigest);
    }
}
