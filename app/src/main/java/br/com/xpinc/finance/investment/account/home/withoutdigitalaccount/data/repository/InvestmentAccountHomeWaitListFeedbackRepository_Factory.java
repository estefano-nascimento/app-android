package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.IDigitalAccountWaitListFeedbackDataSource;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeWaitListFeedbackRepository_Factory implements Factory<InvestmentAccountHomeWaitListFeedbackRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback>> ColorUtils;
    private final Provider<SchedulerFacade> IsEnabledMessage;
    private final Provider<IDigitalAccountWaitListFeedbackDataSource> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeWaitListFeedbackRepository investmentAccountHomeWaitListFeedbackRepositoryFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeWaitListFeedbackRepositoryFlutterError;
    }

    private InvestmentAccountHomeWaitListFeedbackRepository_Factory(Provider<IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback>> provider, Provider<IDigitalAccountWaitListFeedbackDataSource> provider2, Provider<SchedulerFacade> provider3) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
    }

    private InvestmentAccountHomeWaitListFeedbackRepository FlutterError() {
        int i = 2 % 2;
        InvestmentAccountHomeWaitListFeedbackRepository investmentAccountHomeWaitListFeedbackRepository = new InvestmentAccountHomeWaitListFeedbackRepository(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomeWaitListFeedbackRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountHomeWaitListFeedbackRepository_Factory ColorUtils(Provider<IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback>> provider, Provider<IDigitalAccountWaitListFeedbackDataSource> provider2, Provider<SchedulerFacade> provider3) {
        int i = 2 % 2;
        InvestmentAccountHomeWaitListFeedbackRepository_Factory investmentAccountHomeWaitListFeedbackRepository_Factory = new InvestmentAccountHomeWaitListFeedbackRepository_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeWaitListFeedbackRepository_Factory;
    }
}
