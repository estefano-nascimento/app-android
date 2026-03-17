package com.jakewharton.rxbinding2.view;

import android.view.View;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewClickObservable extends Observable<Object> {
    private final View FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.setOnClickListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnClickListener {
        private final Observer<? super Object> ColorUtils;
        private final View IsEnabledMessage;

        Listener(View view, Observer<? super Object> observer) {
            this.IsEnabledMessage = view;
            this.ColorUtils = observer;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                if (!isDisposed()) {
                    this.ColorUtils.onNext(Notification.INSTANCE);
                }
            } finally {
                Callback.onClick_exit();
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.setOnClickListener(null);
        }
    }
}
