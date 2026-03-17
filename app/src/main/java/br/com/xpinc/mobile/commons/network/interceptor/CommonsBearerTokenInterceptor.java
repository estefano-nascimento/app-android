package br.com.xpinc.mobile.commons.network.interceptor;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsBearerTokenInterceptor;", "Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "FlutterError", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsBearerTokenInterceptor implements Interceptor {
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SelectedEnvironment FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final BearerProviderSession ColorUtils;

    @Inject
    public CommonsBearerTokenInterceptor(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession) {
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        this.FlutterError = selectedEnvironment;
        this.ColorUtils = bearerProviderSession;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsBearerTokenInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.ColorUtils(p0.request().url().toString());
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Request request = p0.request();
        if (!this.FlutterError.ColorUtils(request.url().toString())) {
            Response responseProceed = p0.proceed(request.newBuilder().build());
            Intrinsics.checkNotNullExpressionValue(responseProceed, "");
            int i3 = IsEnabledMessage + 17;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            return responseProceed;
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        if (this.ColorUtils.FlutterError().length() > 0) {
            String strFlutterError = this.ColorUtils.FlutterError();
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(strFlutterError);
            builderNewBuilder.header(HttpHeaders.AUTHORIZATION, sb.toString());
        }
        Response responseProceed2 = p0.proceed(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(responseProceed2, "");
        return responseProceed2;
    }

    static {
        int i = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
