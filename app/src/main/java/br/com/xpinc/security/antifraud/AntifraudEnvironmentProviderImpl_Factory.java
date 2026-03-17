package br.com.xpinc.security.antifraud;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class AntifraudEnvironmentProviderImpl_Factory implements Factory<AntifraudEnvironmentProviderImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<SelectedEnvironment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AntifraudEnvironmentProviderImpl antifraudEnvironmentProviderImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return antifraudEnvironmentProviderImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private AntifraudEnvironmentProviderImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AntifraudEnvironmentProviderImpl antifraudEnvironmentProviderImpl = new AntifraudEnvironmentProviderImpl(this.IsEnabledMessage.get());
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudEnvironmentProviderImpl;
        }
        throw null;
    }
}
