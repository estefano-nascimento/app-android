package com.jakewharton.rxbinding2.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.jakewharton.rxbinding2.InitialValueObservable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class TextViewTextChangeEventObservable extends InitialValueObservable<TextViewTextChangeEvent> {
    private final TextView ColorUtils;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ TextViewTextChangeEvent ColorUtils() {
        TextView textView = this.ColorUtils;
        return TextViewTextChangeEvent.FlutterError(textView, textView.getText(), 0, 0, 0);
    }

    TextViewTextChangeEventObservable(TextView textView) {
        this.ColorUtils = textView;
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super TextViewTextChangeEvent> observer) {
        Listener listener = new Listener(this.ColorUtils, observer);
        observer.onSubscribe(listener);
        this.ColorUtils.addTextChangedListener(listener);
    }

    static final class Listener extends MainThreadDisposable implements TextWatcher {
        private final Observer<? super TextViewTextChangeEvent> ColorUtils;
        private final TextView IsEnabledMessage;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        Listener(TextView textView, Observer<? super TextViewTextChangeEvent> observer) {
            this.IsEnabledMessage = textView;
            this.ColorUtils = observer;
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (isDisposed()) {
                return;
            }
            this.ColorUtils.onNext(TextViewTextChangeEvent.FlutterError(this.IsEnabledMessage, charSequence, i, i2, i3));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.IsEnabledMessage.removeTextChangedListener(this);
        }
    }
}
