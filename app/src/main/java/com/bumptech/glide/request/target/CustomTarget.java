package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CustomTarget<T> implements Target<T> {
    private final int ColorUtilsCompanion;
    private final int FlutterError;
    private Request IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void ColorUtils() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtils(SizeReadyCallback sizeReadyCallback) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void FlutterError() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void IsEnabledMessage() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void IsEnabledMessage(Drawable drawable) {
    }

    public CustomTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public CustomTarget(int i, int i2) {
        if (Util.IsEnabledMessageCompanion(i, i2)) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = i2;
        } else {
            StringBuilder sb = new StringBuilder("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ");
            sb.append(i);
            sb.append(" and height: ");
            sb.append(i2);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(SizeReadyCallback sizeReadyCallback) {
        sizeReadyCallback.ColorUtilsCompanion(this.ColorUtilsCompanion, this.FlutterError);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void IsEnabledMessageCompanion(Request request) {
        this.IsEnabledMessageCompanion = request;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final Request ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
