package com.jakewharton.rxbinding2.view;

import android.view.MotionEvent;
import android.view.View;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes10.dex */
final class ViewTouchObservable extends Observable<MotionEvent> {
    private final View FlutterError;
    private final Predicate<? super MotionEvent> IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super MotionEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.FlutterError.setOnTouchListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnTouchListener {
        private final Predicate<? super MotionEvent> ColorUtilsCompanion;
        private final View FlutterError;
        private final Observer<? super MotionEvent> IsEnabledMessageCompanion;

        Listener(View view, Predicate<? super MotionEvent> predicate, Observer<? super MotionEvent> observer) {
            this.FlutterError = view;
            this.ColorUtilsCompanion = predicate;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.ColorUtilsCompanion.test(motionEvent)) {
                    return false;
                }
                this.IsEnabledMessageCompanion.onNext(motionEvent);
                return true;
            } catch (Exception e) {
                this.IsEnabledMessageCompanion.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnTouchListener(null);
        }
    }
}
