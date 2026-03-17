package br.com.xpinc.deeplinkhandler.domain;

import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DeeplinkHandlerInteractor_Factory implements Factory<DeeplinkHandlerInteractor> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Set<XpFinanceDeepLink>> FlutterError;
    private final Provider<IDeeplinkCache> IsEnabledMessage;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkHandlerInteractor deeplinkHandlerInteractorColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        return deeplinkHandlerInteractorColorUtils;
    }

    private DeeplinkHandlerInteractor_Factory(Provider<IDeeplinkCache> provider, Provider<CustomerCache> provider2, Provider<Set<XpFinanceDeepLink>> provider3) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
    }

    private DeeplinkHandlerInteractor ColorUtils() {
        int i = 2 % 2;
        DeeplinkHandlerInteractor deeplinkHandlerInteractor = new DeeplinkHandlerInteractor(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return deeplinkHandlerInteractor;
        }
        throw null;
    }

    public static DeeplinkHandlerInteractor_Factory IsEnabledMessageCompanion(Provider<IDeeplinkCache> provider, Provider<CustomerCache> provider2, Provider<Set<XpFinanceDeepLink>> provider3) {
        int i = 2 % 2;
        DeeplinkHandlerInteractor_Factory deeplinkHandlerInteractor_Factory = new DeeplinkHandlerInteractor_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return deeplinkHandlerInteractor_Factory;
        }
        throw null;
    }
}
