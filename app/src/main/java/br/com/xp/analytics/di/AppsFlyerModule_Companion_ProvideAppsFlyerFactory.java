package br.com.xp.analytics.di;

import br.com.xp.analytics.di.AppsFlyerModule;
import com.appsflyer.AppsFlyerLib;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class AppsFlyerModule_Companion_ProvideAppsFlyerFactory implements Factory<AppsFlyerLib> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final AppsFlyerModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerLib appsFlyerLibColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return appsFlyerLibColorUtils;
    }

    private AppsFlyerLib ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerLib appsFlyerLibFlutterError = FlutterError(this.IsEnabledMessageCompanion);
        int i4 = ColorUtilsCompanion + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
        return appsFlyerLibFlutterError;
    }

    private static AppsFlyerLib FlutterError(AppsFlyerModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerLib appsFlyerLib = (AppsFlyerLib) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return appsFlyerLib;
    }
}
