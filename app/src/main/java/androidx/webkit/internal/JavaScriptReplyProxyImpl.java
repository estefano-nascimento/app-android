package androidx.webkit.internal;

import androidx.webkit.JavaScriptReplyProxy;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes6.dex */
public class JavaScriptReplyProxyImpl extends JavaScriptReplyProxy {
    private final JsReplyProxyBoundaryInterface IsEnabledMessage;

    private JavaScriptReplyProxyImpl(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.IsEnabledMessage = jsReplyProxyBoundaryInterface;
    }

    public static JavaScriptReplyProxyImpl IsEnabledMessage(InvocationHandler invocationHandler) {
        final JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (JavaScriptReplyProxyImpl) jsReplyProxyBoundaryInterface.getOrCreatePeer(new Callable() { // from class: androidx.webkit.internal.JavaScriptReplyProxyImpl$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return JavaScriptReplyProxyImpl.IsEnabledMessageCompanion(jsReplyProxyBoundaryInterface);
            }
        });
    }

    static /* synthetic */ Object IsEnabledMessageCompanion(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) throws Exception {
        return new JavaScriptReplyProxyImpl(jsReplyProxyBoundaryInterface);
    }

    @Override // androidx.webkit.JavaScriptReplyProxy
    public final void ColorUtilsCompanion(String str) {
        if (WebViewFeatureInternal.read.ColorUtilsCompanion()) {
            this.IsEnabledMessage.postMessage(str);
            return;
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    @Override // androidx.webkit.JavaScriptReplyProxy
    public final void IsEnabledMessageCompanion(byte[] bArr) {
        Objects.requireNonNull(bArr, "ArrayBuffer must be non-null");
        if (WebViewFeatureInternal.INotificationSideChannelStub.ColorUtilsCompanion()) {
            this.IsEnabledMessage.postMessageWithPayload(BoundaryInterfaceReflectionUtil.ColorUtilsCompanion(new WebMessagePayloadAdapter(bArr)));
            return;
        }
        throw WebViewFeatureInternal.FlutterError();
    }
}
