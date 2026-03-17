package com.jakewharton.rxbinding2.widget;

import android.widget.TextView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_TextViewTextChangeEvent extends TextViewTextChangeEvent {
    private final int ColorUtils;
    private final TextView ColorUtilsCompanion;
    private final CharSequence FlutterError;
    private final int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    AutoValue_TextViewTextChangeEvent(TextView textView, CharSequence charSequence, int i, int i2, int i3) {
        if (textView == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtilsCompanion = textView;
        if (charSequence == null) {
            throw new NullPointerException("Null text");
        }
        this.FlutterError = charSequence;
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = i2;
        this.IsEnabledMessage = i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextViewTextChangeEvent{view=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", text=");
        sb.append((Object) this.FlutterError);
        sb.append(", start=");
        sb.append(this.ColorUtils);
        sb.append(", before=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", count=");
        sb.append(this.IsEnabledMessage);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextViewTextChangeEvent)) {
            return false;
        }
        TextViewTextChangeEvent textViewTextChangeEvent = (TextViewTextChangeEvent) obj;
        return this.ColorUtilsCompanion.equals(textViewTextChangeEvent.FlutterError()) && this.FlutterError.equals(textViewTextChangeEvent.IsEnabledMessageCompanion()) && this.ColorUtils == textViewTextChangeEvent.ColorUtils() && this.IsEnabledMessageCompanion == textViewTextChangeEvent.ColorUtilsCompanion() && this.IsEnabledMessage == textViewTextChangeEvent.IsEnabledMessage();
    }

    public final int hashCode() {
        return ((((((((this.ColorUtilsCompanion.hashCode() ^ 1000003) * 1000003) ^ this.FlutterError.hashCode()) * 1000003) ^ this.ColorUtils) * 1000003) ^ this.IsEnabledMessageCompanion) * 1000003) ^ this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewTextChangeEvent
    public final TextView FlutterError() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewTextChangeEvent
    public final CharSequence IsEnabledMessageCompanion() {
        return this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewTextChangeEvent
    public final int ColorUtils() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewTextChangeEvent
    public final int IsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewTextChangeEvent
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
