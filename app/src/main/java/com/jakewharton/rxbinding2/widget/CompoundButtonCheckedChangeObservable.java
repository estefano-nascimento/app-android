package com.jakewharton.rxbinding2.widget;

import android.widget.CompoundButton;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class CompoundButtonCheckedChangeObservable extends InitialValueObservable<Boolean> {
    private final CompoundButton FlutterError;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ Boolean ColorUtils() {
        return Boolean.valueOf(this.FlutterError.isChecked());
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super Boolean> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.setOnCheckedChangeListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements CompoundButton.OnCheckedChangeListener {
        private final Observer<? super Boolean> ColorUtils;
        private final CompoundButton IsEnabledMessageCompanion;

        Listener(CompoundButton compoundButton, Observer<? super Boolean> observer) {
            this.IsEnabledMessageCompanion = compoundButton;
            this.ColorUtils = observer;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtils.onNext(Boolean.valueOf(z));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessageCompanion.setOnCheckedChangeListener(null);
        }
    }
}
