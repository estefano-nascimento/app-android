package androidx.webkit.internal;

import androidx.webkit.ProxyConfig;
import androidx.webkit.ProxyController;
import androidx.webkit.internal.ApiFeature;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class ProxyControllerImpl extends ProxyController {
    private ProxyControllerBoundaryInterface ColorUtilsCompanion;

    @Override // androidx.webkit.ProxyController
    public final void IsEnabledMessageCompanion(ProxyConfig proxyConfig, Executor executor, Runnable runnable) {
        ApiFeature.NoFramework noFramework = WebViewFeatureInternal.ICustomTabsCallbackDefault;
        ApiFeature.NoFramework noFramework2 = WebViewFeatureInternal.ICustomTabsService;
        List listUnmodifiableList = Collections.unmodifiableList(proxyConfig.IsEnabledMessage);
        String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, listUnmodifiableList.size(), 2);
        for (int i = 0; i < listUnmodifiableList.size(); i++) {
            strArr[i][0] = ((ProxyConfig.ProxyRule) listUnmodifiableList.get(i)).IsEnabledMessageCompanion;
            strArr[i][1] = ((ProxyConfig.ProxyRule) listUnmodifiableList.get(i)).FlutterError;
        }
        String[] strArr2 = (String[]) Collections.unmodifiableList(proxyConfig.IsEnabledMessageCompanion).toArray(new String[0]);
        if (noFramework.ColorUtilsCompanion() && !proxyConfig.ColorUtils) {
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = WebViewGlueCommunicator.ColorUtilsCompanion().IsEnabledMessageCompanion();
            }
            this.ColorUtilsCompanion.setProxyOverride(strArr, strArr2, runnable, executor);
        } else {
            if (noFramework.ColorUtilsCompanion() && noFramework2.ColorUtilsCompanion()) {
                if (this.ColorUtilsCompanion == null) {
                    this.ColorUtilsCompanion = WebViewGlueCommunicator.ColorUtilsCompanion().IsEnabledMessageCompanion();
                }
                this.ColorUtilsCompanion.setProxyOverride(strArr, strArr2, runnable, executor, proxyConfig.ColorUtils);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.ProxyController
    public final void ColorUtilsCompanion(Executor executor, Runnable runnable) {
        if (WebViewFeatureInternal.ICustomTabsCallbackDefault.ColorUtilsCompanion()) {
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = WebViewGlueCommunicator.ColorUtilsCompanion().IsEnabledMessageCompanion();
            }
            this.ColorUtilsCompanion.clearProxyOverride(runnable, executor);
            return;
        }
        throw WebViewFeatureInternal.FlutterError();
    }
}
