package br.com.xp.push.shoppingCart.presentation.fragment.html.domain;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushHtmlInteractorImpl_Factory implements Factory<PushHtmlInteractorImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<String> ColorUtils;
    private final Provider<BearerProviderSession> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PushHtmlInteractorImpl_Factory(Provider<String> provider, Provider<BearerProviderSession> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
    }

    private PushHtmlInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        PushHtmlInteractorImpl pushHtmlInteractorImpl = new PushHtmlInteractorImpl(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pushHtmlInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PushHtmlInteractorImpl_Factory ColorUtils(Provider<String> provider, Provider<BearerProviderSession> provider2) {
        int i = 2 % 2;
        PushHtmlInteractorImpl_Factory pushHtmlInteractorImpl_Factory = new PushHtmlInteractorImpl_Factory(provider, provider2);
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pushHtmlInteractorImpl_Factory;
    }
}
