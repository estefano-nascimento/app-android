package br.com.xp.productoperations.success.deflector.presentation;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SuccessDeflectorAnalyticsImpl_Factory implements Factory<SuccessDeflectorAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuccessDeflectorAnalyticsImpl successDeflectorAnalyticsImplColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        return successDeflectorAnalyticsImplColorUtils;
    }

    private SuccessDeflectorAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.FlutterError = provider;
    }

    private SuccessDeflectorAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        SuccessDeflectorAnalyticsImpl successDeflectorAnalyticsImpl = new SuccessDeflectorAnalyticsImpl(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return successDeflectorAnalyticsImpl;
    }

    public static SuccessDeflectorAnalyticsImpl_Factory IsEnabledMessage(Provider<Analytics> provider) {
        int i = 2 % 2;
        SuccessDeflectorAnalyticsImpl_Factory successDeflectorAnalyticsImpl_Factory = new SuccessDeflectorAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return successDeflectorAnalyticsImpl_Factory;
    }
}
