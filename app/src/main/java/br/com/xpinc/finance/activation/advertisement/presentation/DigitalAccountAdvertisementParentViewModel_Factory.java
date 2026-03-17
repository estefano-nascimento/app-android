package br.com.xpinc.finance.activation.advertisement.presentation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementParentViewModel_Factory implements Factory<DigitalAccountAdvertisementParentViewModel> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final DigitalAccountAdvertisementParentViewModel_Factory IsEnabledMessage = new DigitalAccountAdvertisementParentViewModel_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        DigitalAccountAdvertisementParentViewModel digitalAccountAdvertisementParentViewModelColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            digitalAccountAdvertisementParentViewModelColorUtils = ColorUtils();
            int i3 = 40 / 0;
        } else {
            digitalAccountAdvertisementParentViewModelColorUtils = ColorUtils();
        }
        int i4 = FlutterError + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountAdvertisementParentViewModelColorUtils;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 75;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static DigitalAccountAdvertisementParentViewModel ColorUtils() {
        int i = 2 % 2;
        DigitalAccountAdvertisementParentViewModel digitalAccountAdvertisementParentViewModel = new DigitalAccountAdvertisementParentViewModel();
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 83 / 0;
        }
        return digitalAccountAdvertisementParentViewModel;
    }

    public static DigitalAccountAdvertisementParentViewModel_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        DigitalAccountAdvertisementParentViewModel_Factory digitalAccountAdvertisementParentViewModel_Factory = IsEnabledMessage;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return digitalAccountAdvertisementParentViewModel_Factory;
    }
}
