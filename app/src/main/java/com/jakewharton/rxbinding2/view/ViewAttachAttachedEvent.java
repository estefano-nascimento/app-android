package com.jakewharton.rxbinding2.view;

import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ViewAttachAttachedEvent extends ViewAttachEvent {
    public static ViewAttachAttachedEvent IsEnabledMessageCompanion(View view) {
        return new AutoValue_ViewAttachAttachedEvent(view);
    }

    ViewAttachAttachedEvent() {
    }
}
