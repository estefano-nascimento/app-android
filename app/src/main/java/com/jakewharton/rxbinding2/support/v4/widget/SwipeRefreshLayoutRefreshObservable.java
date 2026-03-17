package com.jakewharton.rxbinding2.support.v4.widget;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SwipeRefreshLayoutRefreshObservable extends Observable<Object> {
    private final SwipeRefreshLayout FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.setOnRefreshListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements SwipeRefreshLayout.OnRefreshListener {
        private final SwipeRefreshLayout FlutterError;
        private final Observer<? super Object> IsEnabledMessageCompanion;

        Listener(SwipeRefreshLayout swipeRefreshLayout, Observer<? super Object> observer) {
            this.FlutterError = swipeRefreshLayout;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public final void onRefresh() {
            Callback.onRefresh_enter();
            try {
                if (!isDisposed()) {
                    this.IsEnabledMessageCompanion.onNext(Notification.INSTANCE);
                }
            } finally {
                Callback.onRefresh_exit();
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnRefreshListener(null);
        }
    }
}
