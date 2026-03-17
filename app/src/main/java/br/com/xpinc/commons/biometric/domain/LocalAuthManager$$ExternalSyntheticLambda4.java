package br.com.xpinc.commons.biometric.domain;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class LocalAuthManager$$ExternalSyntheticLambda4 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return LocalAuthManager.FlutterError();
        }
        LocalAuthManager.FlutterError();
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
