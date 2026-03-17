package br.com.xpinc.credit.servicecore.request;

import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RestfulRequestUnwrapper$$ExternalSyntheticLambda6 implements SingleTransformer {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // io.reactivex.SingleTransformer
    public final SingleSource apply(Single single) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return RestfulRequestUnwrapper.ColorUtils(single);
        }
        RestfulRequestUnwrapper.ColorUtils(single);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
