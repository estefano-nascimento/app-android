package com.jakewharton.rxbinding2.view;

import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_ViewAttachDetachedEvent extends ViewAttachDetachedEvent {
    private final View ColorUtils;

    AutoValue_ViewAttachDetachedEvent(View view) {
        if (view == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtils = view;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewAttachDetachedEvent{view=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ViewAttachDetachedEvent) {
            return this.ColorUtils.equals(((ViewAttachDetachedEvent) obj).IsEnabledMessageCompanion());
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode() ^ 1000003;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewAttachEvent
    public final View IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }
}
