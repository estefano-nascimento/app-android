package br.com.xpinc.finance.loading.data.datasource;

import io.reactivex.CompletableSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class OverdraftDataSource$$ExternalSyntheticLambda1 implements Function {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        CompletableSource completableSourceColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            completableSourceColorUtils = OverdraftDataSource.ColorUtils(this.ColorUtils, obj);
            int i3 = 23 / 0;
        } else {
            completableSourceColorUtils = OverdraftDataSource.ColorUtils(this.ColorUtils, obj);
        }
        int i4 = IsEnabledMessage + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceColorUtils;
    }
}
