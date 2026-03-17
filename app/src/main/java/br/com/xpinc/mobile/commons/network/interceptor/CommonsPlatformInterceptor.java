package br.com.xpinc.mobile.commons.network.interceptor;

import android.content.SharedPreferences;
import br.com.xpinc.platform.PlatformProvider;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsPlatformInterceptor;", "Lokhttp3/Interceptor;", "Lbr/com/xpinc/platform/PlatformProvider;", "p0", "Landroid/content/SharedPreferences;", "p1", "<init>", "(Lbr/com/xpinc/platform/PlatformProvider;Landroid/content/SharedPreferences;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "ColorUtils", "Lbr/com/xpinc/platform/PlatformProvider;", "ColorUtilsCompanion", "Landroid/content/SharedPreferences;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsPlatformInterceptor implements Interceptor {
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PlatformProvider ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SharedPreferences ColorUtils;

    @Inject
    public CommonsPlatformInterceptor(PlatformProvider platformProvider, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(platformProvider, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.ColorUtilsCompanion = platformProvider;
        this.ColorUtils = sharedPreferences;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsPlatformInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        int i2 = FlutterError + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Request.Builder builderHeader = p0.request().newBuilder().header("X-AppVersion", this.ColorUtilsCompanion.getAppVersion()).header("X-Platform", this.ColorUtilsCompanion.getPlatform()).header("X-DeviceName", this.ColorUtilsCompanion.getDeviceName()).header("X-OsVersion", this.ColorUtilsCompanion.getOSVersion()).header("X-SessionId", this.ColorUtilsCompanion.getSessionId()).header(HttpHeaders.USER_AGENT, this.ColorUtilsCompanion.getUserAgent()).header("Branch", this.ColorUtilsCompanion.getBranch()).header("Partner", this.ColorUtilsCompanion.getPartner());
        String string = this.ColorUtils.getString("cached_sync_id", null);
        if (string != null) {
            builderHeader.header("X-SyncId", string);
        }
        String string2 = this.ColorUtils.getString("x_region", null);
        if (string2 != null) {
            builderHeader.header("X-Region", string2);
        }
        Response responseProceed = p0.proceed(builderHeader.build());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "");
        int i4 = ToggleMessage + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return responseProceed;
    }

    static {
        int i = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
