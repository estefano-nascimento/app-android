package br.com.xpinc.treasury.main.data;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class TreasuryRemoteConfigImpl$$ExternalSyntheticLambda0 implements Callable {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ TreasuryRemoteConfigImpl IsEnabledMessageCompanion;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            TreasuryRemoteConfigImpl.FlutterError(this.IsEnabledMessageCompanion);
            throw null;
        }
        Boolean boolFlutterError = TreasuryRemoteConfigImpl.FlutterError(this.IsEnabledMessageCompanion);
        int i3 = IsEnabledMessage + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return boolFlutterError;
    }
}
