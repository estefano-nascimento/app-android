package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.tabs.TabLayout;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class TabLayoutSelectionEventObservable extends Observable<TabLayoutSelectionEvent> {
    final TabLayout ColorUtilsCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super TabLayoutSelectionEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtilsCompanion, observer);
            observer.onSubscribe(listener);
            this.ColorUtilsCompanion.addOnTabSelectedListener((TabLayout.BaseOnTabSelectedListener) listener);
            int selectedTabPosition = this.ColorUtilsCompanion.getSelectedTabPosition();
            if (selectedTabPosition != -1) {
                TabLayout tabLayout = this.ColorUtilsCompanion;
                observer.onNext(TabLayoutSelectionSelectedEvent.IsEnabledMessageCompanion(tabLayout, tabLayout.getTabAt(selectedTabPosition)));
            }
        }
    }

    final class Listener extends MainThreadDisposable implements TabLayout.OnTabSelectedListener {
        private final Observer<? super TabLayoutSelectionEvent> ColorUtilsCompanion;
        private final TabLayout IsEnabledMessage;

        Listener(TabLayout tabLayout, Observer<? super TabLayoutSelectionEvent> observer) {
            this.IsEnabledMessage = tabLayout;
            this.ColorUtilsCompanion = observer;
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public final void onTabSelected(TabLayout.Tab tab) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onNext(TabLayoutSelectionSelectedEvent.IsEnabledMessageCompanion(TabLayoutSelectionEventObservable.this.ColorUtilsCompanion, tab));
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public final void onTabUnselected(TabLayout.Tab tab) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onNext(TabLayoutSelectionUnselectedEvent.IsEnabledMessageCompanion(TabLayoutSelectionEventObservable.this.ColorUtilsCompanion, tab));
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public final void onTabReselected(TabLayout.Tab tab) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onNext(TabLayoutSelectionReselectedEvent.ColorUtils(TabLayoutSelectionEventObservable.this.ColorUtilsCompanion, tab));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.removeOnTabSelectedListener((TabLayout.BaseOnTabSelectedListener) this);
        }
    }
}
