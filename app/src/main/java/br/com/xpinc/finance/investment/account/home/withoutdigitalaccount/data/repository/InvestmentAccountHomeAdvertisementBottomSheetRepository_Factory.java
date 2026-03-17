package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.activation.advertisement.data.cache.IDigitalAccountAdvertisementBottomSheetCache;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeAdvertisementBottomSheetRepository_Factory implements Factory<InvestmentAccountHomeAdvertisementBottomSheetRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<IDigitalAccountAdvertisementBottomSheetCache> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        InvestmentAccountHomeAdvertisementBottomSheetRepository investmentAccountHomeAdvertisementBottomSheetRepositoryColorUtils = ColorUtils();
        int i3 = ColorUtils + 65;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return investmentAccountHomeAdvertisementBottomSheetRepositoryColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private InvestmentAccountHomeAdvertisementBottomSheetRepository_Factory(Provider<IDigitalAccountAdvertisementBottomSheetCache> provider, Provider<SchedulerFacade> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private InvestmentAccountHomeAdvertisementBottomSheetRepository ColorUtils() {
        int i = 2 % 2;
        InvestmentAccountHomeAdvertisementBottomSheetRepository investmentAccountHomeAdvertisementBottomSheetRepository = new InvestmentAccountHomeAdvertisementBottomSheetRepository(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 56 / 0;
        }
        return investmentAccountHomeAdvertisementBottomSheetRepository;
    }

    public static InvestmentAccountHomeAdvertisementBottomSheetRepository_Factory ColorUtilsCompanion(Provider<IDigitalAccountAdvertisementBottomSheetCache> provider, Provider<SchedulerFacade> provider2) {
        int i = 2 % 2;
        InvestmentAccountHomeAdvertisementBottomSheetRepository_Factory investmentAccountHomeAdvertisementBottomSheetRepository_Factory = new InvestmentAccountHomeAdvertisementBottomSheetRepository_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeAdvertisementBottomSheetRepository_Factory;
    }
}
