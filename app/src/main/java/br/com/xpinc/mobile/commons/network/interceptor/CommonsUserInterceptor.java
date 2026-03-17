package br.com.xpinc.mobile.commons.network.interceptor;

import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsUserInterceptor;", "Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "FlutterError", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsUserInterceptor implements Interceptor {
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SelectedEnvironment FlutterError;

    @Inject
    public CommonsUserInterceptor(SelectedEnvironment selectedEnvironment, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.FlutterError = selectedEnvironment;
        this.IsEnabledMessage = customerCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsUserInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        int i2 = ToggleMessage + 91;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.ColorUtils(p0.request().url().toString());
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Request request = p0.request();
        if (!this.FlutterError.ColorUtils(request.url().toString())) {
            Response responseProceed = p0.proceed(request.newBuilder().build());
            Intrinsics.checkNotNullExpressionValue(responseProceed, "");
            return responseProceed;
        }
        if (this.FlutterError.IsEnabledMessageCompanion().ToggleMessage() != EnvironmentType.FlutterError) {
            Response responseProceed2 = p0.proceed(request);
            Intrinsics.checkNotNullExpressionValue(responseProceed2, "");
            return responseProceed2;
        }
        int i3 = FlutterError + 95;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Response responseProceed3 = p0.proceed(request.newBuilder().header(Constants.USER_ID, this.IsEnabledMessage.ColorUtilsCompanion()).build());
            Intrinsics.checkNotNullExpressionValue(responseProceed3, "");
            return responseProceed3;
        }
        Intrinsics.checkNotNullExpressionValue(p0.proceed(request.newBuilder().header(Constants.USER_ID, this.IsEnabledMessage.ColorUtilsCompanion()).build()), "");
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
