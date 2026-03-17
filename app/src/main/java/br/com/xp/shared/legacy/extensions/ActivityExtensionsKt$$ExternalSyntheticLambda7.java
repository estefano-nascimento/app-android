package br.com.xp.shared.legacy.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda7 implements Function1 {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit$r8$lambda$5djqWOYotf8yaz4ol3ImRaYE4WI = ActivityExtensionsKt.$r8$lambda$5djqWOYotf8yaz4ol3ImRaYE4WI((Throwable) obj);
        int i4 = FlutterError + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return unit$r8$lambda$5djqWOYotf8yaz4ol3ImRaYE4WI;
    }
}
