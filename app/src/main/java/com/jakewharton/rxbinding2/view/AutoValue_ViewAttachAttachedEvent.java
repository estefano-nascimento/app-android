package com.jakewharton.rxbinding2.view;

import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_ViewAttachAttachedEvent extends ViewAttachAttachedEvent {
    private final View ColorUtilsCompanion;

    AutoValue_ViewAttachAttachedEvent(View view) {
        if (view == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtilsCompanion = view;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewAttachAttachedEvent{view=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ViewAttachAttachedEvent) {
            return this.ColorUtilsCompanion.equals(((ViewAttachAttachedEvent) obj).IsEnabledMessageCompanion());
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode() ^ 1000003;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewAttachEvent
    public final View IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
