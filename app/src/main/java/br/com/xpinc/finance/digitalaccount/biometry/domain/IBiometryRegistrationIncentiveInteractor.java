package br.com.xpinc.finance.digitalaccount.biometry.domain;

import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountNavigation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005H¦@¢\u0006\u0004\b\n\u0010\u0004J \u0010\b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0004\b\b\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveInteractor;", "", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p0", "", "IsEnabledMessage", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "p1", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBiometryRegistrationIncentiveInteractor {
    Object FlutterError(Continuation<? super String> continuation);

    Object IsEnabledMessage(String str, String str2, Continuation<? super Unit> continuation);

    Object IsEnabledMessage(String str, Continuation<? super Boolean> continuation);

    Object IsEnabledMessageCompanion(Continuation<? super DigitalAccountNavigation> continuation);
}
