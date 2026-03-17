package com.jakewharton.rxbinding2.widget;

import android.widget.AutoCompleteTextView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxAutoCompleteTextView$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ AutoCompleteTextView ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtilsCompanion.setThreshold(((Integer) obj).intValue());
    }
}
