package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes10.dex */
public abstract class TabLayoutSelectionReselectedEvent extends TabLayoutSelectionEvent {
    public static TabLayoutSelectionReselectedEvent ColorUtils(TabLayout tabLayout, TabLayout.Tab tab) {
        return new AutoValue_TabLayoutSelectionReselectedEvent(tabLayout, tab);
    }

    TabLayoutSelectionReselectedEvent() {
    }
}
