package com.jakewharton.rxbinding2.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.jakewharton.rxbinding2.InitialValueObservable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class TextViewAfterTextChangeEventObservable extends InitialValueObservable<TextViewAfterTextChangeEvent> {
    private final TextView ColorUtilsCompanion;

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final /* synthetic */ TextViewAfterTextChangeEvent ColorUtils() {
        TextView textView = this.ColorUtilsCompanion;
        return TextViewAfterTextChangeEvent.ColorUtils(textView, textView.getEditableText());
    }

    @Override // com.jakewharton.rxbinding2.InitialValueObservable
    public final void ColorUtils(Observer<? super TextViewAfterTextChangeEvent> observer) {
        Listener listener = new Listener(this.ColorUtilsCompanion, observer);
        observer.onSubscribe(listener);
        this.ColorUtilsCompanion.addTextChangedListener(listener);
    }

    static final class Listener extends MainThreadDisposable implements TextWatcher {
        private final Observer<? super TextViewAfterTextChangeEvent> ColorUtils;
        private final TextView ColorUtilsCompanion;

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        Listener(TextView textView, Observer<? super TextViewAfterTextChangeEvent> observer) {
            this.ColorUtilsCompanion = textView;
            this.ColorUtils = observer;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            this.ColorUtils.onNext(TextViewAfterTextChangeEvent.ColorUtils(this.ColorUtilsCompanion, editable));
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtilsCompanion.removeTextChangedListener(this);
        }
    }
}
