package com.jakewharton.rxbinding2.support.v4.widget;

import androidx.core.widget.NestedScrollView;
import com.jakewharton.rxbinding2.internal.Preconditions;
import com.jakewharton.rxbinding2.view.ViewScrollChangeEvent;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class NestedScrollViewScrollChangeEventObservable extends Observable<ViewScrollChangeEvent> {
    private final NestedScrollView ColorUtilsCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super ViewScrollChangeEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtilsCompanion, observer);
            observer.onSubscribe(listener);
            this.ColorUtilsCompanion.setOnScrollChangeListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements NestedScrollView.OnScrollChangeListener {
        private final NestedScrollView ColorUtils;
        private final Observer<? super ViewScrollChangeEvent> ColorUtilsCompanion;

        Listener(NestedScrollView nestedScrollView, Observer<? super ViewScrollChangeEvent> observer) {
            this.ColorUtils = nestedScrollView;
            this.ColorUtilsCompanion = observer;
        }

        @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
        public final void FlutterError(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onNext(ViewScrollChangeEvent.IsEnabledMessageCompanion(this.ColorUtils, i, i2, i3, i4));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setOnScrollChangeListener((NestedScrollView.OnScrollChangeListener) null);
        }
    }
}
