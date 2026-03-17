package com.appsamurai.storyly.util.ui;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static final View a(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.performAccessibilityAction(64, null);
        view.sendAccessibilityEvent(4);
        return view;
    }

    public static final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setImportantForAccessibility(4);
    }

    public static final void a(View view, AccessibilityDelegateCompat accessibilityDelegateCompat) {
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(accessibilityDelegateCompat, "");
        ViewCompat.ColorUtils(view, accessibilityDelegateCompat);
    }
}
