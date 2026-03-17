package br.com.xp.shared.legacy.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit$r8$lambda$Kovu5rf4uCjOgHfUHQAhyWTeCfg = ActivityExtensionsKt.$r8$lambda$Kovu5rf4uCjOgHfUHQAhyWTeCfg((Throwable) obj);
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit$r8$lambda$Kovu5rf4uCjOgHfUHQAhyWTeCfg;
    }
}
