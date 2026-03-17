package com.jakewharton.rxbinding2.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.jakewharton.rxbinding2.InitialValueObservable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class TextViewBeforeTextChangeEventObservable extends InitialValueObservable<TextViewBeforeTextChangeEvent> {
    private final TextView IsEnabledMessageCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ TextViewBeforeTextChangeEvent ColorUtils() {
        TextView textView = this.IsEnabledMessageCompanion;
        return TextViewBeforeTextChangeEvent.FlutterError(textView, textView.getText(), 0, 0, 0);
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super TextViewBeforeTextChangeEvent> observer) {
        Listener listener = new Listener(this.IsEnabledMessageCompanion, observer);
        observer.onSubscribe(listener);
        this.IsEnabledMessageCompanion.addTextChangedListener(listener);
    }

    static final class Listener extends MainThreadDisposable implements TextWatcher {
        private final TextView ColorUtils;
        private final Observer<? super TextViewBeforeTextChangeEvent> FlutterError;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        Listener(TextView textView, Observer<? super TextViewBeforeTextChangeEvent> observer) {
            this.ColorUtils = textView;
            this.FlutterError = observer;
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (isDisposed()) {
                return;
            }
            this.FlutterError.onNext(TextViewBeforeTextChangeEvent.FlutterError(this.ColorUtils, charSequence, i, i2, i3));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.removeTextChangedListener(this);
        }
    }
}
