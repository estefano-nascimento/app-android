package com.jakewharton.rxbinding2.widget;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_SeekBarProgressChangeEvent extends SeekBarProgressChangeEvent {
    private final SeekBar ColorUtilsCompanion;
    private final int FlutterError;
    private final boolean IsEnabledMessage;

    AutoValue_SeekBarProgressChangeEvent(SeekBar seekBar, int i, boolean z) {
        if (seekBar == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtilsCompanion = seekBar;
        this.FlutterError = i;
        this.IsEnabledMessage = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeekBarProgressChangeEvent{view=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", progress=");
        sb.append(this.FlutterError);
        sb.append(", fromUser=");
        sb.append(this.IsEnabledMessage);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeekBarProgressChangeEvent)) {
            return false;
        }
        SeekBarProgressChangeEvent seekBarProgressChangeEvent = (SeekBarProgressChangeEvent) obj;
        return this.ColorUtilsCompanion.equals(seekBarProgressChangeEvent.IsEnabledMessageCompanion()) && this.FlutterError == seekBarProgressChangeEvent.ColorUtils() && this.IsEnabledMessage == seekBarProgressChangeEvent.IsEnabledMessage();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        return ((((iHashCode ^ 1000003) * 1000003) ^ this.FlutterError) * 1000003) ^ (this.IsEnabledMessage ? 1231 : 1237);
    }

    @Override // com.jakewharton.rxbinding2.widget.SeekBarChangeEvent
    public final SeekBar IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.SeekBarProgressChangeEvent
    public final int ColorUtils() {
        return this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.widget.SeekBarProgressChangeEvent
    public final boolean IsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
