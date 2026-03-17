package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.tabs.TabLayout;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class TabLayoutSelectionsObservable extends Observable<TabLayout.Tab> {
    private final TabLayout IsEnabledMessage;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super TabLayout.Tab> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessage, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessage.addOnTabSelectedListener((TabLayout.BaseOnTabSelectedListener) listener);
            int selectedTabPosition = this.IsEnabledMessage.getSelectedTabPosition();
            if (selectedTabPosition != -1) {
                observer.onNext(this.IsEnabledMessage.getTabAt(selectedTabPosition));
            }
        }
    }

    static final class Listener extends MainThreadDisposable implements TabLayout.OnTabSelectedListener {
        private final TabLayout FlutterError;
        private final Observer<? super TabLayout.Tab> IsEnabledMessageCompanion;

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public final void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public final void onTabUnselected(TabLayout.Tab tab) {
        }

        Listener(TabLayout tabLayout, Observer<? super TabLayout.Tab> observer) {
            this.FlutterError = tabLayout;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.removeOnTabSelectedListener((TabLayout.BaseOnTabSelectedListener) this);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public final void onTabSelected(TabLayout.Tab tab) {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessageCompanion.onNext(tab);
        }
    }
}
