package com.jakewharton.rxbinding2.widget;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_SeekBarStopChangeEvent extends SeekBarStopChangeEvent {
    private final SeekBar ColorUtilsCompanion;

    AutoValue_SeekBarStopChangeEvent(SeekBar seekBar) {
        if (seekBar == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtilsCompanion = seekBar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeekBarStopChangeEvent{view=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SeekBarStopChangeEvent) {
            return this.ColorUtilsCompanion.equals(((SeekBarStopChangeEvent) obj).IsEnabledMessageCompanion());
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode() ^ 1000003;
    }

    @Override // com.jakewharton.rxbinding2.widget.SeekBarChangeEvent
    public final SeekBar IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
