package com.jakewharton.rxbinding2.support.v7.widget;

import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class PopupMenuItemClickObservable extends Observable<MenuItem> {
    private final PopupMenu ColorUtilsCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super MenuItem> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtilsCompanion, observer);
            observer.onSubscribe(listener);
            this.ColorUtilsCompanion.ColorUtils = listener;
        }
    }

    static final class Listener extends MainThreadDisposable implements PopupMenu.OnMenuItemClickListener {
        private final Observer<? super MenuItem> IsEnabledMessage;
        private final PopupMenu IsEnabledMessageCompanion;

        Listener(PopupMenu popupMenu, Observer<? super MenuItem> observer) {
            this.IsEnabledMessageCompanion = popupMenu;
            this.IsEnabledMessage = observer;
        }

        @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
        public final boolean ColorUtilsCompanion(MenuItem menuItem) {
            if (isDisposed()) {
                return true;
            }
            this.IsEnabledMessage.onNext(menuItem);
            return true;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessageCompanion.ColorUtils = null;
        }
    }
}
