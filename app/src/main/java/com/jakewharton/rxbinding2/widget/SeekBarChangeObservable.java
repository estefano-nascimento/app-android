package com.jakewharton.rxbinding2.widget;

import android.widget.SeekBar;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SeekBarChangeObservable extends InitialValueObservable<Integer> {
    private final SeekBar FlutterError;
    private final Boolean IsEnabledMessageCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ Integer ColorUtils() {
        return Integer.valueOf(this.FlutterError.getProgress());
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super Integer> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, this.IsEnabledMessageCompanion, observer);
            this.FlutterError.setOnSeekBarChangeListener(listener);
            observer.onSubscribe(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements SeekBar.OnSeekBarChangeListener {
        private final Boolean ColorUtils;
        private final Observer<? super Integer> ColorUtilsCompanion;
        private final SeekBar FlutterError;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }

        Listener(SeekBar seekBar, Boolean bool, Observer<? super Integer> observer) {
            this.FlutterError = seekBar;
            this.ColorUtils = bool;
            this.ColorUtilsCompanion = observer;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (isDisposed()) {
                return;
            }
            Boolean bool = this.ColorUtils;
            if (bool == null || bool.booleanValue() == z) {
                this.ColorUtilsCompanion.onNext(Integer.valueOf(i));
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnSeekBarChangeListener(null);
        }
    }
}
