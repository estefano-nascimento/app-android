package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class BitmapDrawableDecoder<DataType> implements ResourceDecoder<DataType, BitmapDrawable> {
    private final Resources IsEnabledMessage;
    private final ResourceDecoder<DataType, Bitmap> IsEnabledMessageCompanion;

    public BitmapDrawableDecoder(Resources resources, ResourceDecoder<DataType, Bitmap> resourceDecoder) {
        this.IsEnabledMessage = (Resources) Preconditions.IsEnabledMessage(resources);
        this.IsEnabledMessageCompanion = (ResourceDecoder) Preconditions.IsEnabledMessage(resourceDecoder);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final boolean IsEnabledMessageCompanion(DataType datatype, Options options) throws IOException {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(datatype, options);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final Resource<BitmapDrawable> IsEnabledMessageCompanion(DataType datatype, int i, int i2, Options options) throws IOException {
        return LazyBitmapDrawableResource.IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(datatype, i, i2, options));
    }
}
