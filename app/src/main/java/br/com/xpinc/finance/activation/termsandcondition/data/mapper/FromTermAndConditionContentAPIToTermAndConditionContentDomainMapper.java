package br.com.xpinc.finance.activation.termsandcondition.data.mapper;

import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/FromTermAndConditionContentAPIToTermAndConditionContentDomainMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FromTermAndConditionContentAPIToTermAndConditionContentDomainMapper implements IMapper<TermAndConditionContentResponse, TermAndConditionContent> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public FromTermAndConditionContentAPIToTermAndConditionContentDomainMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ TermAndConditionContent IsEnabledMessageCompanion(TermAndConditionContentResponse termAndConditionContentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        TermAndConditionContentResponse termAndConditionContentResponse2 = termAndConditionContentResponse;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion2(termAndConditionContentResponse2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TermAndConditionContent termAndConditionContentIsEnabledMessageCompanion2 = IsEnabledMessageCompanion2(termAndConditionContentResponse2);
        int i3 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return termAndConditionContentIsEnabledMessageCompanion2;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: avoid collision after fix types in other method */
    private static TermAndConditionContent IsEnabledMessageCompanion2(TermAndConditionContentResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        TermAndConditionContent termAndConditionContent = new TermAndConditionContent(p0.getContent());
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return termAndConditionContent;
        }
        throw null;
    }
}
