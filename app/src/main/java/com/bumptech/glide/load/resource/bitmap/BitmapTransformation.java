package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BitmapTransformation implements Transformation<Bitmap> {
    protected abstract Bitmap transform(BitmapPool bitmapPool, Bitmap bitmap, int i, int i2);

    @Override // com.bumptech.glide.load.Transformation
    public final Resource<Bitmap> transform(Context context, Resource<Bitmap> resource, int i, int i2) {
        if (!Util.IsEnabledMessageCompanion(i, i2)) {
            StringBuilder sb = new StringBuilder("Cannot apply transformation on width: ");
            sb.append(i);
            sb.append(" or height: ");
            sb.append(i2);
            sb.append(" less than or equal to zero and not Target.SIZE_ORIGINAL");
            throw new IllegalArgumentException(sb.toString());
        }
        BitmapPool bitmapPool = Glide.IsEnabledMessageCompanion(context).ColorUtils;
        Bitmap bitmapFlutterError = resource.FlutterError();
        if (i == Integer.MIN_VALUE) {
            i = bitmapFlutterError.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmapFlutterError.getHeight();
        }
        Bitmap bitmapTransform = transform(bitmapPool, bitmapFlutterError, i, i2);
        return !bitmapFlutterError.equals(bitmapTransform) ? BitmapResource.IsEnabledMessage(bitmapTransform, bitmapPool) : resource;
    }
}
