package br.com.xpinc.mobile.commons.webview.domain;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WebViewInteractorImpl_Factory implements Factory<WebViewInteractorImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<BearerProviderSession> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        WebViewInteractorImpl webViewInteractorImplColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return webViewInteractorImplColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private WebViewInteractorImpl ColorUtils() {
        int i = 2 % 2;
        WebViewInteractorImpl webViewInteractorImpl = new WebViewInteractorImpl(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return webViewInteractorImpl;
    }
}
