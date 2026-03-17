package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class LazyBitmapDrawableResource implements Resource<BitmapDrawable>, Initializable {
    private final Resource<Bitmap> ColorUtilsCompanion;
    private final Resources IsEnabledMessageCompanion;

    public static Resource<BitmapDrawable> IsEnabledMessage(Resources resources, Resource<Bitmap> resource) {
        if (resource == null) {
            return null;
        }
        return new LazyBitmapDrawableResource(resources, resource);
    }

    private LazyBitmapDrawableResource(Resources resources, Resource<Bitmap> resource) {
        this.IsEnabledMessageCompanion = (Resources) Preconditions.IsEnabledMessage(resources);
        this.ColorUtilsCompanion = (Resource) Preconditions.IsEnabledMessage(resource);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Class<BitmapDrawable> ColorUtilsCompanion() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final void IsEnabledMessage() {
        this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    public final void ColorUtils() {
        Resource<Bitmap> resource = this.ColorUtilsCompanion;
        if (resource instanceof Initializable) {
            ((Initializable) resource).ColorUtils();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final /* synthetic */ BitmapDrawable FlutterError() {
        return new BitmapDrawable(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.FlutterError());
    }
}
