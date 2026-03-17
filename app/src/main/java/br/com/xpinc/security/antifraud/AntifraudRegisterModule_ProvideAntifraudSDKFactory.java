package br.com.xpinc.security.antifraud;

import br.com.xpinc.antifraud.AntifraudSDK;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class AntifraudRegisterModule_ProvideAntifraudSDKFactory implements Factory<AntifraudSDK> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<AntifraudProvider> FlutterError;
    private final AntifraudRegisterModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKColorUtils = ColorUtils();
        int i4 = ColorUtils + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDKColorUtils;
    }

    private AntifraudSDK ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKFlutterError = FlutterError(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return antifraudSDKFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AntifraudSDK FlutterError(AntifraudRegisterModule antifraudRegisterModule, AntifraudProvider antifraudProvider) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDK = (AntifraudSDK) Preconditions.IsEnabledMessage(antifraudRegisterModule.FlutterError(antifraudProvider), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDK;
    }
}
