package br.com.xpinc.finance.activation.advertisement.presentation.modal;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementBottomSheetViewModel_Factory implements Factory<DigitalAccountAdvertisementBottomSheetViewModel> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IDigitalAccountAdvertisementBottomSheetAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountAdvertisementBottomSheetViewModel digitalAccountAdvertisementBottomSheetViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountAdvertisementBottomSheetViewModelColorUtilsCompanion;
    }

    private DigitalAccountAdvertisementBottomSheetViewModel_Factory(Provider<IDigitalAccountAdvertisementBottomSheetAnalytics> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private DigitalAccountAdvertisementBottomSheetViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        DigitalAccountAdvertisementBottomSheetViewModel digitalAccountAdvertisementBottomSheetViewModel = new DigitalAccountAdvertisementBottomSheetViewModel(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountAdvertisementBottomSheetViewModel;
    }

    public static DigitalAccountAdvertisementBottomSheetViewModel_Factory FlutterError(Provider<IDigitalAccountAdvertisementBottomSheetAnalytics> provider) {
        int i = 2 % 2;
        DigitalAccountAdvertisementBottomSheetViewModel_Factory digitalAccountAdvertisementBottomSheetViewModel_Factory = new DigitalAccountAdvertisementBottomSheetViewModel_Factory(provider);
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountAdvertisementBottomSheetViewModel_Factory;
        }
        throw null;
    }
}
