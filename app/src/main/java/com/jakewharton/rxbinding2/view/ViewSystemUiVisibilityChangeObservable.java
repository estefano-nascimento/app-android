package com.jakewharton.rxbinding2.view;

import android.view.View;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewSystemUiVisibilityChangeObservable extends Observable<Integer> {
    private final View FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Integer> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.setOnSystemUiVisibilityChangeListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnSystemUiVisibilityChangeListener {
        private final Observer<? super Integer> ColorUtilsCompanion;
        private final View IsEnabledMessageCompanion;

        Listener(View view, Observer<? super Integer> observer) {
            this.IsEnabledMessageCompanion = view;
            this.ColorUtilsCompanion = observer;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public final void onSystemUiVisibilityChange(int i) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onNext(Integer.valueOf(i));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessageCompanion.setOnSystemUiVisibilityChangeListener(null);
        }
    }
}
