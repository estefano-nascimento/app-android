package br.com.xpinc.stock.home.presentation.viewmodel;

import android.content.res.Resources;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.home.domain.HomeInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final Provider<HomeInteractor> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Resources> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<CrashReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private HomeViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<HomeInteractor> provider3, Provider<CrashReporter> provider4, Provider<Resources> provider5) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.FlutterError = provider5;
    }

    private HomeViewModel IsEnabledMessage() {
        int i = 2 % 2;
        HomeViewModel homeViewModel = new HomeViewModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessageCompanion + 11;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return homeViewModel;
        }
        throw null;
    }

    public static HomeViewModel_Factory IsEnabledMessage(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<HomeInteractor> provider3, Provider<CrashReporter> provider4, Provider<Resources> provider5) {
        int i = 2 % 2;
        HomeViewModel_Factory homeViewModel_Factory = new HomeViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return homeViewModel_Factory;
    }
}
