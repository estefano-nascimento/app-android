package br.com.xpinc.treasury.offer.di;

import br.com.xpinc.treasury.offer.data.TreasuryOfferService;
import br.com.xpinc.treasury.offer.di.WLTreasuryOfferDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasuryOfferDependenciesModule_Companion_ProvideTreasuryOfferServiceFactory implements Factory<TreasuryOfferService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final WLTreasuryOfferDependenciesModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return treasuryOfferServiceColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TreasuryOfferService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
            throw null;
        }
        TreasuryOfferService treasuryOfferServiceFlutterError = FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        int i3 = ColorUtils + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return treasuryOfferServiceFlutterError;
    }

    private static TreasuryOfferService FlutterError(WLTreasuryOfferDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferService = (TreasuryOfferService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return treasuryOfferService;
        }
        throw null;
    }
}
