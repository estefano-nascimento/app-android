package com.jakewharton.rxbinding2.view;

import android.view.View;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxView$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ View ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtilsCompanion.setPressed(((Boolean) obj).booleanValue());
    }
}
