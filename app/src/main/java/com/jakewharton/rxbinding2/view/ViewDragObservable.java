package com.jakewharton.rxbinding2.view;

import android.view.DragEvent;
import android.view.View;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes10.dex */
final class ViewDragObservable extends Observable<DragEvent> {
    private final View IsEnabledMessage;
    private final Predicate<? super DragEvent> IsEnabledMessageCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super DragEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessage, this.IsEnabledMessageCompanion, observer);
            observer.onSubscribe(listener);
            this.IsEnabledMessage.setOnDragListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements View.OnDragListener {
        private final View ColorUtils;
        private final Predicate<? super DragEvent> FlutterError;
        private final Observer<? super DragEvent> IsEnabledMessage;

        Listener(View view, Predicate<? super DragEvent> predicate, Observer<? super DragEvent> observer) {
            this.ColorUtils = view;
            this.FlutterError = predicate;
            this.IsEnabledMessage = observer;
        }

        @Override // android.view.View.OnDragListener
        public final boolean onDrag(View view, DragEvent dragEvent) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.FlutterError.test(dragEvent)) {
                    return false;
                }
                this.IsEnabledMessage.onNext(dragEvent);
                return true;
            } catch (Exception e) {
                this.IsEnabledMessage.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setOnDragListener(null);
        }
    }
}
