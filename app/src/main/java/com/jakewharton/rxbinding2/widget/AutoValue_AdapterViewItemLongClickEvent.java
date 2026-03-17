package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_AdapterViewItemLongClickEvent extends AdapterViewItemLongClickEvent {
    private final int ColorUtils;
    private final View ColorUtilsCompanion;
    private final AdapterView<?> FlutterError;
    private final long IsEnabledMessageCompanion;

    AutoValue_AdapterViewItemLongClickEvent(AdapterView<?> adapterView, View view, int i, long j) {
        if (adapterView == null) {
            throw new NullPointerException("Null view");
        }
        this.FlutterError = adapterView;
        if (view == null) {
            throw new NullPointerException("Null clickedView");
        }
        this.ColorUtilsCompanion = view;
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdapterViewItemLongClickEvent{view=");
        sb.append(this.FlutterError);
        sb.append(", clickedView=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", position=");
        sb.append(this.ColorUtils);
        sb.append(", id=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdapterViewItemLongClickEvent)) {
            return false;
        }
        AdapterViewItemLongClickEvent adapterViewItemLongClickEvent = (AdapterViewItemLongClickEvent) obj;
        return this.FlutterError.equals(adapterViewItemLongClickEvent.IsEnabledMessageCompanion()) && this.ColorUtilsCompanion.equals(adapterViewItemLongClickEvent.FlutterError()) && this.ColorUtils == adapterViewItemLongClickEvent.ColorUtilsCompanion() && this.IsEnabledMessageCompanion == adapterViewItemLongClickEvent.ColorUtils();
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        int i = this.ColorUtils;
        long j = this.IsEnabledMessageCompanion;
        return ((((((iHashCode ^ 1000003) * 1000003) ^ iHashCode2) * 1000003) ^ i) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemLongClickEvent
    public final AdapterView<?> IsEnabledMessageCompanion() {
        return this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemLongClickEvent
    public final int ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemLongClickEvent
    public final long ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemLongClickEvent
    public final View FlutterError() {
        return this.ColorUtilsCompanion;
    }
}
