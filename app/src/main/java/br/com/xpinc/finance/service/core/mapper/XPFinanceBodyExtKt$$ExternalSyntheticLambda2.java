package br.com.xpinc.finance.service.core.mapper;

import br.com.xpinc.finance.service.core.model.XPPaymentBody;
import br.com.xpinc.finance.service.core.model.XPPaymentResponse;
import br.com.xpinc.finance.service.core.model.exceptions.MappingException;
import br.com.xpinc.finance.service.core.model.exceptions.ProcessErrorDetailsException;
import br.com.xpinc.finance.service.core.model.exceptions.ProcessErrorException;
import br.com.xpinc.finance.service.core.model.exceptions.ValidationErrorException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XPFinanceBodyExtKt$$ExternalSyntheticLambda2 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws ProcessErrorException, MappingException, ValidationErrorException, ProcessErrorDetailsException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPPaymentBody xPPaymentBodyIsEnabledMessage = XPFinanceBodyExtKt.IsEnabledMessage((XPPaymentResponse) obj);
        int i4 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return xPPaymentBodyIsEnabledMessage;
    }
}
