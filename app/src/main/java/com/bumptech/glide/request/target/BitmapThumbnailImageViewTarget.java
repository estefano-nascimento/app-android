package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes9.dex */
public class BitmapThumbnailImageViewTarget extends ThumbnailImageViewTarget<Bitmap> {
    @Override // com.bumptech.glide.request.target.ThumbnailImageViewTarget
    protected final /* synthetic */ Drawable IsEnabledMessageCompanion(Bitmap bitmap) {
        return new BitmapDrawable(((ImageView) this.IsEnabledMessage).getResources(), bitmap);
    }
}
