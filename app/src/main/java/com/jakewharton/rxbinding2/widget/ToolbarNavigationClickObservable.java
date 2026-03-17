package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.Toolbar;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ToolbarNavigationClickObservable extends Observable<Object> {
    private final Toolbar IsEnabledMessage;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessage, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessage.setNavigationOnClickListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnClickListener {
        private final Toolbar ColorUtils;
        private final Observer<? super Object> IsEnabledMessage;

        Listener(Toolbar toolbar, Observer<? super Object> observer) {
            this.ColorUtils = toolbar;
            this.IsEnabledMessage = observer;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                if (!isDisposed()) {
                    this.IsEnabledMessage.onNext(Notification.INSTANCE);
                }
            } finally {
                Callback.onClick_exit();
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setNavigationOnClickListener(null);
        }
    }
}
