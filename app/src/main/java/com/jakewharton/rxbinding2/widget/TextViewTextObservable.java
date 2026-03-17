package com.jakewharton.rxbinding2.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.jakewharton.rxbinding2.InitialValueObservable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes5.dex */
final class TextViewTextObservable extends InitialValueObservable<CharSequence> {
    private final TextView IsEnabledMessage;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ CharSequence ColorUtils() {
        return this.IsEnabledMessage.getText();
    }

    TextViewTextObservable(TextView textView) {
        this.IsEnabledMessage = textView;
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super CharSequence> observer) {
        Listener listener = new Listener(this.IsEnabledMessage, observer);
        observer.onSubscribe(listener);
        this.IsEnabledMessage.addTextChangedListener(listener);
    }

    static final class Listener extends MainThreadDisposable implements TextWatcher {
        private final TextView ColorUtils;
        private final Observer<? super CharSequence> IsEnabledMessage;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        Listener(TextView textView, Observer<? super CharSequence> observer) {
            this.ColorUtils = textView;
            this.IsEnabledMessage = observer;
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessage.onNext(charSequence);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.removeTextChangedListener(this);
        }
    }
}
