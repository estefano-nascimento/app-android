package br.com.xpinc.treasury.offer.di;

import br.com.xpinc.treasury.offer.data.TreasuryOfferService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryOfferDependenciesModule_ProvideTreasuryOfferServiceFactory implements Factory<TreasuryOfferService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferServiceIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return treasuryOfferServiceIsEnabledMessage;
    }

    private TreasuryOfferService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferServiceFlutterError = FlutterError(this.ColorUtils.get());
        int i4 = FlutterError + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return treasuryOfferServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static TreasuryOfferService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferService = (TreasuryOfferService) Preconditions.IsEnabledMessage(TreasuryOfferDependenciesModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return treasuryOfferService;
    }
}
