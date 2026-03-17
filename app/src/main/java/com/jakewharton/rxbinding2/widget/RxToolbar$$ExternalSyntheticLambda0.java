package com.jakewharton.rxbinding2.widget;

import android.widget.Toolbar;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxToolbar$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ Toolbar ColorUtils;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtils.setSubtitle(((Integer) obj).intValue());
    }
}
