package com.jakewharton.rxbinding2.widget;

import android.widget.AdapterView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AdapterViewNothingSelectionEvent extends AdapterViewSelectionEvent {
    public static AdapterViewSelectionEvent IsEnabledMessageCompanion(AdapterView<?> adapterView) {
        return new AutoValue_AdapterViewNothingSelectionEvent(adapterView);
    }

    AdapterViewNothingSelectionEvent() {
    }
}
