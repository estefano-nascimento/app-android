package com.jakewharton.rxbinding2.view;

import android.view.View;
import android.view.ViewTreeObserver;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewTreeObserverGlobalLayoutObservable extends Observable<Object> {
    private final View FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.getViewTreeObserver().addOnGlobalLayoutListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements ViewTreeObserver.OnGlobalLayoutListener {
        private final View ColorUtilsCompanion;
        private final Observer<? super Object> IsEnabledMessage;

        Listener(View view, Observer<? super Object> observer) {
            this.ColorUtilsCompanion = view;
            this.IsEnabledMessage = observer;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessage.onNext(Notification.INSTANCE);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtilsCompanion.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }
}
