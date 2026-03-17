package br.com.xpinc.mobile.commons.rasp.domain;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.rasp.data.RaspCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class RaspInteractorImpl_Factory implements Factory<RaspInteractorImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> ColorUtilsCompanion;
    private final Provider<RaspCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private RaspInteractorImpl_Factory(Provider<RaspCache> provider, Provider<Analytics> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private RaspInteractorImpl ColorUtils() {
        int i = 2 % 2;
        RaspInteractorImpl raspInteractorImpl = new RaspInteractorImpl(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return raspInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static RaspInteractorImpl_Factory FlutterError(Provider<RaspCache> provider, Provider<Analytics> provider2) {
        int i = 2 % 2;
        RaspInteractorImpl_Factory raspInteractorImpl_Factory = new RaspInteractorImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return raspInteractorImpl_Factory;
    }
}
