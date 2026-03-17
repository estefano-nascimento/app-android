package com.jakewharton.rxbinding2.view;

import android.view.View;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewLongClickObservable extends Observable<Object> {
    private final Callable<Boolean> IsEnabledMessage;
    private final View IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, this.IsEnabledMessage, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessageCompanion.setOnLongClickListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnLongClickListener {
        private final View ColorUtils;
        private final Callable<Boolean> FlutterError;
        private final Observer<? super Object> IsEnabledMessage;

        Listener(View view, Callable<Boolean> callable, Observer<? super Object> observer) {
            this.ColorUtils = view;
            this.IsEnabledMessage = observer;
            this.FlutterError = callable;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.FlutterError.call().booleanValue()) {
                    return false;
                }
                this.IsEnabledMessage.onNext(Notification.INSTANCE);
                return true;
            } catch (Exception e) {
                this.IsEnabledMessage.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setOnLongClickListener(null);
        }
    }
}
