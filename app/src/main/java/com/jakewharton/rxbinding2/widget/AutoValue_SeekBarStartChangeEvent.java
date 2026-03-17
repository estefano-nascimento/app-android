package com.jakewharton.rxbinding2.widget;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_SeekBarStartChangeEvent extends SeekBarStartChangeEvent {
    private final SeekBar ColorUtils;

    AutoValue_SeekBarStartChangeEvent(SeekBar seekBar) {
        if (seekBar == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtils = seekBar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeekBarStartChangeEvent{view=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SeekBarStartChangeEvent) {
            return this.ColorUtils.equals(((SeekBarStartChangeEvent) obj).IsEnabledMessageCompanion());
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode() ^ 1000003;
    }

    @Override // com.jakewharton.rxbinding2.widget.SeekBarChangeEvent
    public final SeekBar IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }
}
