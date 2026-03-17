package com.jakewharton.rxbinding2.widget;

import android.widget.RatingBar;

/* JADX INFO: loaded from: classes10.dex */
public abstract class RatingBarChangeEvent {
    public abstract RatingBar FlutterError();

    public abstract float IsEnabledMessage();

    public abstract boolean IsEnabledMessageCompanion();

    public static RatingBarChangeEvent ColorUtilsCompanion(RatingBar ratingBar, float f, boolean z) {
        return new AutoValue_RatingBarChangeEvent(ratingBar, f, z);
    }

    RatingBarChangeEvent() {
    }
}
