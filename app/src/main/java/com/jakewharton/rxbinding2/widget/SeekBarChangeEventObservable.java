package com.jakewharton.rxbinding2.widget;

import android.widget.SeekBar;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SeekBarChangeEventObservable extends InitialValueObservable<SeekBarChangeEvent> {
    private final SeekBar FlutterError;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ SeekBarChangeEvent ColorUtils() {
        SeekBar seekBar = this.FlutterError;
        return SeekBarProgressChangeEvent.ColorUtils(seekBar, seekBar.getProgress(), false);
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super SeekBarChangeEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            this.FlutterError.setOnSeekBarChangeListener(listener);
            observer.onSubscribe(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements SeekBar.OnSeekBarChangeListener {
        private final SeekBar ColorUtils;
        private final Observer<? super SeekBarChangeEvent> FlutterError;

        Listener(SeekBar seekBar, Observer<? super SeekBarChangeEvent> observer) {
            this.ColorUtils = seekBar;
            this.FlutterError = observer;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (isDisposed()) {
                return;
            }
            this.FlutterError.onNext(SeekBarProgressChangeEvent.ColorUtils(seekBar, i, z));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            if (isDisposed()) {
                return;
            }
            this.FlutterError.onNext(SeekBarStartChangeEvent.FlutterError(seekBar));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            if (isDisposed()) {
                return;
            }
            this.FlutterError.onNext(SeekBarStopChangeEvent.IsEnabledMessage(seekBar));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setOnSeekBarChangeListener(null);
        }
    }
}
