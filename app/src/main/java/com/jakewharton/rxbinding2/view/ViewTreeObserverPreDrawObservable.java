package com.jakewharton.rxbinding2.view;

import android.view.View;
import android.view.ViewTreeObserver;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewTreeObserverPreDrawObservable extends Observable<Object> {
    private final View ColorUtils;
    private final Callable<Boolean> ColorUtilsCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtils, this.ColorUtilsCompanion, observer);
            observer.onSubscribe(listener);
            this.ColorUtils.getViewTreeObserver().addOnPreDrawListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements ViewTreeObserver.OnPreDrawListener {
        private final Callable<Boolean> ColorUtilsCompanion;
        private final View FlutterError;
        private final Observer<? super Object> IsEnabledMessageCompanion;

        Listener(View view, Callable<Boolean> callable, Observer<? super Object> observer) {
            this.FlutterError = view;
            this.ColorUtilsCompanion = callable;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            if (isDisposed()) {
                return true;
            }
            this.IsEnabledMessageCompanion.onNext(Notification.INSTANCE);
            try {
                return this.ColorUtilsCompanion.call().booleanValue();
            } catch (Exception e) {
                this.IsEnabledMessageCompanion.onError(e);
                dispose();
                return true;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.getViewTreeObserver().removeOnPreDrawListener(this);
        }
    }
}
