package br.com.xpinc.login.tokenlegacy.visualization.data.datasource;

import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpOtpDataSourceImpl$$ExternalSyntheticLambda7 implements Function {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = XpOtpDataSourceImpl.IsEnabledMessageCompanion(this.ColorUtils, obj);
        int i4 = ColorUtilsCompanion + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }
}
