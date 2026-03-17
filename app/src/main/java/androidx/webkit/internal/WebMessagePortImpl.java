package androidx.webkit.internal;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import androidx.webkit.internal.ApiFeature;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebMessagePortImpl extends WebMessagePortCompat {
    private WebMessagePort ColorUtils;
    private WebMessagePortBoundaryInterface IsEnabledMessage;

    public WebMessagePortImpl(WebMessagePort webMessagePort) {
        this.ColorUtils = webMessagePort;
    }

    public WebMessagePortImpl(InvocationHandler invocationHandler) {
        this.IsEnabledMessage = (WebMessagePortBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebMessagePortBoundaryInterface.class, invocationHandler);
    }

    private WebMessagePort FlutterError() {
        if (this.ColorUtils == null) {
            this.ColorUtils = WebViewGlueCommunicator.IsEnabledMessageCompanion().ColorUtils(Proxy.getInvocationHandler(this.IsEnabledMessage));
        }
        return this.ColorUtils;
    }

    private WebMessagePortBoundaryInterface IsEnabledMessageCompanion() {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = (WebMessagePortBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebMessagePortBoundaryInterface.class, WebViewGlueCommunicator.IsEnabledMessageCompanion().ColorUtilsCompanion(this.ColorUtils));
        }
        return this.IsEnabledMessage;
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public void ColorUtilsCompanion(WebMessageCompat webMessageCompat) {
        ApiFeature.M m = WebViewFeatureInternal.RemoteActionCompatParcelizer;
        if (m.IsEnabledMessageCompanion() && webMessageCompat.ColorUtils() == 0) {
            ApiHelperForM.IsEnabledMessage(FlutterError(), ApiHelperForM.IsEnabledMessageCompanion(webMessageCompat));
        } else {
            if (m.ColorUtilsCompanion() && WebMessageAdapter.IsEnabledMessageCompanion(webMessageCompat.ColorUtils())) {
                IsEnabledMessageCompanion().postMessage(BoundaryInterfaceReflectionUtil.ColorUtilsCompanion(new WebMessageAdapter(webMessageCompat)));
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public void IsEnabledMessage() {
        ApiFeature.M m = WebViewFeatureInternal.INotificationSideChannel_Parcel;
        if (m.IsEnabledMessageCompanion()) {
            ApiHelperForM.FlutterError(FlutterError());
        } else {
            if (m.ColorUtilsCompanion()) {
                IsEnabledMessageCompanion().close();
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public void ColorUtilsCompanion(WebMessagePortCompat.WebMessageCallbackCompat webMessageCallbackCompat) {
        ApiFeature.M m = WebViewFeatureInternal.write;
        if (m.ColorUtilsCompanion()) {
            IsEnabledMessageCompanion().setWebMessageCallback(BoundaryInterfaceReflectionUtil.ColorUtilsCompanion(new WebMessageCallbackAdapter(webMessageCallbackCompat)));
        } else {
            if (m.IsEnabledMessageCompanion()) {
                ApiHelperForM.FlutterError(FlutterError(), webMessageCallbackCompat);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public WebMessagePort ColorUtils() {
        return FlutterError();
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public InvocationHandler ColorUtilsCompanion() {
        return Proxy.getInvocationHandler(IsEnabledMessageCompanion());
    }

    public static WebMessagePortCompat[] IsEnabledMessage(WebMessagePort[] webMessagePortArr) {
        if (webMessagePortArr == null) {
            return null;
        }
        WebMessagePortCompat[] webMessagePortCompatArr = new WebMessagePortCompat[webMessagePortArr.length];
        for (int i = 0; i < webMessagePortArr.length; i++) {
            webMessagePortCompatArr[i] = new WebMessagePortImpl(webMessagePortArr[i]);
        }
        return webMessagePortCompatArr;
    }

    public static WebMessagePort[] ColorUtilsCompanion(WebMessagePortCompat[] webMessagePortCompatArr) {
        if (webMessagePortCompatArr == null) {
            return null;
        }
        int length = webMessagePortCompatArr.length;
        WebMessagePort[] webMessagePortArr = new WebMessagePort[length];
        for (int i = 0; i < length; i++) {
            webMessagePortArr[i] = webMessagePortCompatArr[i].ColorUtils();
        }
        return webMessagePortArr;
    }

    public static WebMessage FlutterError(WebMessageCompat webMessageCompat) {
        return ApiHelperForM.IsEnabledMessageCompanion(webMessageCompat);
    }

    public static WebMessageCompat IsEnabledMessage(WebMessage webMessage) {
        return ApiHelperForM.IsEnabledMessage(webMessage);
    }
}
