package io.flutter.plugins.webviewflutter;

import androidx.webkit.WebResourceErrorCompat;

/* JADX INFO: loaded from: classes10.dex */
public class WebResourceErrorCompatProxyApi extends PigeonApiWebResourceErrorCompat {
    public WebResourceErrorCompatProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebResourceErrorCompat
    public long errorCode(WebResourceErrorCompat webResourceErrorCompat) {
        return webResourceErrorCompat.FlutterError();
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebResourceErrorCompat
    public String description(WebResourceErrorCompat webResourceErrorCompat) {
        return webResourceErrorCompat.IsEnabledMessageCompanion().toString();
    }
}
