package com.jakewharton.rxbinding2.view;

import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_ViewLayoutChangeEvent extends ViewLayoutChangeEvent {
    private final int ColorUtils;
    private final int ColorUtilsCompanion;
    private final int FlutterError;
    private final int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private final int ToggleMessage;
    private final int ToggleMessageCompanion;
    private final View WakelockPlusApi;
    private final int WakelockPlusApiCompanion;

    AutoValue_ViewLayoutChangeEvent(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (view == null) {
            throw new NullPointerException("Null view");
        }
        this.WakelockPlusApi = view;
        this.IsEnabledMessage = i;
        this.ToggleMessageCompanion = i2;
        this.WakelockPlusApiCompanion = i3;
        this.IsEnabledMessageCompanion = i4;
        this.ColorUtilsCompanion = i5;
        this.ToggleMessage = i6;
        this.ColorUtils = i7;
        this.FlutterError = i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewLayoutChangeEvent{view=");
        sb.append(this.WakelockPlusApi);
        sb.append(", left=");
        sb.append(this.IsEnabledMessage);
        sb.append(", top=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", right=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", bottom=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", oldLeft=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", oldTop=");
        sb.append(this.ToggleMessage);
        sb.append(", oldRight=");
        sb.append(this.ColorUtils);
        sb.append(", oldBottom=");
        sb.append(this.FlutterError);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ViewLayoutChangeEvent)) {
            return false;
        }
        ViewLayoutChangeEvent viewLayoutChangeEvent = (ViewLayoutChangeEvent) obj;
        return this.WakelockPlusApi.equals(viewLayoutChangeEvent.WakelockPlusApi()) && this.IsEnabledMessage == viewLayoutChangeEvent.IsEnabledMessage() && this.ToggleMessageCompanion == viewLayoutChangeEvent.ToggleMessageCompanion() && this.WakelockPlusApiCompanion == viewLayoutChangeEvent.Messages_gKt() && this.IsEnabledMessageCompanion == viewLayoutChangeEvent.ColorUtils() && this.ColorUtilsCompanion == viewLayoutChangeEvent.FlutterError() && this.ToggleMessage == viewLayoutChangeEvent.ToggleMessage() && this.ColorUtils == viewLayoutChangeEvent.ColorUtilsCompanion() && this.FlutterError == viewLayoutChangeEvent.IsEnabledMessageCompanion();
    }

    public final int hashCode() {
        return ((((((((((((((((this.WakelockPlusApi.hashCode() ^ 1000003) * 1000003) ^ this.IsEnabledMessage) * 1000003) ^ this.ToggleMessageCompanion) * 1000003) ^ this.WakelockPlusApiCompanion) * 1000003) ^ this.IsEnabledMessageCompanion) * 1000003) ^ this.ColorUtilsCompanion) * 1000003) ^ this.ToggleMessage) * 1000003) ^ this.ColorUtils) * 1000003) ^ this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewLayoutChangeEvent
    public final View WakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewLayoutChangeEvent
    public final int ToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewLayoutChangeEvent
    public final int Messages_gKt() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewLayoutChangeEvent
    public final int ToggleMessage() {
        return this.ToggleMessage;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewLayoutChangeEvent
    public final int ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewLayoutChangeEvent
    public final int FlutterError() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewLayoutChangeEvent
    public final int IsEnabledMessageCompanion() {
        return this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewLayoutChangeEvent
    public final int IsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewLayoutChangeEvent
    public final int ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }
}
