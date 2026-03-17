package br.com.xpinc.financeui.bankcontacts.detail.domain;

import br.com.xpinc.financeui.bankcontacts.detail.data.IBankContactDetailRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class GetBankContactUseCaseImpl_Factory implements Factory<GetBankContactUseCaseImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<IBankContactDetailRepository> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        GetBankContactUseCaseImpl getBankContactUseCaseImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return getBankContactUseCaseImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private GetBankContactUseCaseImpl_Factory(Provider<IBankContactDetailRepository> provider) {
        this.ColorUtils = provider;
    }

    private GetBankContactUseCaseImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        GetBankContactUseCaseImpl getBankContactUseCaseImpl = new GetBankContactUseCaseImpl(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return getBankContactUseCaseImpl;
    }

    public static GetBankContactUseCaseImpl_Factory IsEnabledMessageCompanion(Provider<IBankContactDetailRepository> provider) {
        int i = 2 % 2;
        GetBankContactUseCaseImpl_Factory getBankContactUseCaseImpl_Factory = new GetBankContactUseCaseImpl_Factory(provider);
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return getBankContactUseCaseImpl_Factory;
    }
}
