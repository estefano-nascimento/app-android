package com.jakewharton.rxbinding2.view;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes10.dex */
public abstract class MenuItemActionViewExpandEvent extends MenuItemActionViewEvent {
    public static MenuItemActionViewExpandEvent FlutterError(MenuItem menuItem) {
        return new AutoValue_MenuItemActionViewExpandEvent(menuItem);
    }

    MenuItemActionViewExpandEvent() {
    }
}
