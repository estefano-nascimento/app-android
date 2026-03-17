package br.com.xp.carteira.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class AdobeConfigsModule_ProvideAdobeCoreIdFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final AdobeConfigsModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AdobeConfigsModule_ProvideAdobeCoreIdFactory(AdobeConfigsModule adobeConfigsModule) {
        this.IsEnabledMessageCompanion = adobeConfigsModule;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        throw null;
    }

    public static AdobeConfigsModule_ProvideAdobeCoreIdFactory IsEnabledMessage(AdobeConfigsModule adobeConfigsModule) {
        int i = 2 % 2;
        AdobeConfigsModule_ProvideAdobeCoreIdFactory adobeConfigsModule_ProvideAdobeCoreIdFactory = new AdobeConfigsModule_ProvideAdobeCoreIdFactory(adobeConfigsModule);
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return adobeConfigsModule_ProvideAdobeCoreIdFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtilsCompanion(AdobeConfigsModule adobeConfigsModule) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(adobeConfigsModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
