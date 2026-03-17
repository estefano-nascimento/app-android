package com.jakewharton.rxbinding2.widget;

import android.database.DataSetObserver;
import android.widget.Adapter;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class AdapterDataChangeObservable<T extends Adapter> extends InitialValueObservable<T> {
    private final T IsEnabledMessageCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super T> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            ObserverDisposable observerDisposable = new ObserverDisposable(this.IsEnabledMessageCompanion, observer);
            this.IsEnabledMessageCompanion.registerDataSetObserver(observerDisposable.FlutterError);
            observer.onSubscribe(observerDisposable);
        }
    }

    static final class ObserverDisposable<T extends Adapter> extends MainThreadDisposable {
        final DataSetObserver FlutterError;
        private final T IsEnabledMessage;

        ObserverDisposable(final T t, final Observer<? super T> observer) {
            this.IsEnabledMessage = t;
            this.FlutterError = new DataSetObserver() { // from class: com.jakewharton.rxbinding2.widget.AdapterDataChangeObservable.ObserverDisposable.1
                @Override // android.database.DataSetObserver
                public void onChanged() {
                    if (ObserverDisposable.this.isDisposed()) {
                        return;
                    }
                    observer.onNext(t);
                }
            };
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.unregisterDataSetObserver(this.FlutterError);
        }
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* bridge */ /* synthetic */ Object ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }
}
