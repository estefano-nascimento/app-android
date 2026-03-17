package br.com.xpinc.mobile.commons.debugging.base.shortcuts;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/content/Context;", "p0", "Lkotlin/Function0;", "", "p1", "ColorUtils", "(Landroid/content/Context;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DebuggingShortcutsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final void ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        int i4 = IsEnabledMessage + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
