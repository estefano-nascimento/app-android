package br.com.xpinc.pix.pix_charge.nokeys.presentation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeEmptyKeysErrorViewModel_Factory implements Factory<PixChargeEmptyKeysErrorViewModel> {
    private static final PixChargeEmptyKeysErrorViewModel_Factory ColorUtils = new PixChargeEmptyKeysErrorViewModel_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixChargeEmptyKeysErrorViewModel pixChargeEmptyKeysErrorViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return pixChargeEmptyKeysErrorViewModelIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static PixChargeEmptyKeysErrorViewModel IsEnabledMessage() {
        int i = 2 % 2;
        PixChargeEmptyKeysErrorViewModel pixChargeEmptyKeysErrorViewModel = new PixChargeEmptyKeysErrorViewModel();
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixChargeEmptyKeysErrorViewModel;
        }
        throw null;
    }

    public static PixChargeEmptyKeysErrorViewModel_Factory ColorUtils() {
        PixChargeEmptyKeysErrorViewModel_Factory pixChargeEmptyKeysErrorViewModel_Factory;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            pixChargeEmptyKeysErrorViewModel_Factory = ColorUtils;
            int i4 = 50 / 0;
        } else {
            pixChargeEmptyKeysErrorViewModel_Factory = ColorUtils;
        }
        int i5 = i2 + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 65 / 0;
        }
        return pixChargeEmptyKeysErrorViewModel_Factory;
    }
}
