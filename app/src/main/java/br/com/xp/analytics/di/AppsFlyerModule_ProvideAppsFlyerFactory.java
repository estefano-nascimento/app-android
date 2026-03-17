package br.com.xp.analytics.di;

import com.appsflyer.AppsFlyerLib;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class AppsFlyerModule_ProvideAppsFlyerFactory implements Factory<AppsFlyerLib> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final AppsFlyerModule_ProvideAppsFlyerFactory IsEnabledMessage = new AppsFlyerModule_ProvideAppsFlyerFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AppsFlyerLib appsFlyerLibIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            appsFlyerLibIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 85 / 0;
        } else {
            appsFlyerLibIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = FlutterError + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
        return appsFlyerLibIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtils + 37;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static AppsFlyerLib IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerLib appsFlyerLibColorUtils = ColorUtils();
        int i4 = FlutterError + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return appsFlyerLibColorUtils;
    }

    public static AppsFlyerLib ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerLib appsFlyerLib = (AppsFlyerLib) Preconditions.IsEnabledMessage(AppsFlyerModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 17;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return appsFlyerLib;
    }

    public static AppsFlyerModule_ProvideAppsFlyerFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AppsFlyerModule_ProvideAppsFlyerFactory appsFlyerModule_ProvideAppsFlyerFactory = IsEnabledMessage;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
        return appsFlyerModule_ProvideAppsFlyerFactory;
    }
}
