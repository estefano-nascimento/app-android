package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes5.dex */
class ImageViewAction extends Action<ImageView> {
    Callback WakelockPlusApiCompanionExternalSyntheticLambda0;

    ImageViewAction(Picasso picasso, ImageView imageView, Request request, int i, int i2, int i3, Drawable drawable, String str, Object obj, Callback callback, boolean z) {
        super(picasso, imageView, request, i, i2, i3, drawable, str, obj, z);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = callback;
    }

    @Override // com.squareup.picasso.Action
    public final void IsEnabledMessage(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        ImageView imageView = (ImageView) this.WakelockPlusApiCodec.get();
        if (imageView == null) {
            return;
        }
        PicassoDrawable.IsEnabledMessage(imageView, this.Messages_gKt.IsEnabledMessageCompanion, bitmap, loadedFrom, this.WakelockPlusApi, this.Messages_gKt.WakelockPlusApiCompanion);
        Callback callback = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (callback != null) {
            callback.ColorUtilsCompanion();
        }
    }

    @Override // com.squareup.picasso.Action
    public final void IsEnabledMessage(Exception exc) {
        ImageView imageView = (ImageView) this.WakelockPlusApiCodec.get();
        if (imageView == null) {
            return;
        }
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        if (this.ColorUtils != 0) {
            imageView.setImageResource(this.ColorUtils);
        } else if (this.ColorUtilsCompanion != null) {
            imageView.setImageDrawable(this.ColorUtilsCompanion);
        }
        Callback callback = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (callback != null) {
            callback.IsEnabledMessage(exc);
        }
    }

    @Override // com.squareup.picasso.Action
    final void FlutterError() {
        super.FlutterError();
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        }
    }
}
