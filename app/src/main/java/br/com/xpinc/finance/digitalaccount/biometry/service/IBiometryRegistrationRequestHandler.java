package br.com.xpinc.finance.digitalaccount.biometry.service;

import br.com.xpinc.finance.digitalaccount.biometry.service.model.ActivationRequestWithAntiFraud;
import br.com.xpinc.finance.digitalaccount.biometry.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000bH¦@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u000f\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/service/IBiometryRegistrationRequestHandler;", "", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/ActivationRequestWithAntiFraud;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/ActivationRequestWithAntiFraud;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/BankActivationTermResponse;", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBiometryRegistrationRequestHandler {
    Object ColorUtils(ActivationRequestWithAntiFraud activationRequestWithAntiFraud, Continuation<? super Unit> continuation);

    Object ColorUtilsCompanion(Continuation<? super FinanceNavigationResponse> continuation);

    Object IsEnabledMessage(Continuation<? super XPDigitalAccountBody<BankActivationTermResponse>> continuation);

    Object IsEnabledMessageCompanion(String str, Continuation<? super Unit> continuation);
}
