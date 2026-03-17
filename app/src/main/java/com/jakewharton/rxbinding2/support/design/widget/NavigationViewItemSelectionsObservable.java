package com.jakewharton.rxbinding2.support.design.widget;

import android.view.Menu;
import android.view.MenuItem;
import com.google.android.material.navigation.NavigationView;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class NavigationViewItemSelectionsObservable extends Observable<MenuItem> {
    private final NavigationView ColorUtils;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super MenuItem> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtils, observer);
            observer.onSubscribe(listener);
            this.ColorUtils.setNavigationItemSelectedListener(listener);
            Menu menu = this.ColorUtils.getMenu();
            int size = menu.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = menu.getItem(i);
                if (item.isChecked()) {
                    observer.onNext(item);
                    return;
                }
            }
        }
    }

    static final class Listener extends MainThreadDisposable implements NavigationView.OnNavigationItemSelectedListener {
        private final NavigationView ColorUtils;
        private final Observer<? super MenuItem> IsEnabledMessageCompanion;

        Listener(NavigationView navigationView, Observer<? super MenuItem> observer) {
            this.ColorUtils = navigationView;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // com.google.android.material.navigation.NavigationView.OnNavigationItemSelectedListener
        public final boolean onNavigationItemSelected(MenuItem menuItem) {
            if (isDisposed()) {
                return true;
            }
            this.IsEnabledMessageCompanion.onNext(menuItem);
            return true;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setNavigationItemSelectedListener(null);
        }
    }
}
