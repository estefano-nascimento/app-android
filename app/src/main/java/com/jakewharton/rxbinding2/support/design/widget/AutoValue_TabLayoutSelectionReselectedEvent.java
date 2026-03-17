package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_TabLayoutSelectionReselectedEvent extends TabLayoutSelectionReselectedEvent {
    private final TabLayout ColorUtilsCompanion;
    private final TabLayout.Tab FlutterError;

    AutoValue_TabLayoutSelectionReselectedEvent(TabLayout tabLayout, TabLayout.Tab tab) {
        if (tabLayout == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtilsCompanion = tabLayout;
        if (tab == null) {
            throw new NullPointerException("Null tab");
        }
        this.FlutterError = tab;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabLayoutSelectionReselectedEvent{view=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", tab=");
        sb.append(this.FlutterError);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TabLayoutSelectionReselectedEvent)) {
            return false;
        }
        TabLayoutSelectionReselectedEvent tabLayoutSelectionReselectedEvent = (TabLayoutSelectionReselectedEvent) obj;
        return this.ColorUtilsCompanion.equals(tabLayoutSelectionReselectedEvent.ColorUtilsCompanion()) && this.FlutterError.equals(tabLayoutSelectionReselectedEvent.ColorUtils());
    }

    public final int hashCode() {
        return ((this.ColorUtilsCompanion.hashCode() ^ 1000003) * 1000003) ^ this.FlutterError.hashCode();
    }

    @Override // com.jakewharton.rxbinding2.support.design.widget.TabLayoutSelectionEvent
    public final TabLayout ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.support.design.widget.TabLayoutSelectionEvent
    public final TabLayout.Tab ColorUtils() {
        return this.FlutterError;
    }
}
