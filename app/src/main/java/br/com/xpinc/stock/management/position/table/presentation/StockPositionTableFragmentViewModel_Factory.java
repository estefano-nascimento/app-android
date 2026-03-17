package br.com.xpinc.stock.management.position.table.presentation;

import android.content.res.Resources;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.management.position.table.domain.StockPositionTableInteractor;
import dagger.internal.Factory;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionTableFragmentViewModel_Factory implements Factory<StockPositionTableFragmentViewModel> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Resources> ColorUtils;
    private final Provider<PublishSubject<Boolean>> ColorUtilsCompanion;
    private final Provider<StockPositionTableInteractor> FlutterError;
    private final Provider<CrashReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockPositionTableFragmentViewModel stockPositionTableFragmentViewModelColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionTableFragmentViewModelColorUtils;
    }

    private StockPositionTableFragmentViewModel_Factory(Provider<StockPositionTableInteractor> provider, Provider<PublishSubject<Boolean>> provider2, Provider<CrashReporter> provider3, Provider<Resources> provider4) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtils = provider4;
    }

    private StockPositionTableFragmentViewModel ColorUtils() {
        int i = 2 % 2;
        StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel = new StockPositionTableFragmentViewModel(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionTableFragmentViewModel;
    }

    public static StockPositionTableFragmentViewModel_Factory IsEnabledMessage(Provider<StockPositionTableInteractor> provider, Provider<PublishSubject<Boolean>> provider2, Provider<CrashReporter> provider3, Provider<Resources> provider4) {
        int i = 2 % 2;
        StockPositionTableFragmentViewModel_Factory stockPositionTableFragmentViewModel_Factory = new StockPositionTableFragmentViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionTableFragmentViewModel_Factory;
    }
}
