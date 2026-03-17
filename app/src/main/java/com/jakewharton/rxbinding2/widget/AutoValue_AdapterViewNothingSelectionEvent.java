package com.jakewharton.rxbinding2.widget;

import android.widget.AdapterView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_AdapterViewNothingSelectionEvent extends AdapterViewNothingSelectionEvent {
    private final AdapterView<?> IsEnabledMessageCompanion;

    AutoValue_AdapterViewNothingSelectionEvent(AdapterView<?> adapterView) {
        if (adapterView == null) {
            throw new NullPointerException("Null view");
        }
        this.IsEnabledMessageCompanion = adapterView;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdapterViewNothingSelectionEvent{view=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AdapterViewNothingSelectionEvent) {
            return this.IsEnabledMessageCompanion.equals(((AdapterViewNothingSelectionEvent) obj).ColorUtils());
        }
        return false;
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode() ^ 1000003;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewSelectionEvent
    public final AdapterView<?> ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }
}
