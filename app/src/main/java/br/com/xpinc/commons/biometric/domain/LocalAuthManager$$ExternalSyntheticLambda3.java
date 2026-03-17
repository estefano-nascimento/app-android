package br.com.xpinc.commons.biometric.domain;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class LocalAuthManager$$ExternalSyntheticLambda3 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = Kangaroo.FlutterError();
        Unit unit = (Unit) LocalAuthManager.ColorUtils(new Object[0], Kangaroo.FlutterError(), Kangaroo.FlutterError(), 210405597, Kangaroo.FlutterError(), iFlutterError, -210405595);
        int i4 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
