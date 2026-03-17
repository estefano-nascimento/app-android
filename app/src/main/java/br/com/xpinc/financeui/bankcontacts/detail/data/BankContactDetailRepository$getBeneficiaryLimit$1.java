package br.com.xpinc.financeui.bankcontacts.detail.data;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryLimit;
import br.com.xpinc.financeui.bankcontacts.service.model.BeneficiaryLimitResponse;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactDetailRepository$getBeneficiaryLimit$1 extends FunctionReferenceImpl implements Function1<BeneficiaryLimitResponse, BeneficiaryLimit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final BeneficiaryLimit IsEnabledMessage(BeneficiaryLimitResponse beneficiaryLimitResponse) {
        BeneficiaryLimit beneficiaryLimit;
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(beneficiaryLimitResponse, "");
            beneficiaryLimit = (BeneficiaryLimit) ((IMapper) this.receiver).IsEnabledMessageCompanion(beneficiaryLimitResponse);
            int i3 = 76 / 0;
        } else {
            Intrinsics.checkNotNullParameter(beneficiaryLimitResponse, "");
            beneficiaryLimit = (BeneficiaryLimit) ((IMapper) this.receiver).IsEnabledMessageCompanion(beneficiaryLimitResponse);
        }
        int i4 = ColorUtils + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
        return beneficiaryLimit;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ BeneficiaryLimit invoke(BeneficiaryLimitResponse beneficiaryLimitResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BeneficiaryLimit beneficiaryLimitIsEnabledMessage = IsEnabledMessage(beneficiaryLimitResponse);
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return beneficiaryLimitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    BankContactDetailRepository$getBeneficiaryLimit$1(Object obj) {
        super(1, obj, IMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
