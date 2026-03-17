package com.jakewharton.rxbinding2.view;

import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
public final class RxView {
    static /* synthetic */ void ColorUtilsCompanion(View view, int i, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            i = 0;
        }
        view.setVisibility(i);
    }

    private RxView() {
        throw new AssertionError("No instances.");
    }
}
