package com.jakewharton.rxbinding2.widget;

import android.widget.RadioGroup;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes5.dex */
final class RadioGroupCheckedChangeObservable extends InitialValueObservable<Integer> {
    private final RadioGroup IsEnabledMessage;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ Integer ColorUtils() {
        return Integer.valueOf(this.IsEnabledMessage.getCheckedRadioButtonId());
    }

    RadioGroupCheckedChangeObservable(RadioGroup radioGroup) {
        this.IsEnabledMessage = radioGroup;
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super Integer> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            Listener listener = new Listener(this.IsEnabledMessage, observer);
            this.IsEnabledMessage.setOnCheckedChangeListener(listener);
            observer.onSubscribe(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements RadioGroup.OnCheckedChangeListener {
        private int FlutterError = -1;
        private final Observer<? super Integer> IsEnabledMessage;
        private final RadioGroup IsEnabledMessageCompanion;

        Listener(RadioGroup radioGroup, Observer<? super Integer> observer) {
            this.IsEnabledMessageCompanion = radioGroup;
            this.IsEnabledMessage = observer;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public final void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (isDisposed() || i == this.FlutterError) {
                return;
            }
            this.FlutterError = i;
            this.IsEnabledMessage.onNext(Integer.valueOf(i));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessageCompanion.setOnCheckedChangeListener(null);
        }
    }
}
