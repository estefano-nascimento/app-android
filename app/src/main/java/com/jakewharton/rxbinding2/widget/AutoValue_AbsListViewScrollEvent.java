package com.jakewharton.rxbinding2.widget;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_AbsListViewScrollEvent extends AbsListViewScrollEvent {
    private final int ColorUtils;
    private final int ColorUtilsCompanion;
    private final int FlutterError;
    private final AbsListView IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    AutoValue_AbsListViewScrollEvent(AbsListView absListView, int i, int i2, int i3, int i4) {
        if (absListView == null) {
            throw new NullPointerException("Null view");
        }
        this.IsEnabledMessage = absListView;
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = i2;
        this.FlutterError = i3;
        this.ColorUtilsCompanion = i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AbsListViewScrollEvent{view=");
        sb.append(this.IsEnabledMessage);
        sb.append(", scrollState=");
        sb.append(this.ColorUtils);
        sb.append(", firstVisibleItem=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", visibleItemCount=");
        sb.append(this.FlutterError);
        sb.append(", totalItemCount=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbsListViewScrollEvent)) {
            return false;
        }
        AbsListViewScrollEvent absListViewScrollEvent = (AbsListViewScrollEvent) obj;
        return this.IsEnabledMessage.equals(absListViewScrollEvent.ColorUtils()) && this.ColorUtils == absListViewScrollEvent.ColorUtilsCompanion() && this.IsEnabledMessageCompanion == absListViewScrollEvent.IsEnabledMessageCompanion() && this.FlutterError == absListViewScrollEvent.IsEnabledMessage() && this.ColorUtilsCompanion == absListViewScrollEvent.FlutterError();
    }

    public final int hashCode() {
        return ((((((((this.IsEnabledMessage.hashCode() ^ 1000003) * 1000003) ^ this.ColorUtils) * 1000003) ^ this.IsEnabledMessageCompanion) * 1000003) ^ this.FlutterError) * 1000003) ^ this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.AbsListViewScrollEvent
    public final int IsEnabledMessage() {
        return this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.widget.AbsListViewScrollEvent
    public final AbsListView ColorUtils() {
        return this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.widget.AbsListViewScrollEvent
    public final int FlutterError() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.AbsListViewScrollEvent
    public final int ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.widget.AbsListViewScrollEvent
    public final int IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
