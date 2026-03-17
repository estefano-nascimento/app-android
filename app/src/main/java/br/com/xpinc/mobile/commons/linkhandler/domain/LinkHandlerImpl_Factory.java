package br.com.xpinc.mobile.commons.linkhandler.domain;

import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.linkhandler.OptionsLink;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class LinkHandlerImpl_Factory implements Factory<LinkHandlerImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Set<OptionsLink>> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessage;
    private final Provider<IDeeplinkCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LinkHandlerImpl IsEnabledMessage() {
        int i = 2 % 2;
        LinkHandlerImpl linkHandlerImpl = new LinkHandlerImpl(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return linkHandlerImpl;
    }
}
