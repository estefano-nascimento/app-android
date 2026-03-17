package com.jakewharton.rxbinding2.support.v4.view;

import androidx.viewpager.widget.ViewPager;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RxViewPager$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ ViewPager ColorUtils;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        this.ColorUtils.setCurrentItem(((Integer) obj).intValue());
    }
}
