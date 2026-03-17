package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeAdvertisementTypeRepository_Factory implements Factory<InvestmentAccountHomeAdvertisementTypeRepository> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<SchedulerFacade> IsEnabledMessage;
    private final Provider<FirebaseRemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        InvestmentAccountHomeAdvertisementTypeRepository investmentAccountHomeAdvertisementTypeRepositoryColorUtils = ColorUtils();
        int i3 = ColorUtils + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return investmentAccountHomeAdvertisementTypeRepositoryColorUtils;
    }

    private InvestmentAccountHomeAdvertisementTypeRepository_Factory(Provider<FirebaseRemoteConfig> provider, Provider<SchedulerFacade> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private InvestmentAccountHomeAdvertisementTypeRepository ColorUtils() {
        int i = 2 % 2;
        InvestmentAccountHomeAdvertisementTypeRepository investmentAccountHomeAdvertisementTypeRepository = new InvestmentAccountHomeAdvertisementTypeRepository(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeAdvertisementTypeRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountHomeAdvertisementTypeRepository_Factory IsEnabledMessageCompanion(Provider<FirebaseRemoteConfig> provider, Provider<SchedulerFacade> provider2) {
        int i = 2 % 2;
        InvestmentAccountHomeAdvertisementTypeRepository_Factory investmentAccountHomeAdvertisementTypeRepository_Factory = new InvestmentAccountHomeAdvertisementTypeRepository_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeAdvertisementTypeRepository_Factory;
    }
}
