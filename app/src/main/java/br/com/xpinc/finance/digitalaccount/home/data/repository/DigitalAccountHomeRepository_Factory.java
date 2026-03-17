package br.com.xpinc.finance.digitalaccount.home.data.repository;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountHomeRepository_Factory implements Factory<DigitalAccountHomeRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IBalanceProvider> ColorUtils;
    private final Provider<IDigitalAccountRequestHandler> FlutterError;
    private final Provider<IFirestore> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        DigitalAccountHomeRepository digitalAccountHomeRepositoryColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            digitalAccountHomeRepositoryColorUtils = ColorUtils();
            int i3 = 39 / 0;
        } else {
            digitalAccountHomeRepositoryColorUtils = ColorUtils();
        }
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountHomeRepositoryColorUtils;
        }
        throw null;
    }

    private DigitalAccountHomeRepository_Factory(Provider<IDigitalAccountRequestHandler> provider, Provider<IBalanceProvider> provider2, Provider<IFirestore> provider3) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private DigitalAccountHomeRepository ColorUtils() {
        int i = 2 % 2;
        DigitalAccountHomeRepository digitalAccountHomeRepository = new DigitalAccountHomeRepository(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountHomeRepository;
    }

    public static DigitalAccountHomeRepository_Factory FlutterError(Provider<IDigitalAccountRequestHandler> provider, Provider<IBalanceProvider> provider2, Provider<IFirestore> provider3) {
        int i = 2 % 2;
        DigitalAccountHomeRepository_Factory digitalAccountHomeRepository_Factory = new DigitalAccountHomeRepository_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountHomeRepository_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
