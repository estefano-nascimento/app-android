package br.com.xpinc.mobile.commons.session.infoaccount.provider.data;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class InfoDigitalAccountRepositoryImpl_Factory implements Factory<InfoDigitalAccountRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<CustomerCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InfoDigitalAccountRepositoryImpl infoDigitalAccountRepositoryImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return infoDigitalAccountRepositoryImplColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InfoDigitalAccountRepositoryImpl_Factory(Provider<CustomerCache> provider) {
        this.IsEnabledMessage = provider;
    }

    private InfoDigitalAccountRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        InfoDigitalAccountRepositoryImpl infoDigitalAccountRepositoryImpl = new InfoDigitalAccountRepositoryImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
        return infoDigitalAccountRepositoryImpl;
    }

    public static InfoDigitalAccountRepositoryImpl_Factory FlutterError(Provider<CustomerCache> provider) {
        int i = 2 % 2;
        InfoDigitalAccountRepositoryImpl_Factory infoDigitalAccountRepositoryImpl_Factory = new InfoDigitalAccountRepositoryImpl_Factory(provider);
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return infoDigitalAccountRepositoryImpl_Factory;
    }
}
