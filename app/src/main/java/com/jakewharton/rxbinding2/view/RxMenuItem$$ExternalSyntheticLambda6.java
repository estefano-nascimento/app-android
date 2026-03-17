package com.jakewharton.rxbinding2.view;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxMenuItem$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ MenuItem FlutterError;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.FlutterError.setIcon((Drawable) obj);
    }
}
