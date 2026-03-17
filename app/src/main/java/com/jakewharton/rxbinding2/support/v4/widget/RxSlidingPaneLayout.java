package com.jakewharton.rxbinding2.support.v4.widget;

import androidx.slidingpanelayout.widget.SlidingPaneLayout;

/* JADX INFO: loaded from: classes10.dex */
public final class RxSlidingPaneLayout {
    static /* synthetic */ void ColorUtils(SlidingPaneLayout slidingPaneLayout, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            slidingPaneLayout.IsEnabledMessage();
        } else {
            slidingPaneLayout.ColorUtils();
        }
    }

    private RxSlidingPaneLayout() {
        throw new AssertionError("No instances.");
    }
}
