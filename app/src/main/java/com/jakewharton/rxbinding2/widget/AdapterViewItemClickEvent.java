package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AdapterViewItemClickEvent {
    public abstract int ColorUtilsCompanion();

    public abstract View FlutterError();

    public abstract AdapterView<?> IsEnabledMessage();

    public abstract long IsEnabledMessageCompanion();

    public static AdapterViewItemClickEvent ColorUtils(AdapterView<?> adapterView, View view, int i, long j) {
        return new AutoValue_AdapterViewItemClickEvent(adapterView, view, i, j);
    }

    AdapterViewItemClickEvent() {
    }
}
