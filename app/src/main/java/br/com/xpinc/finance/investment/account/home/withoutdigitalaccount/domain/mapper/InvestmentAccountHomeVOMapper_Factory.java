package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.mapper;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountFutureWithdrawal;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.IAssistanceFactory;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.IShortcutFactory;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeVOMapper_Factory implements Factory<InvestmentAccountHomeVOMapper> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<IAssistanceFactory> ColorUtils;
    private final Provider<IShortcutFactory> ColorUtilsCompanion;
    private final Provider<IMapper<InvestmentAccountFutureWithdrawal, FutureWithdrawalVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeVOMapper investmentAccountHomeVOMapperFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return investmentAccountHomeVOMapperFlutterError;
    }

    private InvestmentAccountHomeVOMapper_Factory(Provider<IShortcutFactory> provider, Provider<IAssistanceFactory> provider2, Provider<IMapper<InvestmentAccountFutureWithdrawal, FutureWithdrawalVO>> provider3) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private InvestmentAccountHomeVOMapper FlutterError() {
        int i = 2 % 2;
        InvestmentAccountHomeVOMapper investmentAccountHomeVOMapper = new InvestmentAccountHomeVOMapper(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeVOMapper;
    }

    public static InvestmentAccountHomeVOMapper_Factory IsEnabledMessageCompanion(Provider<IShortcutFactory> provider, Provider<IAssistanceFactory> provider2, Provider<IMapper<InvestmentAccountFutureWithdrawal, FutureWithdrawalVO>> provider3) {
        int i = 2 % 2;
        InvestmentAccountHomeVOMapper_Factory investmentAccountHomeVOMapper_Factory = new InvestmentAccountHomeVOMapper_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return investmentAccountHomeVOMapper_Factory;
    }
}
