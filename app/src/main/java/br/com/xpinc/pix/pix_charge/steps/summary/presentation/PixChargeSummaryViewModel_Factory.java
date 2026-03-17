package br.com.xpinc.pix.pix_charge.steps.summary.presentation;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeSummaryViewModel_Factory implements Factory<PixChargeSummaryViewModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IPixChargeSummaryUIModel> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixChargeSummaryViewModel pixChargeSummaryViewModelFlutterError = FlutterError();
        int i4 = FlutterError + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return pixChargeSummaryViewModelFlutterError;
    }

    private PixChargeSummaryViewModel_Factory(Provider<IPixChargeSummaryUIModel> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private PixChargeSummaryViewModel FlutterError() {
        int i = 2 % 2;
        PixChargeSummaryViewModel pixChargeSummaryViewModel = new PixChargeSummaryViewModel(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeSummaryViewModel;
    }

    public static PixChargeSummaryViewModel_Factory IsEnabledMessage(Provider<IPixChargeSummaryUIModel> provider) {
        int i = 2 % 2;
        PixChargeSummaryViewModel_Factory pixChargeSummaryViewModel_Factory = new PixChargeSummaryViewModel_Factory(provider);
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeSummaryViewModel_Factory;
    }
}
