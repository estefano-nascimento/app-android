package com.jakewharton.rxbinding2.view;

import android.view.View;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class ViewAttachEventObservable extends Observable<ViewAttachEvent> {
    private final View ColorUtils;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super ViewAttachEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtils, observer);
            observer.onSubscribe(listener);
            this.ColorUtils.addOnAttachStateChangeListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnAttachStateChangeListener {
        private final Observer<? super ViewAttachEvent> ColorUtils;
        private final View IsEnabledMessageCompanion;

        Listener(View view, Observer<? super ViewAttachEvent> observer) {
            this.IsEnabledMessageCompanion = view;
            this.ColorUtils = observer;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtils.onNext(ViewAttachAttachedEvent.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtils.onNext(ViewAttachDetachedEvent.IsEnabledMessage(this.IsEnabledMessageCompanion));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessageCompanion.removeOnAttachStateChangeListener(this);
        }
    }
}
