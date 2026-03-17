package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
final class AdapterViewItemLongClickObservable extends Observable<Integer> {
    private final AdapterView<?> ColorUtils;
    private final Callable<Boolean> ColorUtilsCompanion;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Integer> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtils, observer, this.ColorUtilsCompanion);
            observer.onSubscribe(listener);
            this.ColorUtils.setOnItemLongClickListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements AdapterView.OnItemLongClickListener {
        private final Observer<? super Integer> FlutterError;
        private final AdapterView<?> IsEnabledMessage;
        private final Callable<Boolean> IsEnabledMessageCompanion;

        Listener(AdapterView<?> adapterView, Observer<? super Integer> observer, Callable<Boolean> callable) {
            this.IsEnabledMessage = adapterView;
            this.FlutterError = observer;
            this.IsEnabledMessageCompanion = callable;
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public final boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.IsEnabledMessageCompanion.call().booleanValue()) {
                    return false;
                }
                this.FlutterError.onNext(Integer.valueOf(i));
                return true;
            } catch (Exception e) {
                this.FlutterError.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.setOnItemLongClickListener(null);
        }
    }
}
