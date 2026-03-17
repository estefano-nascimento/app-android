package com.jakewharton.rxbinding2.support.design.widget;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes10.dex */
public final class RxFloatingActionButton {
    static /* synthetic */ void IsEnabledMessageCompanion(FloatingActionButton floatingActionButton, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            floatingActionButton.show();
        } else {
            floatingActionButton.hide();
        }
    }

    private RxFloatingActionButton() {
        throw new AssertionError("No instances.");
    }
}
