package br.com.xpinc.login.tokenlegacy.visualization.data.datasource;

import br.com.xpinc.login.tokenlegacy.visualization.data.model.PersistedOtpData;
import java.util.Date;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpOtpGeneratorDataValidationImpl$$ExternalSyntheticLambda0 implements Callable {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ XpOtpGeneratorDataValidationImpl ColorUtilsCompanion;
    public final /* synthetic */ Date IsEnabledMessageCompanion;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PersistedOtpData persistedOtpDataFlutterError = XpOtpGeneratorDataValidationImpl.FlutterError(this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessageCompanion);
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return persistedOtpDataFlutterError;
    }
}
