package com.jakewharton.rxbinding2.support.v4.widget;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxSwipeRefreshLayout$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ SwipeRefreshLayout IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.IsEnabledMessage.setRefreshing(((Boolean) obj).booleanValue());
    }
}
