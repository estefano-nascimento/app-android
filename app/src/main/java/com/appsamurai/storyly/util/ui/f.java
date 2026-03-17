package com.appsamurai.storyly.util.ui;

import android.view.View;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends AccessibilityDelegateCompat {
    public static final void a(View view) {
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (view != null && !view.hasOnClickListeners()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.util.ui.f$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    f.m698x4e1a36cb(view2);
                }
            });
        }
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        if (accessibilityNodeInfoCompat != null) {
            accessibilityNodeInfoCompat.IsEnabledMessage(TextView.class.getName());
            accessibilityNodeInfoCompat.IsEnabledMessageCompanion(AccessibilityNodeInfoCompat.AccessibilityActionCompat.IsEnabledMessage);
            accessibilityNodeInfoCompat.IsEnabledMessageCompanion(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$onInitializeAccessibilityNodeInfo$-Landroid-view-View-Landroidx-core-view-accessibility-AccessibilityNodeInfoCompat--V, reason: not valid java name */
    public static /* synthetic */ void m698x4e1a36cb(View view) {
        Callback.onClick_enter(view);
        try {
            a(view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
