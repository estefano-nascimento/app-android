package br.com.xpinc.mobile.commons.network.ssl;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsSslPinningImpl_Factory implements Factory<CommonsSslPinningImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SelectedEnvironment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CommonsSslPinningImpl commonsSslPinningImplFlutterError = FlutterError();
        int i4 = ColorUtils + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return commonsSslPinningImplFlutterError;
    }

    private CommonsSslPinningImpl_Factory(Provider<SelectedEnvironment> provider) {
        this.IsEnabledMessage = provider;
    }

    private CommonsSslPinningImpl FlutterError() {
        int i = 2 % 2;
        CommonsSslPinningImpl commonsSslPinningImpl = new CommonsSslPinningImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return commonsSslPinningImpl;
    }

    public static CommonsSslPinningImpl_Factory ColorUtils(Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        CommonsSslPinningImpl_Factory commonsSslPinningImpl_Factory = new CommonsSslPinningImpl_Factory(provider);
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return commonsSslPinningImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
