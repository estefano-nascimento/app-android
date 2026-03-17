package androidx.webkit.internal;

import androidx.webkit.TracingConfig;
import androidx.webkit.TracingController;
import androidx.webkit.internal.ApiFeature;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class TracingControllerImpl extends TracingController {
    private android.webkit.TracingController FlutterError;
    private TracingControllerBoundaryInterface IsEnabledMessage;

    public TracingControllerImpl() {
        ApiFeature.P p = WebViewFeatureInternal.INotificationSideChannel;
        if (p.IsEnabledMessageCompanion()) {
            this.FlutterError = ApiHelperForP.oy_();
            this.IsEnabledMessage = null;
        } else {
            if (p.ColorUtilsCompanion()) {
                this.FlutterError = null;
                this.IsEnabledMessage = WebViewGlueCommunicator.ColorUtilsCompanion().ColorUtilsCompanion();
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.TracingController
    public final boolean IsEnabledMessage() {
        ApiFeature.P p = WebViewFeatureInternal.INotificationSideChannel;
        if (p.IsEnabledMessageCompanion()) {
            if (this.FlutterError == null) {
                this.FlutterError = ApiHelperForP.oy_();
            }
            return ApiHelperForP.oz_(this.FlutterError);
        }
        if (p.ColorUtilsCompanion()) {
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = WebViewGlueCommunicator.ColorUtilsCompanion().ColorUtilsCompanion();
            }
            return this.IsEnabledMessage.isTracing();
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    @Override // androidx.webkit.TracingController
    public final void IsEnabledMessageCompanion(TracingConfig tracingConfig) {
        if (tracingConfig == null) {
            throw new IllegalArgumentException("Tracing config must be non null");
        }
        ApiFeature.P p = WebViewFeatureInternal.INotificationSideChannel;
        if (p.IsEnabledMessageCompanion()) {
            if (this.FlutterError == null) {
                this.FlutterError = ApiHelperForP.oy_();
            }
            ApiHelperForP.oA_(this.FlutterError, tracingConfig);
        } else {
            if (p.ColorUtilsCompanion()) {
                if (this.IsEnabledMessage == null) {
                    this.IsEnabledMessage = WebViewGlueCommunicator.ColorUtilsCompanion().ColorUtilsCompanion();
                }
                this.IsEnabledMessage.start(tracingConfig.ColorUtils, tracingConfig.ColorUtilsCompanion, tracingConfig.FlutterError);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.TracingController
    public final boolean ColorUtilsCompanion(OutputStream outputStream, Executor executor) {
        ApiFeature.P p = WebViewFeatureInternal.INotificationSideChannel;
        if (p.IsEnabledMessageCompanion()) {
            if (this.FlutterError == null) {
                this.FlutterError = ApiHelperForP.oy_();
            }
            return ApiHelperForP.oB_(this.FlutterError, outputStream, executor);
        }
        if (p.ColorUtilsCompanion()) {
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = WebViewGlueCommunicator.ColorUtilsCompanion().ColorUtilsCompanion();
            }
            return this.IsEnabledMessage.stop(outputStream, executor);
        }
        throw WebViewFeatureInternal.FlutterError();
    }
}
