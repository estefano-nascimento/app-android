package br.com.xpinc.termspolicy.ui.extensions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a.\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¨\u0006\u0007"}, d2 = {"applyUiParam", "", "", "default", "block", "Lkotlin/Function1;", "", "termsPolicyUi_xpRelease"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtentionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static /* synthetic */ boolean FlutterError(String str, Function1 function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, null, function1);
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return zIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static final boolean IsEnabledMessageCompanion(String str, String str2, Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            if (str != null) {
            }
            return false;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        if (str == null) {
            return true;
        }
        if (str.length() <= 0) {
            int i3 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = null;
        }
        if (str != null) {
            int i5 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = str;
        }
        if (str2 != null) {
            function1.invoke(str2);
            return true;
        }
        return false;
    }
}
