package com.jakewharton.rxbinding2.support.v4.view;

import androidx.viewpager.widget.ViewPager;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class ViewPagerPageScrolledObservable extends Observable<ViewPagerPageScrollEvent> {
    private final ViewPager ColorUtilsCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super ViewPagerPageScrollEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtilsCompanion, observer);
            observer.onSubscribe(listener);
            ViewPager viewPager = this.ColorUtilsCompanion;
            if (viewPager.WakelockPlusApiCompanion == null) {
                viewPager.WakelockPlusApiCompanion = new ArrayList();
            }
            viewPager.WakelockPlusApiCompanion.add(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements ViewPager.OnPageChangeListener {
        private final Observer<? super ViewPagerPageScrollEvent> ColorUtilsCompanion;
        private final ViewPager FlutterError;

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        Listener(ViewPager viewPager, Observer<? super ViewPagerPageScrollEvent> observer) {
            this.FlutterError = viewPager;
            this.ColorUtilsCompanion = observer;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onNext(ViewPagerPageScrollEvent.IsEnabledMessageCompanion(this.FlutterError, i, f, i2));
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            Callback.onPageSelected_enter(i);
            try {
            } finally {
                Callback.onPageSelected_exit();
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            List<ViewPager.OnPageChangeListener> list = this.FlutterError.WakelockPlusApiCompanion;
            if (list != null) {
                list.remove(this);
            }
        }
    }
}
