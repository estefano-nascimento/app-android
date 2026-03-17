package br.com.xpinc.finance.activation.advertisement.data.cache;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementBottomSheetCache_Factory implements Factory<DigitalAccountAdvertisementBottomSheetCache> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<SharedPreferences> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountAdvertisementBottomSheetCache digitalAccountAdvertisementBottomSheetCacheIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        return digitalAccountAdvertisementBottomSheetCacheIsEnabledMessageCompanion;
    }

    private DigitalAccountAdvertisementBottomSheetCache_Factory(Provider<SharedPreferences> provider) {
        this.FlutterError = provider;
    }

    private DigitalAccountAdvertisementBottomSheetCache IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountAdvertisementBottomSheetCache digitalAccountAdvertisementBottomSheetCache = new DigitalAccountAdvertisementBottomSheetCache(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 91 / 0;
        }
        return digitalAccountAdvertisementBottomSheetCache;
    }

    public static DigitalAccountAdvertisementBottomSheetCache_Factory FlutterError(Provider<SharedPreferences> provider) {
        int i = 2 % 2;
        DigitalAccountAdvertisementBottomSheetCache_Factory digitalAccountAdvertisementBottomSheetCache_Factory = new DigitalAccountAdvertisementBottomSheetCache_Factory(provider);
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountAdvertisementBottomSheetCache_Factory;
    }
}
