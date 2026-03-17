package com.jakewharton.rxbinding2.support.v7.widget;

import androidx.appcompat.widget.SearchView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxSearchView$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ boolean ColorUtils;
    public final /* synthetic */ SearchView FlutterError;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.FlutterError.setQuery((CharSequence) obj, this.ColorUtils);
    }
}
