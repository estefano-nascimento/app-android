package com.jakewharton.rxbinding2.view;

import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ViewAttachDetachedEvent extends ViewAttachEvent {
    public static ViewAttachDetachedEvent IsEnabledMessage(View view) {
        return new AutoValue_ViewAttachDetachedEvent(view);
    }

    ViewAttachDetachedEvent() {
    }
}
