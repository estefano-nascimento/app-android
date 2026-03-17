package br.com.xpinc.stock.commons.antifraud.domain;

import android.content.Context;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AntifraudInteractorImpl_Factory implements Factory<AntifraudInteractorImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<UserSessionManager> ColorUtils;
    private final Provider<Context> ColorUtilsCompanion;
    private final Provider<AntifraudSDK> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AntifraudInteractorImpl antifraudInteractorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudInteractorImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private AntifraudInteractorImpl_Factory(Provider<Context> provider, Provider<UserSessionManager> provider2, Provider<AntifraudSDK> provider3) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private AntifraudInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AntifraudInteractorImpl antifraudInteractorImpl = new AntifraudInteractorImpl(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return antifraudInteractorImpl;
    }

    public static AntifraudInteractorImpl_Factory FlutterError(Provider<Context> provider, Provider<UserSessionManager> provider2, Provider<AntifraudSDK> provider3) {
        int i = 2 % 2;
        AntifraudInteractorImpl_Factory antifraudInteractorImpl_Factory = new AntifraudInteractorImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return antifraudInteractorImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
