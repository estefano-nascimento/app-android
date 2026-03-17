package br.com.xpinc.mobile.commons.webview.presentation;

import br.com.xpinc.mobile.commons.webview.domain.WebViewInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WebViewViewModel_Factory implements Factory<WebViewViewModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<WebViewInteractor> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WebViewViewModel webViewViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return webViewViewModelIsEnabledMessageCompanion;
    }

    private WebViewViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        WebViewViewModel webViewViewModel = new WebViewViewModel(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return webViewViewModel;
    }
}
