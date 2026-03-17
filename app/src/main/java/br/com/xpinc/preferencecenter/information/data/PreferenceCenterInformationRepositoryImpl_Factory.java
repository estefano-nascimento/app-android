package br.com.xpinc.preferencecenter.information.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterInformationRepositoryImpl_Factory implements Factory<PreferenceCenterInformationRepositoryImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<PreferenceCenterInformationService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private PreferenceCenterInformationRepositoryImpl_Factory(Provider<PreferenceCenterInformationService> provider) {
        this.ColorUtils = provider;
    }

    private PreferenceCenterInformationRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PreferenceCenterInformationRepositoryImpl preferenceCenterInformationRepositoryImpl = new PreferenceCenterInformationRepositoryImpl(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterInformationRepositoryImpl;
    }

    public static PreferenceCenterInformationRepositoryImpl_Factory ColorUtilsCompanion(Provider<PreferenceCenterInformationService> provider) {
        int i = 2 % 2;
        PreferenceCenterInformationRepositoryImpl_Factory preferenceCenterInformationRepositoryImpl_Factory = new PreferenceCenterInformationRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterInformationRepositoryImpl_Factory;
    }
}
