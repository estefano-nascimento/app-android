package com.jakewharton.rxbinding2.widget;

import android.widget.TextView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxTextView$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ TextView ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        TextView textView = this.ColorUtilsCompanion;
        textView.setError(textView.getContext().getResources().getText(((Integer) obj).intValue()));
    }
}
