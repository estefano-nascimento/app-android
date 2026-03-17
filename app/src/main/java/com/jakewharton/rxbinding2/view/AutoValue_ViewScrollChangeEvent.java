package com.jakewharton.rxbinding2.view;

import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_ViewScrollChangeEvent extends ViewScrollChangeEvent {
    private final int ColorUtils;
    private final View ColorUtilsCompanion;
    private final int FlutterError;
    private final int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    AutoValue_ViewScrollChangeEvent(View view, int i, int i2, int i3, int i4) {
        if (view == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessage = i;
        this.ColorUtils = i2;
        this.FlutterError = i3;
        this.IsEnabledMessageCompanion = i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewScrollChangeEvent{view=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", scrollX=");
        sb.append(this.IsEnabledMessage);
        sb.append(", scrollY=");
        sb.append(this.ColorUtils);
        sb.append(", oldScrollX=");
        sb.append(this.FlutterError);
        sb.append(", oldScrollY=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ViewScrollChangeEvent)) {
            return false;
        }
        ViewScrollChangeEvent viewScrollChangeEvent = (ViewScrollChangeEvent) obj;
        return this.ColorUtilsCompanion.equals(viewScrollChangeEvent.IsEnabledMessage()) && this.IsEnabledMessage == viewScrollChangeEvent.FlutterError() && this.ColorUtils == viewScrollChangeEvent.IsEnabledMessageCompanion() && this.FlutterError == viewScrollChangeEvent.ColorUtils() && this.IsEnabledMessageCompanion == viewScrollChangeEvent.ColorUtilsCompanion();
    }

    public final int hashCode() {
        return ((((((((this.ColorUtilsCompanion.hashCode() ^ 1000003) * 1000003) ^ this.IsEnabledMessage) * 1000003) ^ this.ColorUtils) * 1000003) ^ this.FlutterError) * 1000003) ^ this.IsEnabledMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewScrollChangeEvent
    public final View IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewScrollChangeEvent
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewScrollChangeEvent
    public final int FlutterError() {
        return this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewScrollChangeEvent
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewScrollChangeEvent
    public final int ColorUtils() {
        return this.FlutterError;
    }
}
