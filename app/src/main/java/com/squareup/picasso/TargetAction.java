package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes5.dex */
final class TargetAction extends Action<Target> {
    TargetAction(Picasso picasso, Target target, Request request, int i, int i2, Drawable drawable, String str, Object obj, int i3) {
        super(picasso, target, request, i, i2, i3, drawable, str, obj, false);
    }

    @Override // com.squareup.picasso.Action
    final void IsEnabledMessage(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        Target targetColorUtils = ColorUtils();
        if (targetColorUtils != null) {
            targetColorUtils.IsEnabledMessage(bitmap);
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Target callback must not recycle bitmap!");
            }
        }
    }

    @Override // com.squareup.picasso.Action
    final void IsEnabledMessage(Exception exc) {
        Target targetColorUtils = ColorUtils();
        if (targetColorUtils != null) {
            if (this.ColorUtils != 0) {
                targetColorUtils.IsEnabledMessageCompanion(exc, this.Messages_gKt.IsEnabledMessageCompanion.getResources().getDrawable(this.ColorUtils));
            } else {
                targetColorUtils.IsEnabledMessageCompanion(exc, this.ColorUtilsCompanion);
            }
        }
    }
}
