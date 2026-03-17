package br.com.xpinc.mobile.transactionauth.network.interceptor;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/interceptor/TransactionAuthenticationInterceptor;", "Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionAuthenticationInterceptor implements Interceptor {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final BearerProviderSession IsEnabledMessage;

    public TransactionAuthenticationInterceptor(BearerProviderSession bearerProviderSession) {
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        this.IsEnabledMessage = bearerProviderSession;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Request.Builder builderNewBuilder = p0.request().newBuilder();
        String strFlutterError = this.IsEnabledMessage.FlutterError();
        if (strFlutterError != null) {
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(strFlutterError);
            builderNewBuilder.header(HttpHeaders.AUTHORIZATION, sb.toString());
        }
        Response responseProceed = p0.proceed(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "");
        int i4 = ColorUtilsCompanion + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return responseProceed;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/interceptor/TransactionAuthenticationInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 69;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
