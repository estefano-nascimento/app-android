package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes4.dex */
public interface Target<R> extends LifecycleListener {
    void ColorUtils(Drawable drawable);

    void ColorUtils(SizeReadyCallback sizeReadyCallback);

    Request ColorUtilsCompanion();

    void ColorUtilsCompanion(Drawable drawable);

    void ColorUtilsCompanion(SizeReadyCallback sizeReadyCallback);

    void ColorUtilsCompanion(R r, Transition<? super R> transition);

    void IsEnabledMessage(Drawable drawable);

    void IsEnabledMessageCompanion(Request request);
}
