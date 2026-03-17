package com.jakewharton.rxbinding2.support.v7.widget;

import androidx.appcompat.widget.PopupMenu;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class PopupMenuDismissObservable extends Observable<Object> {
    private final PopupMenu FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.FlutterError = listener;
        }
    }

    static final class Listener extends MainThreadDisposable implements PopupMenu.OnDismissListener {
        private final PopupMenu FlutterError;
        private final Observer<? super Object> IsEnabledMessage;

        Listener(PopupMenu popupMenu, Observer<? super Object> observer) {
            this.FlutterError = popupMenu;
            this.IsEnabledMessage = observer;
        }

        @Override // androidx.appcompat.widget.PopupMenu.OnDismissListener
        public final void FlutterError() {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessage.onNext(Notification.INSTANCE);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.FlutterError = null;
        }
    }
}
