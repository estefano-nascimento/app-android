package br.com.xpinc.mobile.facialbiometrics.network.interceptors;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.facialbiometrics.configuration.FingerPrintSessionProvider;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/network/interceptors/AuthenticationInterceptor;", "Lokhttp3/Interceptor;", "", "p0", "p1", "p2", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p3", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FingerPrintSessionProvider;", "p4", "p5", "p6", "p7", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FingerPrintSessionProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ToggleMessage", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "FlutterError", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FingerPrintSessionProvider;", "WakelockPlusApi", "ToggleMessageCompanion", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthenticationInterceptor implements Interceptor {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FingerPrintSessionProvider ColorUtils;
    private final BearerProviderSession FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String Messages_gKt;
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final String ToggleMessageCompanion;

    public AuthenticationInterceptor(String str, String str2, String str3, BearerProviderSession bearerProviderSession, FingerPrintSessionProvider fingerPrintSessionProvider, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        Intrinsics.checkNotNullParameter(fingerPrintSessionProvider, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.IsEnabledMessageCompanion = str;
        this.ColorUtilsCompanion = str2;
        this.IsEnabledMessage = str3;
        this.FlutterError = bearerProviderSession;
        this.ColorUtils = fingerPrintSessionProvider;
        this.ToggleMessageCompanion = str4;
        this.ToggleMessage = str5;
        this.Messages_gKt = str6;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Request.Builder builderAddHeader = p0.request().newBuilder().addHeader("ApiKey", this.IsEnabledMessageCompanion).addHeader("Ocp-Apim-Subscription-Key", this.ColorUtilsCompanion).addHeader("operation-type", this.IsEnabledMessage).addHeader("product-key", this.ToggleMessageCompanion);
        builderAddHeader.removeHeader(HttpHeaders.AUTHORIZATION);
        String strFlutterError = this.FlutterError.FlutterError();
        if (strFlutterError.length() > 0) {
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(strFlutterError);
            builderAddHeader.addHeader(HttpHeaders.AUTHORIZATION, sb.toString());
        }
        String strColorUtils = this.ColorUtils.ColorUtils();
        if (strColorUtils != null && strColorUtils.length() > 0) {
            builderAddHeader.addHeader("X-SessionId", strColorUtils);
            int i4 = ToggleMessageCompanion + 43;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 5;
            }
        }
        if (this.Messages_gKt.length() > 0) {
            builderAddHeader.addHeader("productAggregateId", this.Messages_gKt);
            int i6 = WakelockPlusApiCompanion + 125;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if (this.ToggleMessage.length() > 0) {
            int i8 = WakelockPlusApiCompanion + 1;
            ToggleMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                builderAddHeader.addHeader("usercode", this.ToggleMessage);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            builderAddHeader.addHeader("usercode", this.ToggleMessage);
        } else {
            String strIsEnabledMessage = this.FlutterError.IsEnabledMessage();
            if (strIsEnabledMessage != null) {
                int i9 = ToggleMessageCompanion + 1;
                WakelockPlusApiCompanion = i9 % 128;
                int i10 = i9 % 2;
                builderAddHeader.addHeader("usercode", strIsEnabledMessage);
            }
        }
        Response responseProceed = p0.proceed(builderAddHeader.build());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "");
        return responseProceed;
    }
}
