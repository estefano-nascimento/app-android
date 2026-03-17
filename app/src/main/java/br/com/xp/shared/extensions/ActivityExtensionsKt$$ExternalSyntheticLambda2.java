package br.com.xp.shared.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        Throwable th = (Throwable) obj;
        if (i2 % 2 == 0) {
            ActivityExtensionsKt.m407$r8$lambda$TeVGjyGOqR6L0Tc_N90q2S2iY(th);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Unit unitM407$r8$lambda$TeVGjyGOqR6L0Tc_N90q2S2iY = ActivityExtensionsKt.m407$r8$lambda$TeVGjyGOqR6L0Tc_N90q2S2iY(th);
        int i3 = IsEnabledMessageCompanion + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unitM407$r8$lambda$TeVGjyGOqR6L0Tc_N90q2S2iY;
    }
}
