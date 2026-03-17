package br.com.xp.shared.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class FragmentExtensionsKt$$ExternalSyntheticLambda3 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        Throwable th = (Throwable) obj;
        if (i2 % 2 != 0) {
            FragmentExtensionsKt.$r8$lambda$gFzh4XdATWmhNHfBDZ3F6gX9SAY(th);
            throw null;
        }
        Unit unit$r8$lambda$gFzh4XdATWmhNHfBDZ3F6gX9SAY = FragmentExtensionsKt.$r8$lambda$gFzh4XdATWmhNHfBDZ3F6gX9SAY(th);
        int i3 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit$r8$lambda$gFzh4XdATWmhNHfBDZ3F6gX9SAY;
        }
        throw null;
    }
}
