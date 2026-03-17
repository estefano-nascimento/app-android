package br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel;

import android.app.Application;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockCharacteristicViewModel_Factory implements Factory<StockCharacteristicViewModel> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<StockCharacteristicInteractor> ColorUtilsCompanion;
    private final Provider<Application> FlutterError;
    private final Provider<BehaviorSubject<Integer>> IsEnabledMessage;
    private final Provider<Integer> IsEnabledMessageCompanion;
    private final Provider<Scheduler> WakelockPlusApi;
    private final Provider<IReporter> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockCharacteristicViewModel stockCharacteristicViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ToggleMessageCompanion + 69;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return stockCharacteristicViewModelIsEnabledMessageCompanion;
    }

    private StockCharacteristicViewModel_Factory(Provider<StockCharacteristicInteractor> provider, Provider<IReporter> provider2, Provider<Application> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5, Provider<Integer> provider6, Provider<BehaviorSubject<Integer>> provider7) {
        this.ColorUtilsCompanion = provider;
        this.WakelockPlusApiCompanion = provider2;
        this.FlutterError = provider3;
        this.WakelockPlusApi = provider4;
        this.ColorUtils = provider5;
        this.IsEnabledMessageCompanion = provider6;
        this.IsEnabledMessage = provider7;
    }

    private StockCharacteristicViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockCharacteristicViewModel stockCharacteristicViewModel = new StockCharacteristicViewModel(this.ColorUtilsCompanion.get(), this.WakelockPlusApiCompanion.get(), this.FlutterError.get(), this.WakelockPlusApi.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get().intValue(), this.IsEnabledMessage.get());
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockCharacteristicViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockCharacteristicViewModel_Factory IsEnabledMessage(Provider<StockCharacteristicInteractor> provider, Provider<IReporter> provider2, Provider<Application> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5, Provider<Integer> provider6, Provider<BehaviorSubject<Integer>> provider7) {
        int i = 2 % 2;
        StockCharacteristicViewModel_Factory stockCharacteristicViewModel_Factory = new StockCharacteristicViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessageCompanion + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockCharacteristicViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
