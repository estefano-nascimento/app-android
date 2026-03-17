package br.com.xpinc.mobile.commons.session.network.interceptor;

import android.os.Build;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/network/interceptor/CommonsPlatformInterceptor;", "Lokhttp3/Interceptor;", "", "p0", "p1", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p2", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p3", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p4", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "Ljava/lang/String;", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "FlutterError", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "ColorUtilsCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsPlatformInterceptor implements Interceptor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SelectedFlavor ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final UserSessionManager FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    @Inject
    public CommonsPlatformInterceptor(String str, String str2, UserSessionManager userSessionManager, SelectedFlavor selectedFlavor, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.ColorUtils = str;
        this.IsEnabledMessage = str2;
        this.FlutterError = userSessionManager;
        this.ColorUtilsCompanion = selectedFlavor;
        this.IsEnabledMessageCompanion = xpIncBrandsRepository;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/network/interceptor/CommonsPlatformInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        Request.Builder builderHeader = p0.request().newBuilder().header("X-AppVersion", this.ColorUtils).header("X-Platform", EventMetricsAggregator.OS_NAME).header("X-DeviceName", Build.MODEL);
        String str = Build.VERSION.RELEASE;
        int i2 = Build.VERSION.SDK_INT;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" (");
        sb.append(i2);
        sb.append(")");
        Response responseProceed = p0.proceed(builderHeader.header("X-OsVersion", sb.toString()).header("X-SessionId", this.FlutterError.ColorUtilsCompanion()).header("fingerprintSessionId", this.FlutterError.ColorUtilsCompanion()).header(HttpHeaders.USER_AGENT, this.IsEnabledMessage).header("Branch", IsEnabledMessageCompanion()).build());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "");
        int i3 = WakelockPlusApi + 39;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return responseProceed;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion()) {
            int i2 = WakelockPlusApi + 45;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return "Rico";
        }
        if (this.IsEnabledMessageCompanion.ColorUtilsCompanion()) {
            return "CLEAR";
        }
        if (this.ColorUtilsCompanion.IsEnabledMessage() != Flavor.FlutterError) {
            return "XP";
        }
        int i4 = ToggleMessage + 121;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return "HUB";
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = Messages_gKt + 81;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
