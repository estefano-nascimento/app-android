package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper;

import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/mapper/ToOtherXPAccountMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;", "<init>", "()V", "p0", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;)Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToOtherXPAccountMapper implements IMapper<UsingAnXPAccount, TransferenceToOtherXPAccountRequest> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public ToOtherXPAccountMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ TransferenceToOtherXPAccountRequest IsEnabledMessageCompanion(UsingAnXPAccount usingAnXPAccount) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        UsingAnXPAccount usingAnXPAccount2 = usingAnXPAccount;
        if (i2 % 2 == 0) {
            IsEnabledMessage(usingAnXPAccount2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TransferenceToOtherXPAccountRequest transferenceToOtherXPAccountRequestIsEnabledMessage = IsEnabledMessage(usingAnXPAccount2);
        int i3 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return transferenceToOtherXPAccountRequestIsEnabledMessage;
    }

    private static TransferenceToOtherXPAccountRequest IsEnabledMessage(UsingAnXPAccount p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getValue();
            p0.getBeneficiaryInformation().getTradingAccount();
            p0.getUuid();
            p0.getSchedulingDate();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        double value = p0.getValue();
        String tradingAccount = p0.getBeneficiaryInformation().getTradingAccount();
        String uuid = p0.getUuid();
        String schedulingDate = p0.getSchedulingDate();
        TransferenceToOtherXPAccountRequest transferenceToOtherXPAccountRequest = new TransferenceToOtherXPAccountRequest(tradingAccount, value, uuid, schedulingDate != null ? FinanceDateExtKt.IsEnabledMessageCompanion(schedulingDate, null, "dd/MM/yyyy", "yyyy-MM-dd", null, null, 25) : null, p0.getOtp(), p0.getNote(), null, 64, null);
        int i3 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return transferenceToOtherXPAccountRequest;
        }
        obj.hashCode();
        throw null;
    }
}
