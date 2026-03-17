package com.jakewharton.rxbinding2.support.v4.widget;

import android.view.View;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;
import com.jakewharton.rxbinding2.InitialValueObservable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SlidingPaneLayoutPaneOpenedObservable extends InitialValueObservable<Boolean> {
    private final SlidingPaneLayout ColorUtilsCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ Boolean ColorUtils() {
        SlidingPaneLayout slidingPaneLayout = this.ColorUtilsCompanion;
        return Boolean.valueOf(!slidingPaneLayout.ColorUtils || slidingPaneLayout.WakelockPlusApiCompanion == 0.0f);
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super Boolean> observer) {
        Listener listener = new Listener(this.ColorUtilsCompanion, observer);
        observer.onSubscribe(listener);
        this.ColorUtilsCompanion.setPanelSlideListener(listener);
    }

    static final class Listener extends MainThreadDisposable implements SlidingPaneLayout.PanelSlideListener {
        private final Observer<? super Boolean> ColorUtils;
        private final SlidingPaneLayout FlutterError;

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void ColorUtilsCompanion(View view, float f) {
        }

        Listener(SlidingPaneLayout slidingPaneLayout, Observer<? super Boolean> observer) {
            this.FlutterError = slidingPaneLayout;
            this.ColorUtils = observer;
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void ColorUtils(View view) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtils.onNext(Boolean.TRUE);
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void FlutterError(View view) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtils.onNext(Boolean.FALSE);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setPanelSlideListener(null);
        }
    }
}
