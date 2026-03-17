package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AdapterViewItemLongClickEvent {
    public abstract long ColorUtils();

    public abstract int ColorUtilsCompanion();

    public abstract View FlutterError();

    public abstract AdapterView<?> IsEnabledMessageCompanion();

    public static AdapterViewItemLongClickEvent IsEnabledMessage(AdapterView<?> adapterView, View view, int i, long j) {
        return new AutoValue_AdapterViewItemLongClickEvent(adapterView, view, i, j);
    }

    AdapterViewItemLongClickEvent() {
    }
}
