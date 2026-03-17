package br.com.xpinc.preferencecenter.information.domain;

import br.com.xpinc.preferencecenter.information.data.PreferenceCenterInformationRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterInformationInteractorImpl_Factory implements Factory<PreferenceCenterInformationInteractorImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<PreferenceCenterInformationRepository> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PreferenceCenterInformationInteractorImpl preferenceCenterInformationInteractorImplColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            preferenceCenterInformationInteractorImplColorUtils = ColorUtils();
            int i3 = 50 / 0;
        } else {
            preferenceCenterInformationInteractorImplColorUtils = ColorUtils();
        }
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return preferenceCenterInformationInteractorImplColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PreferenceCenterInformationInteractorImpl_Factory(Provider<PreferenceCenterInformationRepository> provider, Provider<String> provider2) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private PreferenceCenterInformationInteractorImpl ColorUtils() {
        int i = 2 % 2;
        PreferenceCenterInformationInteractorImpl preferenceCenterInformationInteractorImpl = new PreferenceCenterInformationInteractorImpl(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterInformationInteractorImpl;
    }

    public static PreferenceCenterInformationInteractorImpl_Factory ColorUtils(Provider<PreferenceCenterInformationRepository> provider, Provider<String> provider2) {
        int i = 2 % 2;
        PreferenceCenterInformationInteractorImpl_Factory preferenceCenterInformationInteractorImpl_Factory = new PreferenceCenterInformationInteractorImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterInformationInteractorImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
