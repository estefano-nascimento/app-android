package br.com.xpinc.finance.activation.termsandcondition.presentation.di;

import br.com.xpinc.finance.activation.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.activation.termsandcondition.data.mapper.FromBankActivationTermDataToTermAndConditionContentDomainMapper;
import br.com.xpinc.finance.activation.termsandcondition.data.mapper.FromTermAndConditionContentAPIToTermAndConditionContentDomainMapper;
import br.com.xpinc.finance.activation.termsandcondition.data.mapper.FromTermsAndConditionDataToTermAndConditionDomainMapper;
import br.com.xpinc.finance.activation.termsandcondition.data.mapper.IFromTermsAndConditionDataToTermAndConditionDomainMapper;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0005\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/di/DigitalAccountTermsAndConditionsMapperModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/FromTermsAndConditionDataToTermAndConditionDomainMapper;", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/IFromTermsAndConditionDataToTermAndConditionDomainMapper;", "FlutterError", "(Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/FromTermsAndConditionDataToTermAndConditionDomainMapper;)Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/IFromTermsAndConditionDataToTermAndConditionDomainMapper;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/FromTermAndConditionContentAPIToTermAndConditionContentDomainMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/FromTermAndConditionContentAPIToTermAndConditionContentDomainMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/FromBankActivationTermDataToTermAndConditionContentDomainMapper;", "Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/FromBankActivationTermDataToTermAndConditionContentDomainMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountTermsAndConditionsMapperModule {
    @Binds
    public abstract IMapper<TermAndConditionContentResponse, TermAndConditionContent> ColorUtils(FromTermAndConditionContentAPIToTermAndConditionContentDomainMapper p0);

    @Binds
    public abstract IFromTermsAndConditionDataToTermAndConditionDomainMapper FlutterError(FromTermsAndConditionDataToTermAndConditionDomainMapper p0);

    @Binds
    public abstract IMapper<BankActivationTermResponse, TermAndConditionContent> IsEnabledMessageCompanion(FromBankActivationTermDataToTermAndConditionContentDomainMapper p0);
}
