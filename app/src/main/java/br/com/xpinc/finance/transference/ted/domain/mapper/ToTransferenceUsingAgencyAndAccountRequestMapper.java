package br.com.xpinc.finance.transference.ted.domain.mapper;

import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountBeneficiaryV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/domain/mapper/ToTransferenceUsingAgencyAndAccountRequestMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;)Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToTransferenceUsingAgencyAndAccountRequestMapper implements IMapper<TransferenceUsingAgencyAndAccountV2Request, TransferenceUsingAgencyAndAccountV2Request> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public ToTransferenceUsingAgencyAndAccountRequestMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* bridge */ /* synthetic */ TransferenceUsingAgencyAndAccountV2Request IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2RequestIsEnabledMessageCompanion2 = IsEnabledMessageCompanion2(transferenceUsingAgencyAndAccountV2Request);
        int i4 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return transferenceUsingAgencyAndAccountV2RequestIsEnabledMessageCompanion2;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: avoid collision after fix types in other method */
    private static TransferenceUsingAgencyAndAccountV2Request IsEnabledMessageCompanion2(TransferenceUsingAgencyAndAccountV2Request p0) {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String schedulingDate = p0.getSchedulingDate();
        String strReplace = null;
        if (schedulingDate != null) {
            int i2 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            strIsEnabledMessageCompanion = FinanceDateExtKt.IsEnabledMessageCompanion(schedulingDate, null, "dd/MM/yyyy", "yyyy-MM-dd", null, null, 25);
        } else {
            int i4 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            strIsEnabledMessageCompanion = null;
        }
        TransferenceUsingAgencyAndAccountBeneficiaryV2Request beneficiary = p0.getBeneficiary();
        String strReplace2 = new Regex("\\D").replace(p0.getBeneficiary().getAgencyCode(), "");
        String document = p0.getBeneficiary().getDocument();
        if (document != null) {
            strReplace = new Regex("\\D").replace(document, "");
            int i6 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return TransferenceUsingAgencyAndAccountV2Request.copy$default(p0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, strIsEnabledMessageCompanion, TransferenceUsingAgencyAndAccountBeneficiaryV2Request.copy$default(beneficiary, null, null, strReplace, null, 0, 0L, strReplace2, new Regex("\\D").replace(p0.getBeneficiary().getAccount(), ""), false, 315, null), p0.getUseOverdraft(), p0.getAmountOverdraft(), p0.getAmountOverdraftBefore(), 15, null);
    }
}
