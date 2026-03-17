package com.jakewharton.rxbinding2.view;

import android.view.View;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewAttachesObservable extends Observable<Object> {
    private final View ColorUtils;
    private final boolean ColorUtilsCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtils, this.ColorUtilsCompanion, observer);
            observer.onSubscribe(listener);
            this.ColorUtils.addOnAttachStateChangeListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnAttachStateChangeListener {
        private final View ColorUtils;
        private final Observer<? super Object> FlutterError;
        private final boolean IsEnabledMessageCompanion;

        Listener(View view, boolean z, Observer<? super Object> observer) {
            this.ColorUtils = view;
            this.IsEnabledMessageCompanion = z;
            this.FlutterError = observer;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (!this.IsEnabledMessageCompanion || isDisposed()) {
                return;
            }
            this.FlutterError.onNext(Notification.INSTANCE);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            if (this.IsEnabledMessageCompanion || isDisposed()) {
                return;
            }
            this.FlutterError.onNext(Notification.INSTANCE);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.removeOnAttachStateChangeListener(this);
        }
    }
}
