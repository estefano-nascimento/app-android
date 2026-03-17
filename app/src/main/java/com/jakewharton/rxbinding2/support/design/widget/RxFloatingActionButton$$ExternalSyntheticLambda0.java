package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxFloatingActionButton$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ FloatingActionButton ColorUtils;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        RxFloatingActionButton.IsEnabledMessageCompanion(this.ColorUtils, (Boolean) obj);
    }
}
