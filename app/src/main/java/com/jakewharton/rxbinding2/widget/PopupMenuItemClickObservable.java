package com.jakewharton.rxbinding2.widget;

import android.view.MenuItem;
import android.widget.PopupMenu;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class PopupMenuItemClickObservable extends Observable<MenuItem> {
    private final PopupMenu IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super MenuItem> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, observer);
            this.IsEnabledMessageCompanion.setOnMenuItemClickListener(listener);
            observer.onSubscribe(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements PopupMenu.OnMenuItemClickListener {
        private final PopupMenu IsEnabledMessage;
        private final Observer<? super MenuItem> IsEnabledMessageCompanion;

        Listener(PopupMenu popupMenu, Observer<? super MenuItem> observer) {
            this.IsEnabledMessage = popupMenu;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // android.widget.PopupMenu.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            if (isDisposed()) {
                return false;
            }
            this.IsEnabledMessageCompanion.onNext(menuItem);
            return true;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.setOnMenuItemClickListener(null);
        }
    }
}
