package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class BitmapImageViewTarget extends ImageViewTarget<Bitmap> {
    @Override // com.bumptech.glide.request.target.ImageViewTarget
    protected final /* synthetic */ void ColorUtils(Bitmap bitmap) {
        ((ImageView) this.IsEnabledMessage).setImageBitmap(bitmap);
    }

    public BitmapImageViewTarget(ImageView imageView) {
        super(imageView);
    }
}
