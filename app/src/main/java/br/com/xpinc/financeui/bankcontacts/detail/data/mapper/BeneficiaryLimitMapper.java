package br.com.xpinc.financeui.bankcontacts.detail.data.mapper;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryCurrentLimit;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryLimit;
import br.com.xpinc.financeui.bankcontacts.service.model.BeneficiaryLimitResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/data/mapper/BeneficiaryLimitMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryLimitResponse;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryLimitResponse;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BeneficiaryLimitMapper implements IMapper<BeneficiaryLimitResponse, BeneficiaryLimit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Inject
    public BeneficiaryLimitMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ BeneficiaryLimit IsEnabledMessageCompanion(BeneficiaryLimitResponse beneficiaryLimitResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        BeneficiaryLimitResponse beneficiaryLimitResponse2 = beneficiaryLimitResponse;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion2(beneficiaryLimitResponse2);
        }
        IsEnabledMessageCompanion2(beneficiaryLimitResponse2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: avoid collision after fix types in other method */
    private static BeneficiaryLimit IsEnabledMessageCompanion2(BeneficiaryLimitResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        BeneficiaryLimit beneficiaryLimit = new BeneficiaryLimit(p0.getValue(), p0.getLimitRequested(), p0.getLimitConsumed(), new BeneficiaryCurrentLimit(p0.getLimitActual().getMaxLimit(), p0.getLimitActual().getMinLimit(), p0.getLimitActual().getActualValue()), null, 16, null);
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
        return beneficiaryLimit;
    }
}
