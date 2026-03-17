package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class BitmapDrawableTransformation implements Transformation<BitmapDrawable> {
    private final Transformation<Drawable> ColorUtilsCompanion;

    @Override // com.bumptech.glide.load.Transformation
    public Resource<BitmapDrawable> transform(Context context, Resource<BitmapDrawable> resource, int i, int i2) {
        Resource resourceTransform = this.ColorUtilsCompanion.transform(context, resource, i, i2);
        if (resourceTransform.FlutterError() instanceof BitmapDrawable) {
            return resourceTransform;
        }
        StringBuilder sb = new StringBuilder("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: ");
        sb.append(resourceTransform.FlutterError());
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof BitmapDrawableTransformation) {
            return this.ColorUtilsCompanion.equals(((BitmapDrawableTransformation) obj).ColorUtilsCompanion);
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
