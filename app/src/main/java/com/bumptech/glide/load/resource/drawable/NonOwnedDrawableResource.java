package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: classes4.dex */
public final class NonOwnedDrawableResource extends DrawableResource<Drawable> {
    @Override // com.bumptech.glide.load.engine.Resource
    public final void IsEnabledMessage() {
    }

    public static Resource<Drawable> IsEnabledMessageCompanion(Drawable drawable) {
        if (drawable != null) {
            return new NonOwnedDrawableResource(drawable);
        }
        return null;
    }

    private NonOwnedDrawableResource(Drawable drawable) {
        super(drawable);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Class<Drawable> ColorUtilsCompanion() {
        return this.IsEnabledMessage.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int IsEnabledMessageCompanion() {
        return Math.max(1, this.IsEnabledMessage.getIntrinsicWidth() * this.IsEnabledMessage.getIntrinsicHeight() * 4);
    }
}
