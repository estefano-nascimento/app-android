package br.com.xpinc.login.tokenlegacy.visualization.data.datasource;

import br.com.xpinc.login.tokenlegacy.visualization.data.model.XpOtpRequest;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import io.reactivex.SingleSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpOtpDataSourceImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ XpOtpRequest ColorUtils;
    public final /* synthetic */ XpOtpDataSourceImpl FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) XpOtpDataSourceImpl.ColorUtils(new Object[]{this.FlutterError, this.ColorUtils, (String) obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1006340014, 1006340014, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        int i4 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return singleSource;
    }
}
