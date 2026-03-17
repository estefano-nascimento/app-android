package com.jakewharton.rxbinding2.widget;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SeekBarProgressChangeEvent extends SeekBarChangeEvent {
    public abstract int ColorUtils();

    public abstract boolean IsEnabledMessage();

    public static SeekBarProgressChangeEvent ColorUtils(SeekBar seekBar, int i, boolean z) {
        return new AutoValue_SeekBarProgressChangeEvent(seekBar, i, z);
    }

    SeekBarProgressChangeEvent() {
    }
}
