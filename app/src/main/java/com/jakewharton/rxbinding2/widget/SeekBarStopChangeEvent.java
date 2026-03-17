package com.jakewharton.rxbinding2.widget;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SeekBarStopChangeEvent extends SeekBarChangeEvent {
    public static SeekBarStopChangeEvent IsEnabledMessage(SeekBar seekBar) {
        return new AutoValue_SeekBarStopChangeEvent(seekBar);
    }

    SeekBarStopChangeEvent() {
    }
}
