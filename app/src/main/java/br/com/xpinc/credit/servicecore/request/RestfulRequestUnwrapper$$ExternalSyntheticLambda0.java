package br.com.xpinc.credit.servicecore.request;

import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RestfulRequestUnwrapper$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = RestfulRequestUnwrapper.FlutterError((Response) obj);
        int i4 = IsEnabledMessage + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return objFlutterError;
        }
        throw null;
    }
}
