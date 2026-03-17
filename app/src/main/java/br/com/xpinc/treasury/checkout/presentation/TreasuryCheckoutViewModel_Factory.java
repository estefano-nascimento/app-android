package br.com.xpinc.treasury.checkout.presentation;

import br.com.xpinc.acquisition.commons.state.AcquisitionSaveStateHandle;
import br.com.xpinc.treasury.checkout.domain.ITreasuryCheckoutInteractor;
import br.com.xpinc.treasury.main.domain.TreasuryErrorMapper;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryCheckoutViewModel_Factory implements Factory<TreasuryCheckoutViewModel> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final Provider<ITreasuryCheckoutInteractor> ColorUtils;
    private final Provider<AcquisitionSaveStateHandle> ColorUtilsCompanion;
    private final Provider<TreasuryErrorMapper> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutViewModel treasuryCheckoutViewModelColorUtils = ColorUtils();
        int i4 = WakelockPlusApi + 37;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return treasuryCheckoutViewModelColorUtils;
        }
        throw null;
    }

    private TreasuryCheckoutViewModel ColorUtils() {
        int i = 2 % 2;
        TreasuryCheckoutViewModel treasuryCheckoutViewModel = new TreasuryCheckoutViewModel(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = Messages_gKt + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return treasuryCheckoutViewModel;
    }
}
