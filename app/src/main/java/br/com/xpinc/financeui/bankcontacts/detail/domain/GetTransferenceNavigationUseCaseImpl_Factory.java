package br.com.xpinc.financeui.bankcontacts.detail.domain;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class GetTransferenceNavigationUseCaseImpl_Factory implements Factory<GetTransferenceNavigationUseCaseImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ITEDFeatureFlag> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        GetTransferenceNavigationUseCaseImpl getTransferenceNavigationUseCaseImplColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        return getTransferenceNavigationUseCaseImplColorUtils;
    }

    private GetTransferenceNavigationUseCaseImpl_Factory(Provider<ITEDFeatureFlag> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private GetTransferenceNavigationUseCaseImpl ColorUtils() {
        int i = 2 % 2;
        GetTransferenceNavigationUseCaseImpl getTransferenceNavigationUseCaseImpl = new GetTransferenceNavigationUseCaseImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 84 / 0;
        }
        return getTransferenceNavigationUseCaseImpl;
    }

    public static GetTransferenceNavigationUseCaseImpl_Factory FlutterError(Provider<ITEDFeatureFlag> provider) {
        int i = 2 % 2;
        GetTransferenceNavigationUseCaseImpl_Factory getTransferenceNavigationUseCaseImpl_Factory = new GetTransferenceNavigationUseCaseImpl_Factory(provider);
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return getTransferenceNavigationUseCaseImpl_Factory;
    }
}
