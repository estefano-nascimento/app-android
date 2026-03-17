package com.jakewharton.rxbinding2.widget;

import android.widget.TextView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxTextView$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ TextView FlutterError;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.FlutterError.setText((CharSequence) obj);
    }
}
