package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.appbar.AppBarLayout;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class AppBarLayoutOffsetChangeObservable extends Observable<Integer> {
    private final AppBarLayout IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Integer> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessageCompanion.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements AppBarLayout.OnOffsetChangedListener {
        private final Observer<? super Integer> IsEnabledMessage;
        private final AppBarLayout IsEnabledMessageCompanion;

        Listener(AppBarLayout appBarLayout, Observer<? super Integer> observer) {
            this.IsEnabledMessageCompanion = appBarLayout;
            this.IsEnabledMessage = observer;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessage.onNext(Integer.valueOf(i));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessageCompanion.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this);
        }
    }
}
