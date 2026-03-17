package com.jakewharton.rxbinding2.support.v4.view;

import androidx.viewpager.widget.ViewPager;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.InitialValueObservable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class ViewPagerPageSelectedObservable extends InitialValueObservable<Integer> {
    private final ViewPager ColorUtilsCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ Integer ColorUtils() {
        return Integer.valueOf(this.ColorUtilsCompanion.IsEnabledMessage);
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super Integer> observer) {
        Listener listener = new Listener(this.ColorUtilsCompanion, observer);
        observer.onSubscribe(listener);
        ViewPager viewPager = this.ColorUtilsCompanion;
        if (viewPager.WakelockPlusApiCompanion == null) {
            viewPager.WakelockPlusApiCompanion = new ArrayList();
        }
        viewPager.WakelockPlusApiCompanion.add(listener);
    }

    static final class Listener extends MainThreadDisposable implements ViewPager.OnPageChangeListener {
        private final Observer<? super Integer> ColorUtilsCompanion;
        private final ViewPager FlutterError;

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        Listener(ViewPager viewPager, Observer<? super Integer> observer) {
            this.FlutterError = viewPager;
            this.ColorUtilsCompanion = observer;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            Callback.onPageSelected_enter(i);
            try {
                if (!isDisposed()) {
                    this.ColorUtilsCompanion.onNext(Integer.valueOf(i));
                }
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
