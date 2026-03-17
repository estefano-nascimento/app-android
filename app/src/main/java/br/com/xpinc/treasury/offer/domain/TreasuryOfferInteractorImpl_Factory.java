package br.com.xpinc.treasury.offer.domain;

import br.com.xpinc.treasury.offer.data.TreasuryOfferRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryOfferInteractorImpl_Factory implements Factory<TreasuryOfferInteractorImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<TreasuryOfferRepository> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferInteractorImpl treasuryOfferInteractorImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return treasuryOfferInteractorImplFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TreasuryOfferInteractorImpl FlutterError() {
        int i = 2 % 2;
        TreasuryOfferInteractorImpl treasuryOfferInteractorImpl = new TreasuryOfferInteractorImpl(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return treasuryOfferInteractorImpl;
        }
        throw null;
    }
}
