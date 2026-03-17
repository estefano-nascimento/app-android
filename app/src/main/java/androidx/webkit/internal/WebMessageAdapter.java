package androidx.webkit.internal;

import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebMessageAdapter implements WebMessageBoundaryInterface {
    private static final String[] IsEnabledMessage = {"WEB_MESSAGE_ARRAY_BUFFER"};
    private final WebMessageCompat ColorUtils;

    public WebMessageAdapter(WebMessageCompat webMessageCompat) {
        this.ColorUtils = webMessageCompat;
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    @Deprecated
    public String getData() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler getMessagePayload() {
        WebMessagePayloadAdapter webMessagePayloadAdapter;
        int iColorUtils = this.ColorUtils.ColorUtils();
        if (iColorUtils == 0) {
            webMessagePayloadAdapter = new WebMessagePayloadAdapter(this.ColorUtils.IsEnabledMessageCompanion());
        } else if (iColorUtils == 1) {
            webMessagePayloadAdapter = new WebMessagePayloadAdapter((byte[]) Objects.requireNonNull(this.ColorUtils.FlutterError()));
        } else {
            StringBuilder sb = new StringBuilder("Unknown web message payload type: ");
            sb.append(this.ColorUtils.ColorUtils());
            throw new IllegalStateException(sb.toString());
        }
        return BoundaryInterfaceReflectionUtil.ColorUtilsCompanion(webMessagePayloadAdapter);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler[] getPorts() {
        WebMessagePortCompat[] webMessagePortCompatArrIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        if (webMessagePortCompatArrIsEnabledMessage == null) {
            return null;
        }
        InvocationHandler[] invocationHandlerArr = new InvocationHandler[webMessagePortCompatArrIsEnabledMessage.length];
        for (int i = 0; i < webMessagePortCompatArrIsEnabledMessage.length; i++) {
            invocationHandlerArr[i] = webMessagePortCompatArrIsEnabledMessage[i].ColorUtilsCompanion();
        }
        return invocationHandlerArr;
    }

    public static boolean IsEnabledMessageCompanion(int i) {
        if (i != 0) {
            return i == 1 && WebViewFeatureInternal.INotificationSideChannelStub.ColorUtilsCompanion();
        }
        return true;
    }

    public static WebMessageCompat FlutterError(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        WebMessagePortCompat[] webMessagePortCompatArr = new WebMessagePortCompat[ports.length];
        for (int i = 0; i < ports.length; i++) {
            webMessagePortCompatArr[i] = new WebMessagePortImpl(ports[i]);
        }
        if (WebViewFeatureInternal.INotificationSideChannelStub.ColorUtilsCompanion()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                return new WebMessageCompat(webMessagePayloadBoundaryInterface.getAsString(), webMessagePortCompatArr);
            }
            if (type != 1) {
                return null;
            }
            return new WebMessageCompat(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), webMessagePortCompatArr);
        }
        return new WebMessageCompat(webMessageBoundaryInterface.getData(), webMessagePortCompatArr);
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return IsEnabledMessage;
    }
}
