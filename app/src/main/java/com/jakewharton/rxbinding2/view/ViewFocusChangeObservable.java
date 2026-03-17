package com.jakewharton.rxbinding2.view;

import android.view.View;
import com.jakewharton.rxbinding2.InitialValueObservable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewFocusChangeObservable extends InitialValueObservable<Boolean> {
    private final View FlutterError;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ Boolean ColorUtils() {
        return Boolean.valueOf(this.FlutterError.hasFocus());
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super Boolean> observer) {
        Listener listener = new Listener(this.FlutterError, observer);
        observer.onSubscribe(listener);
        this.FlutterError.setOnFocusChangeListener(listener);
    }

    static final class Listener extends MainThreadDisposable implements View.OnFocusChangeListener {
        private final Observer<? super Boolean> ColorUtils;
        private final View ColorUtilsCompanion;

        Listener(View view, Observer<? super Boolean> observer) {
            this.ColorUtilsCompanion = view;
            this.ColorUtils = observer;
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtils.onNext(Boolean.valueOf(z));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtilsCompanion.setOnFocusChangeListener(null);
        }
    }
}
