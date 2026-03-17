package br.com.xpinc.login.tokenlegacy.visualization.data.datasource;

import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpOtpDataSourceImpl$$ExternalSyntheticLambda12 implements Function {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            XpOtpDataSourceImpl.IsEnabledMessage(this.IsEnabledMessage, obj);
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceIsEnabledMessage = XpOtpDataSourceImpl.IsEnabledMessage(this.IsEnabledMessage, obj);
        int i3 = FlutterError + 51;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSourceIsEnabledMessage;
        }
        obj2.hashCode();
        throw null;
    }
}
