package com.jakewharton.rxbinding2.widget;

import android.widget.TextView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_TextViewBeforeTextChangeEvent extends TextViewBeforeTextChangeEvent {
    private final CharSequence ColorUtils;
    private final int ColorUtilsCompanion;
    private final int FlutterError;
    private final int IsEnabledMessage;
    private final TextView IsEnabledMessageCompanion;

    AutoValue_TextViewBeforeTextChangeEvent(TextView textView, CharSequence charSequence, int i, int i2, int i3) {
        if (textView == null) {
            throw new NullPointerException("Null view");
        }
        this.IsEnabledMessageCompanion = textView;
        if (charSequence == null) {
            throw new NullPointerException("Null text");
        }
        this.ColorUtils = charSequence;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = i2;
        this.FlutterError = i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextViewBeforeTextChangeEvent{view=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", text=");
        sb.append((Object) this.ColorUtils);
        sb.append(", start=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", count=");
        sb.append(this.IsEnabledMessage);
        sb.append(", after=");
        sb.append(this.FlutterError);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextViewBeforeTextChangeEvent)) {
            return false;
        }
        TextViewBeforeTextChangeEvent textViewBeforeTextChangeEvent = (TextViewBeforeTextChangeEvent) obj;
        return this.IsEnabledMessageCompanion.equals(textViewBeforeTextChangeEvent.ColorUtils()) && this.ColorUtils.equals(textViewBeforeTextChangeEvent.IsEnabledMessageCompanion()) && this.ColorUtilsCompanion == textViewBeforeTextChangeEvent.IsEnabledMessage() && this.IsEnabledMessage == textViewBeforeTextChangeEvent.ColorUtilsCompanion() && this.FlutterError == textViewBeforeTextChangeEvent.FlutterError();
    }

    public final int hashCode() {
        return ((((((((this.IsEnabledMessageCompanion.hashCode() ^ 1000003) * 1000003) ^ this.ColorUtils.hashCode()) * 1000003) ^ this.ColorUtilsCompanion) * 1000003) ^ this.IsEnabledMessage) * 1000003) ^ this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewBeforeTextChangeEvent
    public final TextView ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewBeforeTextChangeEvent
    public final CharSequence IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewBeforeTextChangeEvent
    public final int IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewBeforeTextChangeEvent
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewBeforeTextChangeEvent
    public final int FlutterError() {
        return this.FlutterError;
    }
}
