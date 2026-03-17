package br.com.xpinc.acquisition.checkout.fixedincome.main.domain;

import br.com.xpinc.acquisition.checkout.fixedincome.main.data.FixedIncomeRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeInteractorImpl_Factory implements Factory<FixedIncomeInteractorImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<FixedIncomeRemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private FixedIncomeInteractorImpl FlutterError() {
        int i = 2 % 2;
        FixedIncomeInteractorImpl fixedIncomeInteractorImpl = new FixedIncomeInteractorImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return fixedIncomeInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
