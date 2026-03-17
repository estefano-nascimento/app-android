package br.com.xpinc.finance.extensions;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/content/Context;", "", "p0", "", "ColorUtils", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FinanceContextExtKt {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final Integer ColorUtils(Context context, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            Integer.valueOf(context.getResources().getIdentifier(str, "drawable", context.getPackageName())).intValue();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier(str, "drawable", context.getPackageName()));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        int i3 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return numValueOf;
        }
        throw null;
    }
}
