package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.load.resource.drawable.NonOwnedDrawableResource;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ResourceBitmapDecoder implements ResourceDecoder<Uri, Bitmap> {
    private final ResourceDrawableDecoder ColorUtils;
    private final BitmapPool IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ Resource<Bitmap> IsEnabledMessageCompanion(Uri uri, int i, int i2, Options options) throws IOException {
        Uri uri2 = uri;
        ResourceDrawableDecoder resourceDrawableDecoder = this.ColorUtils;
        Context contextColorUtilsCompanion = resourceDrawableDecoder.ColorUtilsCompanion(uri2, uri2.getAuthority());
        Resource<Drawable> resourceIsEnabledMessageCompanion = NonOwnedDrawableResource.IsEnabledMessageCompanion(DrawableDecoderCompat.FlutterError(resourceDrawableDecoder.IsEnabledMessage, contextColorUtilsCompanion, ResourceDrawableDecoder.IsEnabledMessageCompanion(contextColorUtilsCompanion, uri2)));
        if (resourceIsEnabledMessageCompanion == null) {
            return null;
        }
        return DrawableToBitmapConverter.IsEnabledMessage(this.IsEnabledMessageCompanion, resourceIsEnabledMessageCompanion.FlutterError(), i, i2);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ boolean IsEnabledMessageCompanion(Uri uri, Options options) throws IOException {
        return "android.resource".equals(uri.getScheme());
    }

    public ResourceBitmapDecoder(ResourceDrawableDecoder resourceDrawableDecoder, BitmapPool bitmapPool) {
        this.ColorUtils = resourceDrawableDecoder;
        this.IsEnabledMessageCompanion = bitmapPool;
    }
}
