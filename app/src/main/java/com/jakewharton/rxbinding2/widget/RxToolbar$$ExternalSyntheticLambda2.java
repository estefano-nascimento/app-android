package com.jakewharton.rxbinding2.widget;

import android.widget.Toolbar;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxToolbar$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ Toolbar IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessage.setSubtitle((CharSequence) obj);
    }
}
