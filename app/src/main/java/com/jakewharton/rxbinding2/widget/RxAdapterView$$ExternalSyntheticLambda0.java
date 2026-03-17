package com.jakewharton.rxbinding2.widget;

import android.widget.AdapterView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxAdapterView$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ AdapterView IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessage.setSelection(((Integer) obj).intValue());
    }
}
