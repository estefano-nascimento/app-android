package br.com.xpinc.login.tokenlegacy.core.library.retrofit.interceptor;

import br.com.xpinc.login.tokenlegacy.core.domain.XpClientAuthorizationCache;
import br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/retrofit/interceptor/AuthorizationInterceptor;", "Lokhttp3/Interceptor;", "Lokhttp3/Interceptor$Chain;", "p0", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;", "FlutterError", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;", "IsEnabledMessage", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpClientAuthorizationCache;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpClientAuthorizationCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthorizationInterceptor implements Interceptor {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpTokenClientConfig IsEnabledMessage;
    private final XpClientAuthorizationCache IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/retrofit/interceptor/AuthorizationInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Request.Builder builderNewBuilder = p0.request().newBuilder();
        String strColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        StringBuilder sb = new StringBuilder("Bearer ");
        sb.append(strColorUtilsCompanion);
        builderNewBuilder.header(HttpHeaders.AUTHORIZATION, sb.toString());
        builderNewBuilder.header("Ocp-Apim-Subscription-Key", this.IsEnabledMessage.FlutterError());
        Response responseProceed = p0.proceed(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "");
        int i2 = IsEnabledMessage + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
        return responseProceed;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 81;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
