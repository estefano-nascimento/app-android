package com.jakewharton.rxbinding2.support.v7.widget;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ToolbarItemClickObservable extends Observable<MenuItem> {
    private final Toolbar IsEnabledMessage;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super MenuItem> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessage, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessage.setOnMenuItemClickListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements Toolbar.OnMenuItemClickListener {
        private final Observer<? super MenuItem> FlutterError;
        private final Toolbar IsEnabledMessage;

        Listener(Toolbar toolbar, Observer<? super MenuItem> observer) {
            this.IsEnabledMessage = toolbar;
            this.FlutterError = observer;
        }

        @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
        public final boolean ColorUtils(MenuItem menuItem) {
            if (isDisposed()) {
                return true;
            }
            this.FlutterError.onNext(menuItem);
            return true;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.setOnMenuItemClickListener(null);
        }
    }
}
