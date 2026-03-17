package com.jakewharton.rxbinding2.widget;

import android.widget.CheckedTextView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxCheckedTextView$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ CheckedTextView FlutterError;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.FlutterError.setChecked(((Boolean) obj).booleanValue());
    }
}
