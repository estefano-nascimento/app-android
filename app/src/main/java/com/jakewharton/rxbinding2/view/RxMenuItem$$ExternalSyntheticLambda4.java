package com.jakewharton.rxbinding2.view;

import android.view.MenuItem;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxMenuItem$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ MenuItem IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessage.setTitle(((Integer) obj).intValue());
    }
}
