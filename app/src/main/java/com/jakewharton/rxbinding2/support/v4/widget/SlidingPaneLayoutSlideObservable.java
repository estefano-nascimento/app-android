package com.jakewharton.rxbinding2.support.v4.widget;

import android.view.View;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SlidingPaneLayoutSlideObservable extends Observable<Float> {
    private final SlidingPaneLayout IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Float> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessageCompanion.setPanelSlideListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements SlidingPaneLayout.PanelSlideListener {
        private final Observer<? super Float> ColorUtilsCompanion;
        private final SlidingPaneLayout FlutterError;

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void ColorUtils(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void FlutterError(View view) {
        }

        Listener(SlidingPaneLayout slidingPaneLayout, Observer<? super Float> observer) {
            this.FlutterError = slidingPaneLayout;
            this.ColorUtilsCompanion = observer;
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void ColorUtilsCompanion(View view, float f) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onNext(Float.valueOf(f));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setPanelSlideListener(null);
        }
    }
}
