package com.jakewharton.rxbinding2.view;

import android.view.KeyEvent;
import android.view.View;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes10.dex */
final class ViewKeyObservable extends Observable<KeyEvent> {
    private final Predicate<? super KeyEvent> IsEnabledMessage;
    private final View IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super KeyEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, this.IsEnabledMessage, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessageCompanion.setOnKeyListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnKeyListener {
        private final Observer<? super KeyEvent> ColorUtilsCompanion;
        private final Predicate<? super KeyEvent> FlutterError;
        private final View IsEnabledMessage;

        Listener(View view, Predicate<? super KeyEvent> predicate, Observer<? super KeyEvent> observer) {
            this.IsEnabledMessage = view;
            this.FlutterError = predicate;
            this.ColorUtilsCompanion = observer;
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.FlutterError.test(keyEvent)) {
                    return false;
                }
                this.ColorUtilsCompanion.onNext(keyEvent);
                return true;
            } catch (Exception e) {
                this.ColorUtilsCompanion.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.setOnKeyListener(null);
        }
    }
}
