package br.com.xpinc.mobile.commons.navigation.internal;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class NavigatorImpl_Factory implements Factory<NavigatorImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Map<Class<? extends NavDirection>, Provider<IntentResolver<?>>>> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        NavigatorImpl navigatorImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return navigatorImplColorUtils;
    }

    private NavigatorImpl ColorUtils() {
        int i = 2 % 2;
        NavigatorImpl navigatorImpl = new NavigatorImpl(this.FlutterError.get());
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return navigatorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
