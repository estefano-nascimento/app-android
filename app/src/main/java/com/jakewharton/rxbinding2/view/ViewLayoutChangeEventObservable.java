package com.jakewharton.rxbinding2.view;

import android.view.View;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewLayoutChangeEventObservable extends Observable<ViewLayoutChangeEvent> {
    private final View IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super ViewLayoutChangeEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessageCompanion.addOnLayoutChangeListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnLayoutChangeListener {
        private final View ColorUtilsCompanion;
        private final Observer<? super ViewLayoutChangeEvent> IsEnabledMessage;

        Listener(View view, Observer<? super ViewLayoutChangeEvent> observer) {
            this.ColorUtilsCompanion = view;
            this.IsEnabledMessage = observer;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessage.onNext(ViewLayoutChangeEvent.FlutterError(view, i, i2, i3, i4, i5, i6, i7, i8));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtilsCompanion.removeOnLayoutChangeListener(this);
        }
    }
}
