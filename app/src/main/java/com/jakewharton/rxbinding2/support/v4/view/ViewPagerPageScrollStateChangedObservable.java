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
final class ViewPagerPageScrollStateChangedObservable extends Observable<Integer> {
    private final ViewPager ColorUtilsCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Integer> observer) {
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
        private final Observer<? super Integer> ColorUtils;
        private final ViewPager IsEnabledMessageCompanion;

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        Listener(ViewPager viewPager, Observer<? super Integer> observer) {
            this.IsEnabledMessageCompanion = viewPager;
            this.ColorUtils = observer;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            Callback.onPageSelected_enter(i);
            try {
            } finally {
                Callback.onPageSelected_exit();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtils.onNext(Integer.valueOf(i));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            List<ViewPager.OnPageChangeListener> list = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
            if (list != null) {
                list.remove(this);
            }
        }
    }
}
