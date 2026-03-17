package br.com.xpinc.mobile.commons.deeplink.domain;

import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseDeeplinkUseCaseImpl_Factory implements Factory<BaseDeeplinkUseCaseImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<IDeeplinkCache> IsEnabledMessage;
    private final Provider<Set<BaseDeeplinkRouteModel>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BaseDeeplinkUseCaseImpl baseDeeplinkUseCaseImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return baseDeeplinkUseCaseImplColorUtilsCompanion;
        }
        throw null;
    }

    private BaseDeeplinkUseCaseImpl_Factory(Provider<IDeeplinkCache> provider, Provider<CustomerCache> provider2, Provider<Set<BaseDeeplinkRouteModel>> provider3) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private BaseDeeplinkUseCaseImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        BaseDeeplinkUseCaseImpl baseDeeplinkUseCaseImpl = new BaseDeeplinkUseCaseImpl(this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
        return baseDeeplinkUseCaseImpl;
    }

    public static BaseDeeplinkUseCaseImpl_Factory ColorUtils(Provider<IDeeplinkCache> provider, Provider<CustomerCache> provider2, Provider<Set<BaseDeeplinkRouteModel>> provider3) {
        int i = 2 % 2;
        BaseDeeplinkUseCaseImpl_Factory baseDeeplinkUseCaseImpl_Factory = new BaseDeeplinkUseCaseImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return baseDeeplinkUseCaseImpl_Factory;
        }
        throw null;
    }
}
