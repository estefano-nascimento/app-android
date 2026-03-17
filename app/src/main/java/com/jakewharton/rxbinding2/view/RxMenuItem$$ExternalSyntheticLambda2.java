package com.jakewharton.rxbinding2.view;

import android.view.MenuItem;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxMenuItem$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ MenuItem ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtilsCompanion.setChecked(((Boolean) obj).booleanValue());
    }
}
