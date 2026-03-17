package com.jakewharton.rxbinding2.view;

import android.view.View;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxView$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ View IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessage.setEnabled(((Boolean) obj).booleanValue());
    }
}
