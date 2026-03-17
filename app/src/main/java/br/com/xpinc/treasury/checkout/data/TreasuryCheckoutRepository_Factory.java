package br.com.xpinc.treasury.checkout.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryCheckoutRepository_Factory implements Factory<TreasuryCheckoutRepository> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<TreasuryCheckoutService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TreasuryCheckoutRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TreasuryCheckoutRepository treasuryCheckoutRepository = new TreasuryCheckoutRepository(this.ColorUtils.get());
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return treasuryCheckoutRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
