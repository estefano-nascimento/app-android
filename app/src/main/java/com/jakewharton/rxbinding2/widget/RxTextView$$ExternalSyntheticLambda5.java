package com.jakewharton.rxbinding2.widget;

import android.widget.TextView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxTextView$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ TextView IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessage.setTextColor(((Integer) obj).intValue());
    }
}
