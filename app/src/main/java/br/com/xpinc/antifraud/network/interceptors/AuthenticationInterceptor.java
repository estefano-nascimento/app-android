package br.com.xpinc.antifraud.network.interceptors;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015"}, d2 = {"Lbr/com/xpinc/antifraud/network/interceptors/AuthenticationInterceptor;", "Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p0", "", "p1", "p2", "p3", "p4", "<init>", "(Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lokhttp3/Request;", "", "ColorUtilsCompanion", "(Lokhttp3/Request;Ljava/lang/String;)Z", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthenticationInterceptor implements Interceptor {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final BearerProviderSession ColorUtilsCompanion;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtils;
    private final String IsEnabledMessageCompanion;

    public AuthenticationInterceptor(BearerProviderSession bearerProviderSession, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.ColorUtilsCompanion = bearerProviderSession;
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = str2;
        this.IsEnabledMessage = str3;
        this.ColorUtils = str4;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Request request = p0.request();
        Request.Builder builderAddHeader = request.newBuilder().addHeader("Ocp-Apim-Subscription-Key", this.FlutterError).addHeader("ApiKey", this.IsEnabledMessageCompanion);
        builderAddHeader.removeHeader(HttpHeaders.AUTHORIZATION);
        String strFlutterError = this.ColorUtilsCompanion.FlutterError();
        Intrinsics.checkNotNull(request);
        if (ColorUtilsCompanion(request, strFlutterError)) {
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(strFlutterError);
            builderAddHeader.addHeader(HttpHeaders.AUTHORIZATION, sb.toString());
        }
        if (this.IsEnabledMessage.length() > 0) {
            int i2 = ToggleMessage + 5;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                builderAddHeader.addHeader("usercode", this.IsEnabledMessage);
                int i3 = 57 / 0;
            } else {
                builderAddHeader.addHeader("usercode", this.IsEnabledMessage);
            }
        } else {
            String strIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
            if (strIsEnabledMessage != null) {
                builderAddHeader.addHeader("usercode", strIsEnabledMessage);
                int i4 = ToggleMessage + 83;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        if (this.ColorUtils.length() > 0) {
            builderAddHeader.addHeader("partner", this.ColorUtils);
        }
        Response responseProceed = p0.proceed(builderAddHeader.build());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "");
        return responseProceed;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean ColorUtilsCompanion(okhttp3.Request r6, java.lang.String r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = "IsLogged"
            java.lang.String r2 = r6.header(r1)
            if (r2 == 0) goto L20
            int r3 = br.com.xpinc.antifraud.network.interceptors.AuthenticationInterceptor.ToggleMessage
            int r3 = r3 + 13
            int r4 = r3 % 128
            br.com.xpinc.antifraud.network.interceptors.AuthenticationInterceptor.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r3)
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            goto L21
        L20:
            r2 = 0
        L21:
            java.lang.String r3 = "true"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            r3 = 0
            if (r2 != 0) goto L43
            int r2 = br.com.xpinc.antifraud.network.interceptors.AuthenticationInterceptor.ToggleMessageCompanion
            int r2 = r2 + 3
            int r4 = r2 % 128
            br.com.xpinc.antifraud.network.interceptors.AuthenticationInterceptor.ToggleMessage = r4
            int r2 = r2 % r0
            java.lang.String r6 = r6.header(r1)
            if (r6 == 0) goto L43
            java.lang.String r6 = r5.IsEnabledMessage
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            int r6 = r6.length()
            if (r6 != 0) goto L4d
        L43:
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r6 = r7.length()
            if (r6 <= 0) goto L4d
            r6 = 1
            goto L4e
        L4d:
            r6 = r3
        L4e:
            int r7 = br.com.xpinc.antifraud.network.interceptors.AuthenticationInterceptor.ToggleMessageCompanion
            int r7 = r7 + 69
            int r1 = r7 % 128
            br.com.xpinc.antifraud.network.interceptors.AuthenticationInterceptor.ToggleMessage = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L5c
            r7 = 57
            int r7 = r7 / r3
        L5c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.network.interceptors.AuthenticationInterceptor.ColorUtilsCompanion(okhttp3.Request, java.lang.String):boolean");
    }
}
