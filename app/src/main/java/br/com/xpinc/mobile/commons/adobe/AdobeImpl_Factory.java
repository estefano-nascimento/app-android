package br.com.xpinc.mobile.commons.adobe;

import android.app.Application;
import br.com.xpinc.mobile.commons.adobe.repository.AdobeRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AdobeImpl_Factory implements Factory<AdobeImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<AdobeRepository> ColorUtils;
    private final Provider<String> ColorUtilsCompanion;
    private final Provider<Application> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        AdobeImpl adobeImplColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return adobeImplColorUtils;
    }

    private AdobeImpl_Factory(Provider<AdobeRepository> provider, Provider<Application> provider2, Provider<String> provider3) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtilsCompanion = provider3;
    }

    private AdobeImpl ColorUtils() {
        int i = 2 % 2;
        AdobeImpl adobeImpl = new AdobeImpl(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return adobeImpl;
    }

    public static AdobeImpl_Factory ColorUtils(Provider<AdobeRepository> provider, Provider<Application> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        AdobeImpl_Factory adobeImpl_Factory = new AdobeImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return adobeImpl_Factory;
        }
        throw null;
    }
}
