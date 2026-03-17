package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class BitmapDrawableEncoder implements ResourceEncoder<BitmapDrawable> {
    private final BitmapPool ColorUtils;
    private final ResourceEncoder<Bitmap> IsEnabledMessage;

    @Override // com.bumptech.glide.load.Encoder
    public /* synthetic */ boolean encode(Object obj, File file, Options options) {
        return this.IsEnabledMessage.encode((Bitmap) new BitmapResource(((BitmapDrawable) ((Resource) obj).FlutterError()).getBitmap(), this.ColorUtils), file, options);
    }

    public BitmapDrawableEncoder(BitmapPool bitmapPool, ResourceEncoder<Bitmap> resourceEncoder) {
        this.ColorUtils = bitmapPool;
        this.IsEnabledMessage = resourceEncoder;
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    public final EncodeStrategy IsEnabledMessageCompanion(Options options) {
        return this.IsEnabledMessage.IsEnabledMessageCompanion(options);
    }
}
