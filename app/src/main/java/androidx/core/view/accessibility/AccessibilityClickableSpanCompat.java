package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class AccessibilityClickableSpanCompat extends ClickableSpan {
    private final int ColorUtils;
    private final AccessibilityNodeInfoCompat FlutterError;
    private final int IsEnabledMessageCompanion;

    public AccessibilityClickableSpanCompat(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i2) {
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = accessibilityNodeInfoCompat;
        this.ColorUtils = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.IsEnabledMessageCompanion);
        this.FlutterError.IsEnabledMessageCompanion(this.ColorUtils, bundle);
    }
}
