package br.com.xpinc.login.tokenlegacy.storage.data.cache;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenStorageImpl$$ExternalSyntheticLambda3 implements Callable {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ XpTokenStorageImpl FlutterError;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = XpTokenStorageImpl.ColorUtilsCompanion(this.FlutterError, this.ColorUtils);
        int i4 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtilsCompanion;
    }
}
