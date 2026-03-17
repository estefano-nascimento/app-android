package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_TabLayoutSelectionSelectedEvent extends TabLayoutSelectionSelectedEvent {
    private final TabLayout ColorUtils;
    private final TabLayout.Tab IsEnabledMessage;

    AutoValue_TabLayoutSelectionSelectedEvent(TabLayout tabLayout, TabLayout.Tab tab) {
        if (tabLayout == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtils = tabLayout;
        if (tab == null) {
            throw new NullPointerException("Null tab");
        }
        this.IsEnabledMessage = tab;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabLayoutSelectionSelectedEvent{view=");
        sb.append(this.ColorUtils);
        sb.append(", tab=");
        sb.append(this.IsEnabledMessage);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TabLayoutSelectionSelectedEvent)) {
            return false;
        }
        TabLayoutSelectionSelectedEvent tabLayoutSelectionSelectedEvent = (TabLayoutSelectionSelectedEvent) obj;
        return this.ColorUtils.equals(tabLayoutSelectionSelectedEvent.ColorUtilsCompanion()) && this.IsEnabledMessage.equals(tabLayoutSelectionSelectedEvent.ColorUtils());
    }

    public final int hashCode() {
        return ((this.ColorUtils.hashCode() ^ 1000003) * 1000003) ^ this.IsEnabledMessage.hashCode();
    }

    @Override // com.jakewharton.rxbinding2.support.design.widget.TabLayoutSelectionEvent
    public final TabLayout ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.support.design.widget.TabLayoutSelectionEvent
    public final TabLayout.Tab ColorUtils() {
        return this.IsEnabledMessage;
    }
}
