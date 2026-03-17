package com.jakewharton.rxbinding2.support.v4.widget;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class DrawerLayoutDrawerOpenedObservable extends InitialValueObservable<Boolean> {
    private final DrawerLayout ColorUtilsCompanion;
    private final int IsEnabledMessageCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ Boolean ColorUtils() {
        View viewFlutterError = this.ColorUtilsCompanion.FlutterError(this.IsEnabledMessageCompanion);
        return Boolean.valueOf(viewFlutterError != null ? DrawerLayout.IsEnabledMessageCompanion(viewFlutterError) : false);
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super Boolean> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.ColorUtilsCompanion.ColorUtilsCompanion(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements DrawerLayout.DrawerListener {
        private final Observer<? super Boolean> ColorUtils;
        private final int ColorUtilsCompanion;
        private final DrawerLayout FlutterError;

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public final void IsEnabledMessage(float f) {
        }

        Listener(DrawerLayout drawerLayout, int i, Observer<? super Boolean> observer) {
            this.FlutterError = drawerLayout;
            this.ColorUtilsCompanion = i;
            this.ColorUtils = observer;
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public final void ColorUtils(View view) {
            if (isDisposed() || ((DrawerLayout.LayoutParams) view.getLayoutParams()).ColorUtilsCompanion != this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtils.onNext(Boolean.TRUE);
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public final void ColorUtilsCompanion(View view) {
            if (isDisposed() || ((DrawerLayout.LayoutParams) view.getLayoutParams()).ColorUtilsCompanion != this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtils.onNext(Boolean.FALSE);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            List<DrawerLayout.DrawerListener> list = this.FlutterError.Messages_gKt;
            if (list != null) {
                list.remove(this);
            }
        }
    }
}
