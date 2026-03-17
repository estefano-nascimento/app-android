package com.jakewharton.rxbinding2.view;

import android.view.View;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewScrollChangeEventObservable extends Observable<ViewScrollChangeEvent> {
    private final View ColorUtilsCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super ViewScrollChangeEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtilsCompanion, observer);
            observer.onSubscribe(listener);
            this.ColorUtilsCompanion.setOnScrollChangeListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnScrollChangeListener {
        private final View ColorUtils;
        private final Observer<? super ViewScrollChangeEvent> IsEnabledMessageCompanion;

        Listener(View view, Observer<? super ViewScrollChangeEvent> observer) {
            this.ColorUtils = view;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // android.view.View.OnScrollChangeListener
        public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessageCompanion.onNext(ViewScrollChangeEvent.IsEnabledMessageCompanion(view, i, i2, i3, i4));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setOnScrollChangeListener(null);
        }
    }
}
