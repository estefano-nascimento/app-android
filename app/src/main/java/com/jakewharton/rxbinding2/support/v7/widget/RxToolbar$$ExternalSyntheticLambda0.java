package com.jakewharton.rxbinding2.support.v7.widget;

import androidx.appcompat.widget.Toolbar;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxToolbar$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ Toolbar IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessage.setTitle(((Integer) obj).intValue());
    }
}
