package com.jakewharton.rxbinding2.view;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_MenuItemActionViewCollapseEvent extends MenuItemActionViewCollapseEvent {
    private final MenuItem IsEnabledMessage;

    AutoValue_MenuItemActionViewCollapseEvent(MenuItem menuItem) {
        if (menuItem == null) {
            throw new NullPointerException("Null menuItem");
        }
        this.IsEnabledMessage = menuItem;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuItemActionViewCollapseEvent{menuItem=");
        sb.append(this.IsEnabledMessage);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MenuItemActionViewCollapseEvent) {
            return this.IsEnabledMessage.equals(((MenuItemActionViewCollapseEvent) obj).ColorUtils());
        }
        return false;
    }

    public final int hashCode() {
        return this.IsEnabledMessage.hashCode() ^ 1000003;
    }

    @Override // com.jakewharton.rxbinding2.view.MenuItemActionViewEvent
    public final MenuItem ColorUtils() {
        return this.IsEnabledMessage;
    }
}
