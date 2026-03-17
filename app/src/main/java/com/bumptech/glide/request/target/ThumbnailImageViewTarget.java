package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes9.dex */
public abstract class ThumbnailImageViewTarget<T> extends ImageViewTarget<T> {
    protected abstract Drawable IsEnabledMessageCompanion(T t);

    @Override // com.bumptech.glide.request.target.ImageViewTarget
    protected final void ColorUtils(T t) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.IsEnabledMessage).getLayoutParams();
        Drawable drawableIsEnabledMessageCompanion = IsEnabledMessageCompanion(t);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            drawableIsEnabledMessageCompanion = new FixedSizeDrawable(drawableIsEnabledMessageCompanion, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.IsEnabledMessage).setImageDrawable(drawableIsEnabledMessageCompanion);
    }
}
