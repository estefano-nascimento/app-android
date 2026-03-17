package com.jakewharton.rxbinding2.support.design.widget;

import android.view.Menu;
import android.view.MenuItem;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class BottomNavigationViewItemSelectionsObservable extends Observable<MenuItem> {
    private final BottomNavigationView FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super MenuItem> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.setOnNavigationItemSelectedListener(listener);
            Menu menu = this.FlutterError.getMenu();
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

    static final class Listener extends MainThreadDisposable implements BottomNavigationView.OnNavigationItemSelectedListener {
        private final BottomNavigationView ColorUtils;
        private final Observer<? super MenuItem> FlutterError;

        Listener(BottomNavigationView bottomNavigationView, Observer<? super MenuItem> observer) {
            this.ColorUtils = bottomNavigationView;
            this.FlutterError = observer;
        }

        @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
        public final boolean onNavigationItemSelected(MenuItem menuItem) {
            if (isDisposed()) {
                return true;
            }
            this.FlutterError.onNext(menuItem);
            return true;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setOnNavigationItemSelectedListener(null);
        }
    }
}
