package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class GifDrawableTransformation implements Transformation<GifDrawable> {
    private final Transformation<Bitmap> IsEnabledMessage;

    public GifDrawableTransformation(Transformation<Bitmap> transformation) {
        this.IsEnabledMessage = (Transformation) Preconditions.IsEnabledMessage(transformation);
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<GifDrawable> transform(Context context, Resource<GifDrawable> resource, int i, int i2) {
        GifDrawable gifDrawableFlutterError = resource.FlutterError();
        Resource<Bitmap> bitmapResource = new BitmapResource(gifDrawableFlutterError.IsEnabledMessage.FlutterError.FlutterError, Glide.IsEnabledMessageCompanion(context).ColorUtils);
        Resource<Bitmap> resourceTransform = this.IsEnabledMessage.transform(context, bitmapResource, i, i2);
        if (!bitmapResource.equals(resourceTransform)) {
            bitmapResource.IsEnabledMessage();
        }
        Bitmap bitmapFlutterError = resourceTransform.FlutterError();
        gifDrawableFlutterError.IsEnabledMessage.FlutterError.ColorUtilsCompanion(this.IsEnabledMessage, bitmapFlutterError);
        return resource;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof GifDrawableTransformation) {
            return this.IsEnabledMessage.equals(((GifDrawableTransformation) obj).IsEnabledMessage);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.IsEnabledMessage.updateDiskCacheKey(messageDigest);
    }
}
