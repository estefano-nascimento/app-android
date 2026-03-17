package com.jakewharton.rxbinding2.widget;

import android.widget.CompoundButton;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxCompoundButton$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ CompoundButton ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtilsCompanion.setChecked(((Boolean) obj).booleanValue());
    }
}
