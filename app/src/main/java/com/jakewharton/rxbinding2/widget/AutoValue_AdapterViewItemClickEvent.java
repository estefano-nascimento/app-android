package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_AdapterViewItemClickEvent extends AdapterViewItemClickEvent {
    private final long ColorUtils;
    private final View ColorUtilsCompanion;
    private final AdapterView<?> FlutterError;
    private final int IsEnabledMessage;

    AutoValue_AdapterViewItemClickEvent(AdapterView<?> adapterView, View view, int i, long j) {
        if (adapterView == null) {
            throw new NullPointerException("Null view");
        }
        this.FlutterError = adapterView;
        if (view == null) {
            throw new NullPointerException("Null clickedView");
        }
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessage = i;
        this.ColorUtils = j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdapterViewItemClickEvent{view=");
        sb.append(this.FlutterError);
        sb.append(", clickedView=");
        sb.append(this.ColorUtilsCompanion);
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
        if (!(obj instanceof AdapterViewItemClickEvent)) {
            return false;
        }
        AdapterViewItemClickEvent adapterViewItemClickEvent = (AdapterViewItemClickEvent) obj;
        return this.FlutterError.equals(adapterViewItemClickEvent.IsEnabledMessage()) && this.ColorUtilsCompanion.equals(adapterViewItemClickEvent.FlutterError()) && this.IsEnabledMessage == adapterViewItemClickEvent.ColorUtilsCompanion() && this.ColorUtils == adapterViewItemClickEvent.IsEnabledMessageCompanion();
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        int i = this.IsEnabledMessage;
        long j = this.ColorUtils;
        return ((((((iHashCode ^ 1000003) * 1000003) ^ iHashCode2) * 1000003) ^ i) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemClickEvent
    public final AdapterView<?> IsEnabledMessage() {
        return this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemClickEvent
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemClickEvent
    public final long IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.widget.AdapterViewItemClickEvent
    public final View FlutterError() {
        return this.ColorUtilsCompanion;
    }
}
