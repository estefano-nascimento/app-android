package br.com.xpinc.treasury.offer.presentation;

import br.com.xpinc.treasury.offer.domain.TreasuryOfferInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryOfferViewModel_Factory implements Factory<TreasuryOfferViewModel> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<Scheduler> FlutterError;
    private final Provider<TreasuryOfferInteractor> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferViewModel treasuryOfferViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return treasuryOfferViewModelColorUtilsCompanion;
    }

    private TreasuryOfferViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        TreasuryOfferViewModel treasuryOfferViewModel = new TreasuryOfferViewModel(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return treasuryOfferViewModel;
    }
}
