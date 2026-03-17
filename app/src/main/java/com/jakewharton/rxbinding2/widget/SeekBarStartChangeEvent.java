package com.jakewharton.rxbinding2.widget;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SeekBarStartChangeEvent extends SeekBarChangeEvent {
    public static SeekBarStartChangeEvent FlutterError(SeekBar seekBar) {
        return new AutoValue_SeekBarStartChangeEvent(seekBar);
    }

    SeekBarStartChangeEvent() {
    }
}
