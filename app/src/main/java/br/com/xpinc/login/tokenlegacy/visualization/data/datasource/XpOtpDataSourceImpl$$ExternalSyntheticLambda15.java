package br.com.xpinc.login.tokenlegacy.visualization.data.datasource;

import br.com.xpinc.login.tokenlegacy.visualization.data.model.PersistedOtpData;
import io.reactivex.SingleSource;
import java.util.Date;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpOtpDataSourceImpl$$ExternalSyntheticLambda15 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ Date ColorUtilsCompanion;
    public final /* synthetic */ XpOtpDataSourceImpl IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = XpOtpDataSourceImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion, (PersistedOtpData) obj);
        int i4 = IsEnabledMessage + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
