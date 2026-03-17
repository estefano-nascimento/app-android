package br.com.xpinc.commons.biometric.domain;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class LocalAuthManager$$ExternalSyntheticLambda1 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = LocalAuthManager.ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
