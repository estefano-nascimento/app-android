package br.com.xpinc.login.tokenlegacy.visualization.data.datasource;

import br.com.xpinc.login.tokenlegacy.visualization.data.model.XpOtpRequest;
import io.reactivex.SingleSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpOtpDataSourceImpl$$ExternalSyntheticLambda11 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ XpOtpRequest IsEnabledMessage;
    public final /* synthetic */ XpOtpDataSourceImpl IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpOtpDataSourceImpl xpOtpDataSourceImpl = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return XpOtpDataSourceImpl.FlutterError(xpOtpDataSourceImpl, this.IsEnabledMessage, (String) obj);
        }
        SingleSource singleSourceFlutterError = XpOtpDataSourceImpl.FlutterError(xpOtpDataSourceImpl, this.IsEnabledMessage, (String) obj);
        int i4 = 78 / 0;
        return singleSourceFlutterError;
    }
}
