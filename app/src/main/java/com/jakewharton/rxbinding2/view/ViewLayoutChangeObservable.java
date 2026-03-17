package com.jakewharton.rxbinding2.view;

import android.view.View;
import com.jakewharton.rxbinding2.internal.Notification;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewLayoutChangeObservable extends Observable<Object> {
    private final View FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.addOnLayoutChangeListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnLayoutChangeListener {
        private final Observer<? super Object> ColorUtils;
        private final View ColorUtilsCompanion;

        Listener(View view, Observer<? super Object> observer) {
            this.ColorUtilsCompanion = view;
            this.ColorUtils = observer;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtils.onNext(Notification.INSTANCE);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtilsCompanion.removeOnLayoutChangeListener(this);
        }
    }
}
