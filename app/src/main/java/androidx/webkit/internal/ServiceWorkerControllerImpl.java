package androidx.webkit.internal;

import android.webkit.ServiceWorkerController;
import androidx.webkit.ServiceWorkerClientCompat;
import androidx.webkit.ServiceWorkerControllerCompat;
import androidx.webkit.ServiceWorkerWebSettingsCompat;
import androidx.webkit.internal.ApiFeature;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ServiceWorkerControllerImpl extends ServiceWorkerControllerCompat {
    private ServiceWorkerController ColorUtils;
    private ServiceWorkerControllerBoundaryInterface FlutterError;
    private final ServiceWorkerWebSettingsCompat IsEnabledMessageCompanion;

    public ServiceWorkerControllerImpl() {
        ApiFeature.N n = WebViewFeatureInternal.IPostMessageService;
        if (n.IsEnabledMessageCompanion()) {
            ServiceWorkerController serviceWorkerControllerOm_ = ApiHelperForN.om_();
            this.ColorUtils = serviceWorkerControllerOm_;
            this.FlutterError = null;
            if (serviceWorkerControllerOm_ == null) {
                this.ColorUtils = ApiHelperForN.om_();
            }
            this.IsEnabledMessageCompanion = ApiHelperForN.oo_(this.ColorUtils);
            return;
        }
        if (n.ColorUtilsCompanion()) {
            this.ColorUtils = null;
            ServiceWorkerControllerBoundaryInterface serviceWorkerControllerBoundaryInterfaceIsEnabledMessage = WebViewGlueCommunicator.ColorUtilsCompanion().IsEnabledMessage();
            this.FlutterError = serviceWorkerControllerBoundaryInterfaceIsEnabledMessage;
            this.IsEnabledMessageCompanion = new ServiceWorkerWebSettingsImpl(serviceWorkerControllerBoundaryInterfaceIsEnabledMessage.getServiceWorkerWebSettings());
            return;
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    @Override // androidx.webkit.ServiceWorkerControllerCompat
    public void FlutterError(ServiceWorkerClientCompat serviceWorkerClientCompat) {
        ApiFeature.N n = WebViewFeatureInternal.IPostMessageService;
        if (n.IsEnabledMessageCompanion()) {
            if (serviceWorkerClientCompat == null) {
                if (this.ColorUtils == null) {
                    this.ColorUtils = ApiHelperForN.om_();
                }
                ApiHelperForN.ot_(this.ColorUtils, null);
                return;
            } else {
                if (this.ColorUtils == null) {
                    this.ColorUtils = ApiHelperForN.om_();
                }
                ApiHelperForN.ou_(this.ColorUtils, serviceWorkerClientCompat);
                return;
            }
        }
        if (!n.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        if (serviceWorkerClientCompat == null) {
            if (this.FlutterError == null) {
                this.FlutterError = WebViewGlueCommunicator.ColorUtilsCompanion().IsEnabledMessage();
            }
            this.FlutterError.setServiceWorkerClient(null);
        } else {
            if (this.FlutterError == null) {
                this.FlutterError = WebViewGlueCommunicator.ColorUtilsCompanion().IsEnabledMessage();
            }
            this.FlutterError.setServiceWorkerClient(BoundaryInterfaceReflectionUtil.ColorUtilsCompanion(new ServiceWorkerClientAdapter(serviceWorkerClientCompat)));
        }
    }

    @Override // androidx.webkit.ServiceWorkerControllerCompat
    public ServiceWorkerWebSettingsCompat IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
