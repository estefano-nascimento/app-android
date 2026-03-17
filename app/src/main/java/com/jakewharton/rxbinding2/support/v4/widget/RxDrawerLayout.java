package com.jakewharton.rxbinding2.support.v4.widget;

import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: loaded from: classes10.dex */
public final class RxDrawerLayout {
    static /* synthetic */ void IsEnabledMessage(DrawerLayout drawerLayout, int i, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            drawerLayout.ColorUtils(i);
        } else {
            drawerLayout.IsEnabledMessageCompanion(i);
        }
    }

    private RxDrawerLayout() {
        throw new AssertionError("No instances.");
    }
}
