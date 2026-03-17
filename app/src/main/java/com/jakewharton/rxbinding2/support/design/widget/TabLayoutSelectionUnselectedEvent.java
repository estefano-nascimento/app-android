package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes10.dex */
public abstract class TabLayoutSelectionUnselectedEvent extends TabLayoutSelectionEvent {
    public static TabLayoutSelectionUnselectedEvent IsEnabledMessageCompanion(TabLayout tabLayout, TabLayout.Tab tab) {
        return new AutoValue_TabLayoutSelectionUnselectedEvent(tabLayout, tab);
    }

    TabLayoutSelectionUnselectedEvent() {
    }
}
