package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.Request;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class BaseTarget<Z> implements Target<Z> {
    private Request FlutterError;

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void ColorUtils() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void ColorUtils(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void ColorUtilsCompanion(Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void FlutterError() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void IsEnabledMessage() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void IsEnabledMessage(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void IsEnabledMessageCompanion(Request request) {
        this.FlutterError = request;
    }

    @Override // com.bumptech.glide.request.target.Target
    public Request ColorUtilsCompanion() {
        return this.FlutterError;
    }
}
