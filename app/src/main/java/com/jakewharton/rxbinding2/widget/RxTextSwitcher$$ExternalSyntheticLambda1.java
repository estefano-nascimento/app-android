package com.jakewharton.rxbinding2.widget;

import android.widget.TextSwitcher;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxTextSwitcher$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ TextSwitcher IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessageCompanion.setCurrentText((CharSequence) obj);
    }
}
