package androidx.webkit.internal;

import android.webkit.SafeBrowsingResponse;
import androidx.webkit.SafeBrowsingResponseCompat;
import androidx.webkit.internal.ApiFeature;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class SafeBrowsingResponseImpl extends SafeBrowsingResponseCompat {
    private SafeBrowsingResponseBoundaryInterface ColorUtilsCompanion;
    private SafeBrowsingResponse IsEnabledMessage;

    public SafeBrowsingResponseImpl(InvocationHandler invocationHandler) {
        this.ColorUtilsCompanion = (SafeBrowsingResponseBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    public SafeBrowsingResponseImpl(SafeBrowsingResponse safeBrowsingResponse) {
        this.IsEnabledMessage = safeBrowsingResponse;
    }

    private SafeBrowsingResponse oF_() {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = WebViewGlueCommunicator.IsEnabledMessageCompanion().oI_(Proxy.getInvocationHandler(this.ColorUtilsCompanion));
        }
        return this.IsEnabledMessage;
    }

    private SafeBrowsingResponseBoundaryInterface IsEnabledMessage() {
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = (SafeBrowsingResponseBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(SafeBrowsingResponseBoundaryInterface.class, WebViewGlueCommunicator.IsEnabledMessageCompanion().oJ_(this.IsEnabledMessage));
        }
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.webkit.SafeBrowsingResponseCompat
    public void IsEnabledMessageCompanion(boolean z) {
        ApiFeature.O_MR1 o_mr1 = WebViewFeatureInternal.IEngagementSignalsCallbackStubProxy;
        if (o_mr1.IsEnabledMessageCompanion()) {
            ApiHelperForOMR1.ox_(oF_(), z);
        } else {
            if (o_mr1.ColorUtilsCompanion()) {
                IsEnabledMessage().showInterstitial(z);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.SafeBrowsingResponseCompat
    public void IsEnabledMessage(boolean z) {
        ApiFeature.O_MR1 o_mr1 = WebViewFeatureInternal.IEngagementSignalsCallbackStub;
        if (o_mr1.IsEnabledMessageCompanion()) {
            ApiHelperForOMR1.ow_(oF_(), z);
        } else {
            if (o_mr1.ColorUtilsCompanion()) {
                IsEnabledMessage().proceed(z);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Override // androidx.webkit.SafeBrowsingResponseCompat
    public void FlutterError(boolean z) {
        ApiFeature.O_MR1 o_mr1 = WebViewFeatureInternal.IPostMessageServiceDefault;
        if (o_mr1.IsEnabledMessageCompanion()) {
            ApiHelperForOMR1.ov_(oF_(), z);
        } else {
            if (o_mr1.ColorUtilsCompanion()) {
                IsEnabledMessage().backToSafety(z);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }
}
