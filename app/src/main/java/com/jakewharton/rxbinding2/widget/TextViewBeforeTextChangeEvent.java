package com.jakewharton.rxbinding2.widget;

import android.widget.TextView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class TextViewBeforeTextChangeEvent {
    public abstract TextView ColorUtils();

    public abstract int ColorUtilsCompanion();

    public abstract int FlutterError();

    public abstract int IsEnabledMessage();

    public abstract CharSequence IsEnabledMessageCompanion();

    public static TextViewBeforeTextChangeEvent FlutterError(TextView textView, CharSequence charSequence, int i, int i2, int i3) {
        return new AutoValue_TextViewBeforeTextChangeEvent(textView, charSequence, i, i2, i3);
    }

    TextViewBeforeTextChangeEvent() {
    }
}
