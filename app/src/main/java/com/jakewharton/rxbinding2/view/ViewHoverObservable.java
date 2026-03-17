package com.jakewharton.rxbinding2.view;

import android.view.MotionEvent;
import android.view.View;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes10.dex */
final class ViewHoverObservable extends Observable<MotionEvent> {
    private final Predicate<? super MotionEvent> ColorUtils;
    private final View IsEnabledMessage;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super MotionEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessage, this.ColorUtils, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessage.setOnHoverListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnHoverListener {
        private final Observer<? super MotionEvent> ColorUtilsCompanion;
        private final View FlutterError;
        private final Predicate<? super MotionEvent> IsEnabledMessageCompanion;

        Listener(View view, Predicate<? super MotionEvent> predicate, Observer<? super MotionEvent> observer) {
            this.FlutterError = view;
            this.IsEnabledMessageCompanion = predicate;
            this.ColorUtilsCompanion = observer;
        }

        @Override // android.view.View.OnHoverListener
        public final boolean onHover(View view, MotionEvent motionEvent) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.IsEnabledMessageCompanion.test(motionEvent)) {
                    return false;
                }
                this.ColorUtilsCompanion.onNext(motionEvent);
                return true;
            } catch (Exception e) {
                this.ColorUtilsCompanion.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnHoverListener(null);
        }
    }
}
