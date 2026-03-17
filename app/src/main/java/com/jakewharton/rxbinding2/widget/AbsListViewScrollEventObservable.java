package com.jakewharton.rxbinding2.widget;

import android.widget.AbsListView;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class AbsListViewScrollEventObservable extends Observable<AbsListViewScrollEvent> {
    private final AbsListView ColorUtils;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super AbsListViewScrollEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtils, observer);
            observer.onSubscribe(listener);
            this.ColorUtils.setOnScrollListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements AbsListView.OnScrollListener {
        private final Observer<? super AbsListViewScrollEvent> FlutterError;
        private int IsEnabledMessage = 0;
        private final AbsListView IsEnabledMessageCompanion;

        Listener(AbsListView absListView, Observer<? super AbsListViewScrollEvent> observer) {
            this.IsEnabledMessageCompanion = absListView;
            this.FlutterError = observer;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i) {
            this.IsEnabledMessage = i;
            if (isDisposed()) {
                return;
            }
            AbsListView absListView2 = this.IsEnabledMessageCompanion;
            this.FlutterError.onNext(AbsListViewScrollEvent.IsEnabledMessageCompanion(absListView2, i, absListView2.getFirstVisiblePosition(), this.IsEnabledMessageCompanion.getChildCount(), this.IsEnabledMessageCompanion.getCount()));
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
            if (isDisposed()) {
                return;
            }
            this.FlutterError.onNext(AbsListViewScrollEvent.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage, i, i2, i3));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessageCompanion.setOnScrollListener(null);
        }
    }
}
