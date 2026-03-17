package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes10.dex */
public final class RxTabLayout {
    static /* synthetic */ void FlutterError(TabLayout tabLayout, Integer num) throws Exception {
        if (num.intValue() < 0 || num.intValue() >= tabLayout.getTabCount()) {
            StringBuilder sb = new StringBuilder("No tab for index ");
            sb.append(num);
            throw new IllegalArgumentException(sb.toString());
        }
        tabLayout.getTabAt(num.intValue()).select();
    }

    private RxTabLayout() {
        throw new AssertionError("No instances.");
    }
}
