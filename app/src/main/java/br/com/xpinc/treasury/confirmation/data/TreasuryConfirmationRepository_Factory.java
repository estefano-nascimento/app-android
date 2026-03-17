package br.com.xpinc.treasury.confirmation.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryConfirmationRepository_Factory implements Factory<TreasuryConfirmationRepository> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<ITreasuryConfirmationService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private TreasuryConfirmationRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TreasuryConfirmationRepository treasuryConfirmationRepository = new TreasuryConfirmationRepository(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return treasuryConfirmationRepository;
    }
}
