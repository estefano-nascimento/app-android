package br.com.xpinc.mobile.commons.adobe.repository;

import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AdobeRepositoryImpl_Factory implements Factory<AdobeRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<SelectedFlavor> ColorUtils;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        AdobeRepositoryImpl adobeRepositoryImplColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return adobeRepositoryImplColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private AdobeRepositoryImpl_Factory(Provider<RemoteConfig> provider, Provider<SelectedFlavor> provider2) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
    }

    private AdobeRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        AdobeRepositoryImpl adobeRepositoryImpl = new AdobeRepositoryImpl(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return adobeRepositoryImpl;
    }

    public static AdobeRepositoryImpl_Factory FlutterError(Provider<RemoteConfig> provider, Provider<SelectedFlavor> provider2) {
        int i = 2 % 2;
        AdobeRepositoryImpl_Factory adobeRepositoryImpl_Factory = new AdobeRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return adobeRepositoryImpl_Factory;
    }
}
