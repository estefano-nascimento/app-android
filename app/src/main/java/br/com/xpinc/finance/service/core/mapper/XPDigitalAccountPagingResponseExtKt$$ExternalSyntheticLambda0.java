package br.com.xpinc.finance.service.core.mapper;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountPagingBody;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountPagingResponse;
import br.com.xpinc.finance.service.core.model.exceptions.MappingException;
import br.com.xpinc.finance.service.core.model.exceptions.ProcessErrorException;
import br.com.xpinc.finance.service.core.model.exceptions.ValidationErrorException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XPDigitalAccountPagingResponseExtKt$$ExternalSyntheticLambda0 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws ProcessErrorException, MappingException, ValidationErrorException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountPagingBody xPDigitalAccountPagingBodyIsEnabledMessageCompanion = XPDigitalAccountPagingResponseExtKt.IsEnabledMessageCompanion((XPDigitalAccountPagingResponse) obj);
        int i4 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return xPDigitalAccountPagingBodyIsEnabledMessageCompanion;
        }
        throw null;
    }
}
