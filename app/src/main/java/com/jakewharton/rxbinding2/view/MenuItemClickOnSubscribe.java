package com.jakewharton.rxbinding2.view;

import android.view.MenuItem;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes10.dex */
final class MenuItemClickOnSubscribe extends Observable<Object> {
    private final MenuItem FlutterError;
    private final Predicate<? super MenuItem> IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.FlutterError.setOnMenuItemClickListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements MenuItem.OnMenuItemClickListener {
        private final Observer<? super Object> ColorUtils;
        private final MenuItem IsEnabledMessage;
        private final Predicate<? super MenuItem> IsEnabledMessageCompanion;

        Listener(MenuItem menuItem, Predicate<? super MenuItem> predicate, Observer<? super Object> observer) {
            this.IsEnabledMessage = menuItem;
            this.IsEnabledMessageCompanion = predicate;
            this.ColorUtils = observer;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Callback.onMenuItemClick_enter(menuItem);
            try {
                if (!isDisposed()) {
                    try {
                        if (this.IsEnabledMessageCompanion.test(this.IsEnabledMessage)) {
                            this.ColorUtils.onNext(Notification.INSTANCE);
                            Callback.onMenuItemClick_exit();
                            return true;
                        }
                    } catch (Exception e) {
                        this.ColorUtils.onError(e);
                        dispose();
                    }
                }
                return false;
            } finally {
                Callback.onMenuItemClick_exit();
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.setOnMenuItemClickListener(null);
        }
    }
}
