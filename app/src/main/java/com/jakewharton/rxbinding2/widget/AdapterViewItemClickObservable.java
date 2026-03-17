package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class AdapterViewItemClickObservable extends Observable<Integer> {
    private final AdapterView<?> FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Integer> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            observer.onSubscribe(listener);
            this.FlutterError.setOnItemClickListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements AdapterView.OnItemClickListener {
        private final AdapterView<?> ColorUtilsCompanion;
        private final Observer<? super Integer> IsEnabledMessageCompanion;

        Listener(AdapterView<?> adapterView, Observer<? super Integer> observer) {
            this.ColorUtilsCompanion = adapterView;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            Callback.onItemClick_enter(view, i);
            try {
                if (!isDisposed()) {
                    this.IsEnabledMessageCompanion.onNext(Integer.valueOf(i));
                }
            } finally {
                Callback.onItemClick_exit();
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtilsCompanion.setOnItemClickListener(null);
        }
    }
}
