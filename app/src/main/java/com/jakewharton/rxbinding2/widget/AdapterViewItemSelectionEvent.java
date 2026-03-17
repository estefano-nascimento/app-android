package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AdapterViewItemSelectionEvent extends AdapterViewSelectionEvent {
    public abstract long FlutterError();

    public abstract int IsEnabledMessage();

    public abstract View IsEnabledMessageCompanion();

    public static AdapterViewSelectionEvent IsEnabledMessageCompanion(AdapterView<?> adapterView, View view, int i, long j) {
        return new AutoValue_AdapterViewItemSelectionEvent(adapterView, view, i, j);
    }

    AdapterViewItemSelectionEvent() {
    }
}
