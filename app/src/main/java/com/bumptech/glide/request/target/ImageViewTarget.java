package com.bumptech.glide.request.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ImageViewTarget<Z> extends ViewTarget<ImageView, Z> implements Transition.ViewAdapter {
    private Animatable IsEnabledMessageCompanion;

    protected abstract void ColorUtils(Z z);

    public ImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Override // com.bumptech.glide.request.transition.Transition.ViewAdapter
    public final Drawable IsEnabledMessageCompanion() {
        return ((ImageView) this.IsEnabledMessage).getDrawable();
    }

    @Override // com.bumptech.glide.request.transition.Transition.ViewAdapter
    public final void IsEnabledMessageCompanion(Drawable drawable) {
        ((ImageView) this.IsEnabledMessage).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(Drawable drawable) {
        super.ColorUtilsCompanion(drawable);
        IsEnabledMessage((Object) null);
        ((ImageView) this.IsEnabledMessage).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public final void IsEnabledMessage(Drawable drawable) {
        super.IsEnabledMessage(drawable);
        IsEnabledMessage((Object) null);
        ((ImageView) this.IsEnabledMessage).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public final void ColorUtils(Drawable drawable) {
        super.ColorUtils(drawable);
        Animatable animatable = this.IsEnabledMessageCompanion;
        if (animatable != null) {
            animatable.stop();
        }
        IsEnabledMessage((Object) null);
        ((ImageView) this.IsEnabledMessage).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(Z z, Transition<? super Z> transition) {
        if (transition == null || !transition.ColorUtilsCompanion(z, this)) {
            IsEnabledMessage(z);
        } else {
            if (!(z instanceof Animatable)) {
                this.IsEnabledMessageCompanion = null;
                return;
            }
            Animatable animatable = (Animatable) z;
            this.IsEnabledMessageCompanion = animatable;
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    public final void IsEnabledMessage() {
        Animatable animatable = this.IsEnabledMessageCompanion;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    public final void FlutterError() {
        Animatable animatable = this.IsEnabledMessageCompanion;
        if (animatable != null) {
            animatable.stop();
        }
    }

    private void IsEnabledMessage(Z z) {
        ColorUtils(z);
        if (!(z instanceof Animatable)) {
            this.IsEnabledMessageCompanion = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.IsEnabledMessageCompanion = animatable;
        animatable.start();
    }
}
