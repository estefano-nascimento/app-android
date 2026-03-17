package com.bumptech.glide.load.resource.transcode;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* JADX INFO: loaded from: classes4.dex */
public final class DrawableBytesTranscoder implements ResourceTranscoder<Drawable, byte[]> {
    private final ResourceTranscoder<Bitmap, byte[]> ColorUtils;
    private final BitmapPool FlutterError;
    private final ResourceTranscoder<GifDrawable, byte[]> IsEnabledMessageCompanion;

    public DrawableBytesTranscoder(BitmapPool bitmapPool, ResourceTranscoder<Bitmap, byte[]> resourceTranscoder, ResourceTranscoder<GifDrawable, byte[]> resourceTranscoder2) {
        this.FlutterError = bitmapPool;
        this.ColorUtils = resourceTranscoder;
        this.IsEnabledMessageCompanion = resourceTranscoder2;
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public final Resource<byte[]> IsEnabledMessage(Resource<Drawable> resource, Options options) {
        Drawable drawableFlutterError = resource.FlutterError();
        if (drawableFlutterError instanceof BitmapDrawable) {
            return this.ColorUtils.IsEnabledMessage(BitmapResource.IsEnabledMessage(((BitmapDrawable) drawableFlutterError).getBitmap(), this.FlutterError), options);
        }
        if (drawableFlutterError instanceof GifDrawable) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(resource, options);
        }
        return null;
    }
}
