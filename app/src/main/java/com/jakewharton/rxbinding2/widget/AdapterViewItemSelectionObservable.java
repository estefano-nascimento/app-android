package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class AdapterViewItemSelectionObservable extends InitialValueObservable<Integer> {
    private final AdapterView<?> FlutterError;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ Integer ColorUtils() {
        return Integer.valueOf(this.FlutterError.getSelectedItemPosition());
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super Integer> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.FlutterError, observer);
            this.FlutterError.setOnItemSelectedListener(listener);
            observer.onSubscribe(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements AdapterView.OnItemSelectedListener {
        private final AdapterView<?> FlutterError;
        private final Observer<? super Integer> IsEnabledMessage;

        Listener(AdapterView<?> adapterView, Observer<? super Integer> observer) {
            this.FlutterError = adapterView;
            this.IsEnabledMessage = observer;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            Callback.onItemSelected_enter(view, i);
            try {
                if (!isDisposed()) {
                    this.IsEnabledMessage.onNext(Integer.valueOf(i));
                }
            } finally {
                Callback.onItemSelected_exit();
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessage.onNext(-1);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnItemSelectedListener(null);
        }
    }
}
