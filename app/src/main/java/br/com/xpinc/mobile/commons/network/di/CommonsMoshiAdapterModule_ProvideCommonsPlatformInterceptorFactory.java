package br.com.xpinc.mobile.commons.network.di;

import com.squareup.moshi.JsonAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsMoshiAdapterModule_ProvideCommonsPlatformInterceptorFactory implements Factory<JsonAdapter.Factory> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final CommonsMoshiAdapterModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter.Factory factoryFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        return factoryFlutterError;
    }

    private CommonsMoshiAdapterModule_ProvideCommonsPlatformInterceptorFactory(CommonsMoshiAdapterModule commonsMoshiAdapterModule) {
        this.ColorUtils = commonsMoshiAdapterModule;
    }

    private JsonAdapter.Factory FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(this.ColorUtils);
            obj.hashCode();
            throw null;
        }
        JsonAdapter.Factory factoryColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils);
        int i3 = ColorUtilsCompanion + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return factoryColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static CommonsMoshiAdapterModule_ProvideCommonsPlatformInterceptorFactory ColorUtils(CommonsMoshiAdapterModule commonsMoshiAdapterModule) {
        int i = 2 % 2;
        CommonsMoshiAdapterModule_ProvideCommonsPlatformInterceptorFactory commonsMoshiAdapterModule_ProvideCommonsPlatformInterceptorFactory = new CommonsMoshiAdapterModule_ProvideCommonsPlatformInterceptorFactory(commonsMoshiAdapterModule);
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return commonsMoshiAdapterModule_ProvideCommonsPlatformInterceptorFactory;
        }
        throw null;
    }

    private static JsonAdapter.Factory ColorUtilsCompanion(CommonsMoshiAdapterModule commonsMoshiAdapterModule) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter.Factory factory = (JsonAdapter.Factory) Preconditions.IsEnabledMessage(commonsMoshiAdapterModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return factory;
    }
}
