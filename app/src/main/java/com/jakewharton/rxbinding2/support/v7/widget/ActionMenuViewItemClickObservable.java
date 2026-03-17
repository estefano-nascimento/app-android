package com.jakewharton.rxbinding2.support.v7.widget;

import android.view.MenuItem;
import androidx.appcompat.widget.ActionMenuView;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ActionMenuViewItemClickObservable extends Observable<MenuItem> {
    private final ActionMenuView IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super MenuItem> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessageCompanion.setOnMenuItemClickListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements ActionMenuView.OnMenuItemClickListener {
        private final ActionMenuView FlutterError;
        private final Observer<? super MenuItem> IsEnabledMessage;

        Listener(ActionMenuView actionMenuView, Observer<? super MenuItem> observer) {
            this.FlutterError = actionMenuView;
            this.IsEnabledMessage = observer;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.OnMenuItemClickListener
        public final boolean ColorUtilsCompanion(MenuItem menuItem) {
            if (isDisposed()) {
                return true;
            }
            this.IsEnabledMessage.onNext(menuItem);
            return true;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnMenuItemClickListener(null);
        }
    }
}
