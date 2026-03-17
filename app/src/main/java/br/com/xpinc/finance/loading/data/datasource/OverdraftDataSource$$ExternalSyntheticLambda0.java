package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import io.reactivex.CompletableSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class OverdraftDataSource$$ExternalSyntheticLambda0 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceFlutterError = OverdraftDataSource.FlutterError((OverdraftResponse) obj);
        int i4 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
