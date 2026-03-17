package br.com.xpinc.finance.activation.termsandcondition.data.mapper;

import br.com.xpinc.finance.activation.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/FromBankActivationTermDataToTermAndConditionContentDomainMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "<init>", "()V", "p0", "ColorUtils", "(Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FromBankActivationTermDataToTermAndConditionContentDomainMapper implements IMapper<BankActivationTermResponse, TermAndConditionContent> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Inject
    public FromBankActivationTermDataToTermAndConditionContentDomainMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ TermAndConditionContent IsEnabledMessageCompanion(BankActivationTermResponse bankActivationTermResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        BankActivationTermResponse bankActivationTermResponse2 = bankActivationTermResponse;
        if (i2 % 2 == 0) {
            ColorUtils(bankActivationTermResponse2);
            throw null;
        }
        TermAndConditionContent termAndConditionContentColorUtils = ColorUtils(bankActivationTermResponse2);
        int i3 = IsEnabledMessage + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return termAndConditionContentColorUtils;
        }
        throw null;
    }

    private static TermAndConditionContent ColorUtils(BankActivationTermResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        TermAndConditionContent termAndConditionContent = new TermAndConditionContent(p0.getContent());
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return termAndConditionContent;
    }
}
