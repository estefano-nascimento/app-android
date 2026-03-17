package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes10.dex */
final class AdapterViewItemLongClickEventObservable extends Observable<AdapterViewItemLongClickEvent> {
    private final AdapterView<?> ColorUtils;
    private final Predicate<? super AdapterViewItemLongClickEvent> FlutterError;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super AdapterViewItemLongClickEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtils, observer, this.FlutterError);
            observer.onSubscribe(listener);
            this.ColorUtils.setOnItemLongClickListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements AdapterView.OnItemLongClickListener {
        private final Observer<? super AdapterViewItemLongClickEvent> ColorUtils;
        private final Predicate<? super AdapterViewItemLongClickEvent> ColorUtilsCompanion;
        private final AdapterView<?> FlutterError;

        Listener(AdapterView<?> adapterView, Observer<? super AdapterViewItemLongClickEvent> observer, Predicate<? super AdapterViewItemLongClickEvent> predicate) {
            this.FlutterError = adapterView;
            this.ColorUtils = observer;
            this.ColorUtilsCompanion = predicate;
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public final boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (isDisposed()) {
                return false;
            }
            AdapterViewItemLongClickEvent adapterViewItemLongClickEventIsEnabledMessage = AdapterViewItemLongClickEvent.IsEnabledMessage(adapterView, view, i, j);
            try {
                if (!this.ColorUtilsCompanion.test(adapterViewItemLongClickEventIsEnabledMessage)) {
                    return false;
                }
                this.ColorUtils.onNext(adapterViewItemLongClickEventIsEnabledMessage);
                return true;
            } catch (Exception e) {
                this.ColorUtils.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.FlutterError.setOnItemLongClickListener(null);
        }
    }
}
