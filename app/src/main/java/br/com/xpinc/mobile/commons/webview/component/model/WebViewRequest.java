package br.com.xpinc.mobile.commons.webview.component.model;

import android.net.Uri;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\tJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000f\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;", "", "", "url", "title", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCookies", "()Ljava/lang/String;", "getDomain", "getScheme", "getHost", "Ljava/lang/String;", "getUrl", "getTitle", "getToken", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class WebViewRequest {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DOMAIN_FORMAT = "%s://%s";
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static final String SESSION_COOKIE_CLEAR = "XPUSERTOKEN=%s; Path=/; Secure; Domain=.clear.com.br";
    private static final String SESSION_COOKIE_HML = "XPUSERTOKEN=%s; Path=/; Secure; Domain=.blob.core.windows.net";
    private static final String SESSION_COOKIE_RICO = "XPUSERTOKEN=%s; Path=/; Secure; Domain=.rico.com.vc";
    private static final String SESSION_COOKIE_XP = "XPUSERTOKEN=%s; Path=/; Secure; Domain=.xpi.com.br";
    private final String title;
    private final String token;
    private final String url;

    public WebViewRequest(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.url = str;
        this.title = str2;
        this.token = str3;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest$Companion;", "", "<init>", "()V", "", "SESSION_COOKIE_XP", "Ljava/lang/String;", "SESSION_COOKIE_RICO", "SESSION_COOKIE_CLEAR", "SESSION_COOKIE_HML", "DOMAIN_FORMAT"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public String getCookies() {
        String str;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 33;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str2 = this.url;
        if (str2 != null && StringsKt.contains$default((CharSequence) str2, (CharSequence) "xpi.com.br", false, 2, (Object) null)) {
            String str3 = String.format(SESSION_COOKIE_XP, Arrays.copyOf(new Object[]{getToken()}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "");
            return str3;
        }
        if (str2 != null && StringsKt.contains$default((CharSequence) str2, (CharSequence) "rico.com.vc", false, 2, (Object) null)) {
            int i4 = ColorUtilsCompanion + 3;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str = String.format(SESSION_COOKIE_RICO, Arrays.copyOf(new Object[]{getToken()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "");
            i = ColorUtils + 29;
            ColorUtilsCompanion = i % 128;
        } else {
            if (str2 != null && StringsKt.contains$default((CharSequence) str2, (CharSequence) "clear.com.br", false, 2, (Object) null)) {
                String str4 = String.format(SESSION_COOKIE_CLEAR, Arrays.copyOf(new Object[]{getToken()}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "");
                return str4;
            }
            str = String.format(SESSION_COOKIE_HML, Arrays.copyOf(new Object[]{getToken()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "");
            i = ColorUtilsCompanion + 111;
            ColorUtils = i % 128;
        }
        int i6 = i % 2;
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052 A[PHI: r1
      0x0052: PHI (r1v11 java.lang.String) = (r1v10 java.lang.String), (r1v15 java.lang.String) binds: [B:10:0x004f, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getDomain() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = r8.url
            java.lang.String r2 = ""
            if (r1 == 0) goto L53
            int r1 = br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtilsCompanion
            int r1 = r1 + 15
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtils = r3
            int r1 = r1 % r0
            java.lang.String r3 = "%s://%s"
            r4 = 1
            if (r1 == 0) goto L35
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r5 = r8.getScheme()
            r1[r4] = r5
            java.lang.String r5 = r8.getHost()
            r1[r4] = r5
            r4 = 5
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r1 = java.lang.String.format(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            if (r1 != 0) goto L52
            goto L53
        L35:
            java.lang.String r1 = r8.getScheme()
            java.lang.String r5 = r8.getHost()
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r7 = 0
            r6[r7] = r1
            r6[r4] = r5
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r6, r0)
            java.lang.String r1 = java.lang.String.format(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            if (r1 != 0) goto L52
            goto L53
        L52:
            r2 = r1
        L53:
            int r1 = br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtils
            int r1 = r1 + 43
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.getDomain():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getScheme() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = r5.url
            r2 = 0
            if (r1 == 0) goto L2b
            int r3 = br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtils
            int r3 = r3 + 101
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            android.net.Uri r1 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessageCompanion(r1)
            if (r1 == 0) goto L2b
            int r3 = br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtilsCompanion
            int r3 = r3 + 67
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtils = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L27
            java.lang.String r1 = r1.getScheme()
            goto L2c
        L27:
            r1.getScheme()
            throw r2
        L2b:
            r1 = r2
        L2c:
            if (r1 != 0) goto L40
            int r1 = br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtils
            int r1 = r1 + 31
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L3c
            java.lang.String r1 = ""
            goto L40
        L3c:
            r2.hashCode()
            throw r2
        L40:
            int r3 = br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtils
            int r3 = r3 + 103
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L4c
            return r1
        L4c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest.getScheme():java.lang.String");
    }

    public final String getHost() {
        Uri uriIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        String str = null;
        if (i2 % 2 != 0) {
            str.hashCode();
            throw null;
        }
        String str2 = this.url;
        if (str2 == null || (uriIsEnabledMessageCompanion = DeeplinkExtensionsKt.IsEnabledMessageCompanion(str2)) == null) {
            int i3 = ColorUtils + 65;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 3 / 4;
            }
        } else {
            int i5 = ColorUtilsCompanion + 55;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            String host = uriIsEnabledMessageCompanion.getHost();
            if (i6 != 0) {
                int i7 = 89 / 0;
            }
            str = host;
        }
        return str == null ? "" : str;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.url;
        }
        throw null;
    }

    public String getToken() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.token;
            int i4 = 10 / 0;
        } else {
            str = this.token;
        }
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 47 / 0;
        }
        return str;
    }

    static {
        int i = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 93 / 0;
        }
    }
}
