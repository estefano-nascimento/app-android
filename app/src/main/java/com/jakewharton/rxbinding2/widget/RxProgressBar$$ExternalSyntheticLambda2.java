package com.jakewharton.rxbinding2.widget;

import android.widget.ProgressBar;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxProgressBar$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ ProgressBar IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessage.setProgress(((Integer) obj).intValue());
    }
}
