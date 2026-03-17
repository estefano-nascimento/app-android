package com.jakewharton.rxbinding2.view;

import android.view.MenuItem;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes10.dex */
final class MenuItemActionViewEventObservable extends Observable<MenuItemActionViewEvent> {
    private final Predicate<? super MenuItemActionViewEvent> ColorUtilsCompanion;
    private final MenuItem FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super MenuItemActionViewEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, this.ColorUtilsCompanion, observer);
            observer.onSubscribe(listener);
            this.FlutterError.setOnActionExpandListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements MenuItem.OnActionExpandListener {
        private final Observer<? super MenuItemActionViewEvent> ColorUtilsCompanion;
        private final MenuItem FlutterError;
        private final Predicate<? super MenuItemActionViewEvent> IsEnabledMessage;

        Listener(MenuItem menuItem, Predicate<? super MenuItemActionViewEvent> predicate, Observer<? super MenuItemActionViewEvent> observer) {
            this.FlutterError = menuItem;
            this.IsEnabledMessage = predicate;
            this.ColorUtilsCompanion = observer;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public final boolean onMenuItemActionExpand(MenuItem menuItem) {
            return IsEnabledMessage(MenuItemActionViewExpandEvent.FlutterError(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return IsEnabledMessage(MenuItemActionViewCollapseEvent.ColorUtils(menuItem));
        }

        private boolean IsEnabledMessage(MenuItemActionViewEvent menuItemActionViewEvent) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.IsEnabledMessage.test(menuItemActionViewEvent)) {
                    return false;
                }
                this.ColorUtilsCompanion.onNext(menuItemActionViewEvent);
                return true;
            } catch (Exception e) {
                this.ColorUtilsCompanion.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnActionExpandListener(null);
        }
    }
}
