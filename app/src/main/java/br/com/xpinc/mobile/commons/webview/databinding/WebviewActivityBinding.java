package br.com.xpinc.mobile.commons.webview.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.commons.webview.component.WebView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class WebviewActivityBinding extends ViewDataBinding {
    public final SomaXpErrorView ColorUtils;
    public final SomaProgressView FlutterError;
    public final SomaToolbar IsEnabledMessage;
    public final WebView IsEnabledMessageCompanion;

    protected WebviewActivityBinding(Object obj, View view, SomaProgressView somaProgressView, SomaXpErrorView somaXpErrorView, SomaToolbar somaToolbar, WebView webView) {
        super(obj, view, 0);
        this.FlutterError = somaProgressView;
        this.ColorUtils = somaXpErrorView;
        this.IsEnabledMessage = somaToolbar;
        this.IsEnabledMessageCompanion = webView;
    }
}
