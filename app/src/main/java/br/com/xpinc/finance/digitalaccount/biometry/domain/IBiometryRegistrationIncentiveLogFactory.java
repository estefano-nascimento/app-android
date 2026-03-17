package br.com.xpinc.finance.digitalaccount.biometry.domain;

import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.finance.logger.model.FinanceEventFirestore;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveLogFactory;", "", "", "p0", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "p1", "p2", "Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", "ColorUtils", "(ZLbr/com/xpinc/antifraud/MFAEnrollmentResult;Z)Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", "", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBiometryRegistrationIncentiveLogFactory {
    FinanceEventFirestore ColorUtils(boolean p0, MFAEnrollmentResult p1, boolean p2);

    FinanceEventFirestore IsEnabledMessage(String p0);
}
