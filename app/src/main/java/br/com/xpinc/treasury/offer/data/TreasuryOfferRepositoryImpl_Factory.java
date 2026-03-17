package br.com.xpinc.treasury.offer.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryOfferRepositoryImpl_Factory implements Factory<TreasuryOfferRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<TreasuryOfferService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private TreasuryOfferRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        TreasuryOfferRepositoryImpl treasuryOfferRepositoryImpl = new TreasuryOfferRepositoryImpl(this.FlutterError.get());
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return treasuryOfferRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
