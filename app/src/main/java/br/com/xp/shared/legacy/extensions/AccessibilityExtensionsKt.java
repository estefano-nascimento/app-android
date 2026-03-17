package br.com.xp.shared.legacy.extensions;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AccessibilityExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    private static final void IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        view.sendAccessibilityEvent(8);
        int i4 = FlutterError + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$qOuK7VSugbyE1m3nSE3-v2lv9qo, reason: not valid java name */
    public static /* synthetic */ void m413$r8$lambda$qOuK7VSugbyE1m3nSE3v2lv9qo(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(view);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
