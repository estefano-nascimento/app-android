package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_TabLayoutSelectionUnselectedEvent extends TabLayoutSelectionUnselectedEvent {
    private final TabLayout.Tab ColorUtilsCompanion;
    private final TabLayout IsEnabledMessageCompanion;

    AutoValue_TabLayoutSelectionUnselectedEvent(TabLayout tabLayout, TabLayout.Tab tab) {
        if (tabLayout == null) {
            throw new NullPointerException("Null view");
        }
        this.IsEnabledMessageCompanion = tabLayout;
        if (tab == null) {
            throw new NullPointerException("Null tab");
        }
        this.ColorUtilsCompanion = tab;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabLayoutSelectionUnselectedEvent{view=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", tab=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TabLayoutSelectionUnselectedEvent)) {
            return false;
        }
        TabLayoutSelectionUnselectedEvent tabLayoutSelectionUnselectedEvent = (TabLayoutSelectionUnselectedEvent) obj;
        return this.IsEnabledMessageCompanion.equals(tabLayoutSelectionUnselectedEvent.ColorUtilsCompanion()) && this.ColorUtilsCompanion.equals(tabLayoutSelectionUnselectedEvent.ColorUtils());
    }

    public final int hashCode() {
        return ((this.IsEnabledMessageCompanion.hashCode() ^ 1000003) * 1000003) ^ this.ColorUtilsCompanion.hashCode();
    }

    @Override // com.jakewharton.rxbinding2.support.design.widget.TabLayoutSelectionEvent
    public final TabLayout ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.support.design.widget.TabLayoutSelectionEvent
    public final TabLayout.Tab ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
