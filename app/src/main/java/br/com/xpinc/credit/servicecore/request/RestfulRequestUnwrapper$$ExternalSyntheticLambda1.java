package br.com.xpinc.credit.servicecore.request;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RestfulRequestUnwrapper$$ExternalSyntheticLambda1 implements Function {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = RestfulRequestUnwrapper.FlutterError(this.IsEnabledMessage, obj);
        int i4 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }
}
