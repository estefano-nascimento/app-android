package com.jakewharton.rxbinding2.view;

import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ViewScrollChangeEvent {
    public abstract int ColorUtils();

    public abstract int ColorUtilsCompanion();

    public abstract int FlutterError();

    public abstract View IsEnabledMessage();

    public abstract int IsEnabledMessageCompanion();

    public static ViewScrollChangeEvent IsEnabledMessageCompanion(View view, int i, int i2, int i3, int i4) {
        return new AutoValue_ViewScrollChangeEvent(view, i, i2, i3, i4);
    }

    ViewScrollChangeEvent() {
    }
}
