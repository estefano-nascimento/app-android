package br.com.xpinc.stock.commonsui.booking.presentation.viewmodel;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockBookingViewModel_Factory implements Factory<StockBookingViewModel> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<StockBookingInteractor> ColorUtils;
    private final Provider<Integer> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;
    private final Provider<BehaviorSubject<Integer>> IsEnabledMessageCompanion;
    private final Provider<Scheduler> ToggleMessageCompanion;
    private final Provider<IReporter> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StockBookingViewModel stockBookingViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockBookingViewModelIsEnabledMessage;
    }

    private StockBookingViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<StockBookingInteractor> provider3, Provider<IReporter> provider4, Provider<XpIncBrandsRepository> provider5, Provider<Integer> provider6, Provider<BehaviorSubject<Integer>> provider7) {
        this.ToggleMessageCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
        this.WakelockPlusApi = provider4;
        this.IsEnabledMessage = provider5;
        this.ColorUtilsCompanion = provider6;
        this.IsEnabledMessageCompanion = provider7;
    }

    private StockBookingViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StockBookingViewModel stockBookingViewModel = new StockBookingViewModel(this.ToggleMessageCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get().intValue(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessage + 125;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 60 / 0;
        }
        return stockBookingViewModel;
    }

    public static StockBookingViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<StockBookingInteractor> provider3, Provider<IReporter> provider4, Provider<XpIncBrandsRepository> provider5, Provider<Integer> provider6, Provider<BehaviorSubject<Integer>> provider7) {
        int i = 2 % 2;
        StockBookingViewModel_Factory stockBookingViewModel_Factory = new StockBookingViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessage + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockBookingViewModel_Factory;
        }
        throw null;
    }
}
