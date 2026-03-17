package br.com.xpinc.treasury.offer.di;

import br.com.xpinc.treasury.offer.data.TreasuryOfferService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasuryOfferDependenciesModule_ProvideTreasuryOfferServiceFactory implements Factory<TreasuryOfferService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferServiceColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return treasuryOfferServiceColorUtils;
    }

    private TreasuryOfferService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferServiceFlutterError = FlutterError(this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
        return treasuryOfferServiceFlutterError;
    }

    private static TreasuryOfferService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(WLTreasuryOfferDependenciesModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TreasuryOfferService treasuryOfferService = (TreasuryOfferService) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return treasuryOfferService;
    }
}
