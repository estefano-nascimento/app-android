package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.activation.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.activation.termsandcondition.data.mapper.IFromTermsAndConditionDataToTermAndConditionDomainMapper;
import br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountTermsAndConditionsRepository;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalActivationTermsAndConditionsUseCase_Factory implements Factory<DigitalActivationTermsAndConditionsUseCase> {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<IDigitalAccountTermsAndConditionsRepository> ColorUtils;
    private final Provider<IMapper<TermAndConditionContentResponse, TermAndConditionContent>> ColorUtilsCompanion;
    private final Provider<IMapper<BankActivationTermResponse, TermAndConditionContent>> IsEnabledMessage;
    private final Provider<IFromTermsAndConditionDataToTermAndConditionDomainMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCaseColorUtils = ColorUtils();
        int i3 = FlutterError + 47;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return digitalActivationTermsAndConditionsUseCaseColorUtils;
    }

    private DigitalActivationTermsAndConditionsUseCase_Factory(Provider<IDigitalAccountTermsAndConditionsRepository> provider, Provider<IFromTermsAndConditionDataToTermAndConditionDomainMapper> provider2, Provider<IMapper<TermAndConditionContentResponse, TermAndConditionContent>> provider3, Provider<IMapper<BankActivationTermResponse, TermAndConditionContent>> provider4) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessage = provider4;
    }

    private DigitalActivationTermsAndConditionsUseCase ColorUtils() {
        int i = 2 % 2;
        DigitalActivationTermsAndConditionsUseCase digitalActivationTermsAndConditionsUseCase = new DigitalActivationTermsAndConditionsUseCase(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessageCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 44 / 0;
        }
        return digitalActivationTermsAndConditionsUseCase;
    }

    public static DigitalActivationTermsAndConditionsUseCase_Factory IsEnabledMessageCompanion(Provider<IDigitalAccountTermsAndConditionsRepository> provider, Provider<IFromTermsAndConditionDataToTermAndConditionDomainMapper> provider2, Provider<IMapper<TermAndConditionContentResponse, TermAndConditionContent>> provider3, Provider<IMapper<BankActivationTermResponse, TermAndConditionContent>> provider4) {
        int i = 2 % 2;
        DigitalActivationTermsAndConditionsUseCase_Factory digitalActivationTermsAndConditionsUseCase_Factory = new DigitalActivationTermsAndConditionsUseCase_Factory(provider, provider2, provider3, provider4);
        int i2 = ToggleMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return digitalActivationTermsAndConditionsUseCase_Factory;
    }
}
