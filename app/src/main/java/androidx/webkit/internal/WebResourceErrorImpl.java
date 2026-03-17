package androidx.webkit.internal;

import android.webkit.WebResourceError;
import androidx.webkit.WebResourceErrorCompat;
import androidx.webkit.internal.ApiFeature;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebResourceErrorImpl extends WebResourceErrorCompat {
    private WebResourceError ColorUtilsCompanion;
    private WebResourceErrorBoundaryInterface IsEnabledMessageCompanion;

    public WebResourceErrorImpl(InvocationHandler invocationHandler) {
        this.IsEnabledMessageCompanion = (WebResourceErrorBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    public WebResourceErrorImpl(WebResourceError webResourceError) {
        this.ColorUtilsCompanion = webResourceError;
    }

    private WebResourceError ColorUtils() {
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = WebViewGlueCommunicator.IsEnabledMessageCompanion().ColorUtilsCompanion(Proxy.getInvocationHandler(this.IsEnabledMessageCompanion));
        }
        return this.ColorUtilsCompanion;
    }

    private WebResourceErrorBoundaryInterface IsEnabledMessage() {
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = (WebResourceErrorBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebResourceErrorBoundaryInterface.class, WebViewGlueCommunicator.IsEnabledMessageCompanion().FlutterError(this.ColorUtilsCompanion));
        }
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.webkit.WebResourceErrorCompat
    public int FlutterError() {
        ApiFeature.M m = WebViewFeatureInternal.AudioAttributesImplApi26Parcelizer;
        if (m.IsEnabledMessageCompanion()) {
            return ApiHelperForM.ColorUtilsCompanion(ColorUtils());
        }
        if (m.ColorUtilsCompanion()) {
            return IsEnabledMessage().getErrorCode();
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    @Override // androidx.webkit.WebResourceErrorCompat
    public CharSequence IsEnabledMessageCompanion() {
        ApiFeature.M m = WebViewFeatureInternal.IconCompatParcelizer;
        if (m.IsEnabledMessageCompanion()) {
            return ApiHelperForM.IsEnabledMessage(ColorUtils());
        }
        if (m.ColorUtilsCompanion()) {
            return IsEnabledMessage().getDescription();
        }
        throw WebViewFeatureInternal.FlutterError();
    }
}
