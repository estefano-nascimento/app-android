package com.xpinc.soma.utils;

import android.content.Context;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AccessibilityExtensionsKt {
    public static /* synthetic */ void IsEnabledMessageCompanion(final View view, final boolean z, final boolean z2, final String str, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        ViewCompat.ColorUtils(view, new AccessibilityDelegateCompat() { // from class: com.xpinc.soma.utils.AccessibilityExtensionsKt$setupViewForAccessibility$1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View p0, AccessibilityNodeInfoCompat p1) {
                String name;
                Intrinsics.checkNotNullParameter(p1, "");
                super.onInitializeAccessibilityNodeInfo(p0, p1);
                boolean z3 = z;
                boolean z4 = z2;
                View view2 = view;
                String str2 = str;
                p1.WakelockPlusApiCompanionExternalSyntheticLambda1(true);
                p1.WakelockPlusApiCompanioncodec2(z3);
                if (z4) {
                    name = "android.widget.Button";
                } else {
                    name = view2.getClass().getName();
                }
                p1.IsEnabledMessage(name);
                p1.ColorUtilsCompanion((CharSequence) str2);
            }
        });
    }

    public static /* synthetic */ void ColorUtils(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        if (ContextExtensionKt.ColorUtilsCompanion(context)) {
            view.postDelayed(new Runnable() { // from class: com.xpinc.soma.utils.AccessibilityExtensionsKt$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AccessibilityExtensionsKt.IsEnabledMessageCompanion(view);
                }
            }, 300L);
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.performAccessibilityAction(64, null);
    }
}
