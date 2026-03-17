package com.jakewharton.rxbinding2.widget;

import android.widget.SearchView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxSearchView$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ SearchView ColorUtilsCompanion;
    public final /* synthetic */ boolean IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtilsCompanion.setQuery((CharSequence) obj, this.IsEnabledMessageCompanion);
    }
}
