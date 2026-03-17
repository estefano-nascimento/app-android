package br.com.xpinc.login.tokenlegacy.visualization.data.datasource;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpOtpDataSourceImpl$$ExternalSyntheticLambda1 implements Function {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.ColorUtils;
        if (i3 == 0) {
            return XpOtpDataSourceImpl.ColorUtils(function1, obj);
        }
        XpOtpDataSourceImpl.ColorUtils(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
