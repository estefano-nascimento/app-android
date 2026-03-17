package br.com.xpinc.antifraud;

import br.com.xpinc.antifraud.common.log.AntifraudEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class AntifraudSDK$$ExternalSyntheticLambda1 implements Function1 {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ AntifraudSDK ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = AntifraudSDK.IsEnabledMessageCompanion(this.ColorUtils, (AntifraudEvent) obj);
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
