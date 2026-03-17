package com.bumptech.glide.load.resource.transcode;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.LazyBitmapDrawableResource;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class BitmapDrawableTranscoder implements ResourceTranscoder<Bitmap, BitmapDrawable> {
    private final Resources ColorUtils;

    public BitmapDrawableTranscoder(Resources resources) {
        this.ColorUtils = (Resources) Preconditions.IsEnabledMessage(resources);
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public final Resource<BitmapDrawable> IsEnabledMessage(Resource<Bitmap> resource, Options options) {
        return LazyBitmapDrawableResource.IsEnabledMessage(this.ColorUtils, resource);
    }
}
