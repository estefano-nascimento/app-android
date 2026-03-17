package com.jakewharton.rxbinding2.view;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes10.dex */
public abstract class MenuItemActionViewCollapseEvent extends MenuItemActionViewEvent {
    public static MenuItemActionViewCollapseEvent ColorUtils(MenuItem menuItem) {
        return new AutoValue_MenuItemActionViewCollapseEvent(menuItem);
    }

    MenuItemActionViewCollapseEvent() {
    }
}
