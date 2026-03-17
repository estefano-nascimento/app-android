package com.jakewharton.rxbinding2.view;

import android.view.View;
import android.view.ViewTreeObserver;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewTreeObserverDrawObservable extends Observable<Object> {
    private final View IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessageCompanion.getViewTreeObserver().addOnDrawListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements ViewTreeObserver.OnDrawListener {
        private final View IsEnabledMessage;
        private final Observer<? super Object> IsEnabledMessageCompanion;

        Listener(View view, Observer<? super Object> observer) {
            this.IsEnabledMessage = view;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessageCompanion.onNext(Notification.INSTANCE);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.getViewTreeObserver().removeOnDrawListener(this);
        }
    }
}
