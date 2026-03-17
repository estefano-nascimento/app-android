package br.com.xpinc.commons.biometric.domain;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class LocalAuthManager$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = Kangaroo.FlutterError();
        Unit unit = (Unit) LocalAuthManager.ColorUtils(new Object[0], Kangaroo.FlutterError(), Kangaroo.FlutterError(), 1417372806, Kangaroo.FlutterError(), iFlutterError, -1417372806);
        int i4 = ColorUtils + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }
}
