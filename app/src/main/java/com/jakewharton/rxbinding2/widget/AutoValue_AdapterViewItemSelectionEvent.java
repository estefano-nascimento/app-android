package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_AdapterViewItemSelectionEvent extends AdapterViewItemSelectionEvent {
    private final long ColorUtils;
    private final AdapterView<?> FlutterError;
    private final int IsEnabledMessage;
    private final View IsEnabledMessageCompanion;

    AutoValue_AdapterViewItemSelectionEvent(AdapterView<?> adapterView, View view, int i, long j) {
        if (adapterView == null) {
            throw new NullPointerException("Null view");
        }
        this.FlutterError = adapterView;
        if (view == null) {
            throw new NullPointerException("Null selectedView");
        }
        this.IsEnabledMessageCompanion = view;
        this.IsEnabledMessage = i;
        this.ColorUtils = j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdapterViewItemSelectionEvent{view=");
        sb.append(this.FlutterError);
        sb.append(", selectedView=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", position=");
        sb.append(this.IsEnabledMessage);
        sb.append(", id=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdapterViewItemSelectionEvent)) {
            return false;
        }
        AdapterViewItemSelectionEvent adapterViewItemSelectionEvent = (AdapterViewItemSelectionEvent) obj;
        return this.FlutterError.equals(adapterViewItemSelectionEvent.ColorUtils()) && this.IsEnabledMessageCompanion.equals(adapterViewItemSelectionEvent.IsEnabledMessageCompanion()) && this.IsEnabledMessage == adapterViewItemSelectionEvent.IsEnabledMessage() && this.ColorUtils == adapterViewItemSelectionEvent.FlutterError();
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
        int i = this.IsEnabledMessage;
        long j = this.ColorUtils;
        return ((((((iHashCode ^ 1000003) * 1000003) ^ iHashCode2) * 1000003) ^ i) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewSelectionEvent
    public final AdapterView<?> ColorUtils() {
        return this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemSelectionEvent
    public final View IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemSelectionEvent
    public final int IsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemSelectionEvent
    public final long FlutterError() {
        return this.ColorUtils;
    }
}
