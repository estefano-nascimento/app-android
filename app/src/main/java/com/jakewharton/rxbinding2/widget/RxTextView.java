package com.jakewharton.rxbinding2.widget;

import android.widget.TextView;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class RxTextView {
    public static InitialValueObservable<CharSequence> IsEnabledMessageCompanion(TextView textView) {
        Preconditions.IsEnabledMessageCompanion(textView, "view == null");
        return new TextViewTextObservable(textView);
    }

    public static InitialValueObservable<TextViewTextChangeEvent> ColorUtils(TextView textView) {
        Preconditions.IsEnabledMessageCompanion(textView, "view == null");
        return new TextViewTextChangeEventObservable(textView);
    }

    private RxTextView() {
        throw new AssertionError("No instances.");
    }
}
