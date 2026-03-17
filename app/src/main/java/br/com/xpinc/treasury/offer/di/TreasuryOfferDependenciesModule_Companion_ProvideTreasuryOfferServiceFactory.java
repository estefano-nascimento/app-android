package br.com.xpinc.treasury.offer.di;

import br.com.xpinc.treasury.offer.data.TreasuryOfferService;
import br.com.xpinc.treasury.offer.di.TreasuryOfferDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryOfferDependenciesModule_Companion_ProvideTreasuryOfferServiceFactory implements Factory<TreasuryOfferService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;
    private final TreasuryOfferDependenciesModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferServiceColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return treasuryOfferServiceColorUtilsCompanion;
    }

    private TreasuryOfferService ColorUtilsCompanion() {
        TreasuryOfferService treasuryOfferServiceColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            treasuryOfferServiceColorUtils = ColorUtils(this.IsEnabledMessage, this.ColorUtils.get());
            int i3 = 9 / 0;
        } else {
            treasuryOfferServiceColorUtils = ColorUtils(this.IsEnabledMessage, this.ColorUtils.get());
        }
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return treasuryOfferServiceColorUtils;
    }

    private static TreasuryOfferService ColorUtils(TreasuryOfferDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferService = (TreasuryOfferService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return treasuryOfferService;
        }
        throw null;
    }
}
