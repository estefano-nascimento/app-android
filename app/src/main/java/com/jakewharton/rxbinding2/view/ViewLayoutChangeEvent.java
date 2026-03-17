package com.jakewharton.rxbinding2.view;

import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ViewLayoutChangeEvent {
    public abstract int ColorUtils();

    public abstract int ColorUtilsCompanion();

    public abstract int FlutterError();

    public abstract int IsEnabledMessage();

    public abstract int IsEnabledMessageCompanion();

    public abstract int Messages_gKt();

    public abstract int ToggleMessage();

    public abstract int ToggleMessageCompanion();

    public abstract View WakelockPlusApi();

    public static ViewLayoutChangeEvent FlutterError(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return new AutoValue_ViewLayoutChangeEvent(view, i, i2, i3, i4, i5, i6, i7, i8);
    }

    ViewLayoutChangeEvent() {
    }
}
