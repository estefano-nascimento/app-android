package br.com.xpinc.financeui.bankcontacts.detail.data;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryLimit;
import br.com.xpinc.financeui.bankcontacts.service.IBankContactsService;
import br.com.xpinc.financeui.bankcontacts.service.model.BeneficiaryLimitResponse;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactDetailRepository_Factory implements Factory<BankContactDetailRepository> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IBankContactsService> ColorUtils;
    private final Provider<IMapper<BeneficiaryLimitResponse, BeneficiaryLimit>> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankContactDetailRepository bankContactDetailRepositoryFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bankContactDetailRepositoryFlutterError;
    }

    private BankContactDetailRepository_Factory(Provider<IBankContactsService> provider, Provider<IMapper<BeneficiaryLimitResponse, BeneficiaryLimit>> provider2) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private BankContactDetailRepository FlutterError() {
        int i = 2 % 2;
        BankContactDetailRepository bankContactDetailRepository = new BankContactDetailRepository(this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bankContactDetailRepository;
    }

    public static BankContactDetailRepository_Factory ColorUtils(Provider<IBankContactsService> provider, Provider<IMapper<BeneficiaryLimitResponse, BeneficiaryLimit>> provider2) {
        int i = 2 % 2;
        BankContactDetailRepository_Factory bankContactDetailRepository_Factory = new BankContactDetailRepository_Factory(provider, provider2);
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankContactDetailRepository_Factory;
    }
}
