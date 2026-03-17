package br.com.xpinc.finance.service.core.mapper;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountPagingBody;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XPDigitalAccountPagingResponseExtKt$$ExternalSyntheticLambda1 implements Function {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountPagingBody xPDigitalAccountPagingBodyIsEnabledMessage = XPDigitalAccountPagingResponseExtKt.IsEnabledMessage(this.IsEnabledMessageCompanion, obj);
        int i4 = ColorUtils + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountPagingBodyIsEnabledMessage;
    }
}
