package androidx.webkit.internal;

import android.webkit.ServiceWorkerWebSettings;
import androidx.webkit.ServiceWorkerWebSettingsCompat;
import androidx.webkit.internal.ApiFeature;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.ServiceWorkerWebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ServiceWorkerWebSettingsImpl extends ServiceWorkerWebSettingsCompat {
    private ServiceWorkerWebSettings ColorUtils;
    private ServiceWorkerWebSettingsBoundaryInterface IsEnabledMessage;

    public ServiceWorkerWebSettingsImpl(ServiceWorkerWebSettings serviceWorkerWebSettings) {
        this.ColorUtils = serviceWorkerWebSettings;
    }

    public ServiceWorkerWebSettingsImpl(InvocationHandler invocationHandler) {
        this.IsEnabledMessage = (ServiceWorkerWebSettingsBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(ServiceWorkerWebSettingsBoundaryInterface.class, invocationHandler);
    }

    private ServiceWorkerWebSettings oG_() {
        if (this.ColorUtils == null) {
            this.ColorUtils = WebViewGlueCommunicator.IsEnabledMessageCompanion().oK_(Proxy.getInvocationHandler(this.IsEnabledMessage));
        }
        return this.ColorUtils;
    }

    private ServiceWorkerWebSettingsBoundaryInterface IsEnabledMessage() {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = (ServiceWorkerWebSettingsBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(ServiceWorkerWebSettingsBoundaryInterface.class, WebViewGlueCommunicator.IsEnabledMessageCompanion().oL_(this.ColorUtils));
        }
        return this.IsEnabledMessage;
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public void FlutterError(int i) {
        ApiFeature.N n = WebViewFeatureInternal.ITrustedWebActivityCallbackDefault;
        if (n.IsEnabledMessageCompanion()) {
            ApiHelperForN.os_(oG_(), i);
        } else {
            if (n.ColorUtilsCompanion()) {
                IsEnabledMessage().setCacheMode(i);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public int FlutterError() {
        ApiFeature.N n = WebViewFeatureInternal.ITrustedWebActivityCallbackDefault;
        if (n.IsEnabledMessageCompanion()) {
            return ApiHelperForN.ol_(oG_());
        }
        if (n.ColorUtilsCompanion()) {
            return IsEnabledMessage().getCacheMode();
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public void ColorUtils(boolean z) {
        ApiFeature.N n = WebViewFeatureInternal.ITrustedWebActivityCallback;
        if (n.IsEnabledMessageCompanion()) {
            ApiHelperForN.op_(oG_(), z);
        } else {
            if (n.ColorUtilsCompanion()) {
                IsEnabledMessage().setAllowContentAccess(z);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public boolean IsEnabledMessageCompanion() {
        ApiFeature.N n = WebViewFeatureInternal.ITrustedWebActivityCallback;
        if (n.IsEnabledMessageCompanion()) {
            return ApiHelperForN.oi_(oG_());
        }
        if (n.ColorUtilsCompanion()) {
            return IsEnabledMessage().getAllowContentAccess();
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public void IsEnabledMessage(boolean z) {
        ApiFeature.N n = WebViewFeatureInternal.IPostMessageService_Parcel;
        if (n.IsEnabledMessageCompanion()) {
            ApiHelperForN.oq_(oG_(), z);
        } else {
            if (n.ColorUtilsCompanion()) {
                IsEnabledMessage().setAllowFileAccess(z);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public boolean ColorUtilsCompanion() {
        ApiFeature.N n = WebViewFeatureInternal.IPostMessageService_Parcel;
        if (n.IsEnabledMessageCompanion()) {
            return ApiHelperForN.oj_(oG_());
        }
        if (n.ColorUtilsCompanion()) {
            return IsEnabledMessage().getAllowFileAccess();
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public void ColorUtilsCompanion(boolean z) {
        ApiFeature.N n = WebViewFeatureInternal.IPostMessageServiceStub;
        if (n.IsEnabledMessageCompanion()) {
            ApiHelperForN.or_(oG_(), z);
        } else {
            if (n.ColorUtilsCompanion()) {
                IsEnabledMessage().setBlockNetworkLoads(z);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public boolean ColorUtils() {
        ApiFeature.N n = WebViewFeatureInternal.IPostMessageServiceStub;
        if (n.IsEnabledMessageCompanion()) {
            return ApiHelperForN.ok_(oG_());
        }
        if (n.ColorUtilsCompanion()) {
            return IsEnabledMessage().getBlockNetworkLoads();
        }
        throw WebViewFeatureInternal.FlutterError();
    }
}
