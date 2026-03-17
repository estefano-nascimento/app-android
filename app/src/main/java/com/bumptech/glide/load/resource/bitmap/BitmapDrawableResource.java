package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.drawable.DrawableResource;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public class BitmapDrawableResource extends DrawableResource<BitmapDrawable> implements Initializable {
    private final BitmapPool IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.load.engine.Resource
    public final Class<BitmapDrawable> ColorUtilsCompanion() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int IsEnabledMessageCompanion() {
        return Util.IsEnabledMessage(((BitmapDrawable) this.IsEnabledMessage).getBitmap());
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final void IsEnabledMessage() {
        this.IsEnabledMessageCompanion.FlutterError(((BitmapDrawable) this.IsEnabledMessage).getBitmap());
    }

    @Override // com.bumptech.glide.load.resource.drawable.DrawableResource, com.bumptech.glide.load.engine.Initializable
    public final void ColorUtils() {
        ((BitmapDrawable) this.IsEnabledMessage).getBitmap().prepareToDraw();
    }
}
