package br.com.xpinc.mobile.commons.session.infoaccount.provider.domain;

import br.com.xpinc.mobile.commons.session.infoaccount.provider.data.InfoDigitalAccountRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class InfoDigitalAccountProviderImpl_Factory implements Factory<InfoDigitalAccountProviderImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<InfoDigitalAccountRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InfoDigitalAccountProviderImpl_Factory(Provider<InfoDigitalAccountRepository> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private InfoDigitalAccountProviderImpl FlutterError() {
        int i = 2 % 2;
        InfoDigitalAccountProviderImpl infoDigitalAccountProviderImpl = new InfoDigitalAccountProviderImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return infoDigitalAccountProviderImpl;
    }

    public static InfoDigitalAccountProviderImpl_Factory ColorUtils(Provider<InfoDigitalAccountRepository> provider) {
        int i = 2 % 2;
        InfoDigitalAccountProviderImpl_Factory infoDigitalAccountProviderImpl_Factory = new InfoDigitalAccountProviderImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return infoDigitalAccountProviderImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
