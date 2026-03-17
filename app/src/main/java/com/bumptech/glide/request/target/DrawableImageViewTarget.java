package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class DrawableImageViewTarget extends ImageViewTarget<Drawable> {
    @Override // com.bumptech.glide.request.target.ImageViewTarget
    protected final /* synthetic */ void ColorUtils(Drawable drawable) {
        ((ImageView) this.IsEnabledMessage).setImageDrawable(drawable);
    }

    public DrawableImageViewTarget(ImageView imageView) {
        super(imageView);
    }
}
