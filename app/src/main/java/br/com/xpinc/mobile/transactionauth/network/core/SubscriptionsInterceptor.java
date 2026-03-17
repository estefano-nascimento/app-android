package br.com.xpinc.mobile.transactionauth.network.core;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/SubscriptionsInterceptor;", "Lokhttp3/Interceptor;", "", "p0", "<init>", "(Ljava/lang/String;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SubscriptionsInterceptor implements Interceptor {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public SubscriptionsInterceptor(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = str;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Request.Builder builderNewBuilder = p0.request().newBuilder();
            builderNewBuilder.header("Ocp-Apim-Subscription-Key", this.ColorUtilsCompanion);
            Response responseProceed = p0.proceed(builderNewBuilder.build());
            Intrinsics.checkNotNullExpressionValue(responseProceed, "");
            return responseProceed;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Request.Builder builderNewBuilder2 = p0.request().newBuilder();
        builderNewBuilder2.header("Ocp-Apim-Subscription-Key", this.ColorUtilsCompanion);
        Response responseProceed2 = p0.proceed(builderNewBuilder2.build());
        Intrinsics.checkNotNullExpressionValue(responseProceed2, "");
        int i3 = 76 / 0;
        return responseProceed2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/SubscriptionsInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 109;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
