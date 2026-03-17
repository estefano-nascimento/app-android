package com.jakewharton.rxbinding2.widget;

import android.view.View;
import android.widget.AdapterView;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class AdapterViewSelectionObservable extends InitialValueObservable<AdapterViewSelectionEvent> {
    private final AdapterView<?> ColorUtilsCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ AdapterViewSelectionEvent ColorUtils() {
        int selectedItemPosition = this.ColorUtilsCompanion.getSelectedItemPosition();
        if (selectedItemPosition == -1) {
            return AdapterViewNothingSelectionEvent.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        }
        return AdapterViewItemSelectionEvent.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtilsCompanion.getSelectedView(), selectedItemPosition, this.ColorUtilsCompanion.getSelectedItemId());
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super AdapterViewSelectionEvent> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.ColorUtilsCompanion, observer);
            this.ColorUtilsCompanion.setOnItemSelectedListener(listener);
            observer.onSubscribe(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements AdapterView.OnItemSelectedListener {
        private final AdapterView<?> ColorUtils;
        private final Observer<? super AdapterViewSelectionEvent> ColorUtilsCompanion;

        Listener(AdapterView<?> adapterView, Observer<? super AdapterViewSelectionEvent> observer) {
            this.ColorUtils = adapterView;
            this.ColorUtilsCompanion = observer;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            Callback.onItemSelected_enter(view, i);
            try {
                if (!isDisposed()) {
                    this.ColorUtilsCompanion.onNext(AdapterViewItemSelectionEvent.IsEnabledMessageCompanion(adapterView, view, i, j));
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
            this.ColorUtilsCompanion.onNext(AdapterViewNothingSelectionEvent.IsEnabledMessageCompanion(adapterView));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setOnItemSelectedListener(null);
        }
    }
}
