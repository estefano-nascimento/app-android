package com.xpinc.soma.controllers;

import androidx.viewpager2.widget.ViewPager2;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/xpinc/soma/controllers/SomaPageControl$configureWithViewPager$1;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "p0", "", "onPageSelected", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaPageControl$configureWithViewPager$1 extends ViewPager2.OnPageChangeCallback {
    final /* synthetic */ SomaPageControl IsEnabledMessage;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int p0) {
        super.onPageSelected(p0);
        this.IsEnabledMessage.setDotSelectedIndex(p0);
    }
}
