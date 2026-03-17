package com.jakewharton.rxbinding2.widget;

import android.widget.TextView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class TextViewTextChangeEvent {
    public abstract int ColorUtils();

    public abstract int ColorUtilsCompanion();

    public abstract TextView FlutterError();

    public abstract int IsEnabledMessage();

    public abstract CharSequence IsEnabledMessageCompanion();

    public static TextViewTextChangeEvent FlutterError(TextView textView, CharSequence charSequence, int i, int i2, int i3) {
        return new AutoValue_TextViewTextChangeEvent(textView, charSequence, i, i2, i3);
    }

    TextViewTextChangeEvent() {
    }
}
