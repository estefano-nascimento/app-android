package br.com.xpinc.login.tokenlegacy.core.di;

import br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig;
import br.com.xpinc.mobile.commons.environment.Environments;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/di/XpTokenClientConfigModule;", "", "", "ColorUtilsCompanion", "Z", "ColorUtils", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "FlutterError", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "", "Lokhttp3/Interceptor;", "IsEnabledMessageCompanion", "Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpTokenClientConfigModule {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;
    private final Environments FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<Interceptor> IsEnabledMessage;

    private static final Unit FlutterError(XpTokenClientConfigModule xpTokenClientConfigModule, XpTokenClientConfig xpTokenClientConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xpTokenClientConfigModule, "");
            Intrinsics.checkNotNullParameter(xpTokenClientConfig, "");
            xpTokenClientConfig.ColorUtils(xpTokenClientConfigModule.FlutterError);
            xpTokenClientConfig.ColorUtilsCompanion(xpTokenClientConfig.FlutterError());
            xpTokenClientConfig.ColorUtils(xpTokenClientConfigModule.ColorUtils);
            xpTokenClientConfig.FlutterError(xpTokenClientConfigModule.IsEnabledMessage);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(xpTokenClientConfigModule, "");
        Intrinsics.checkNotNullParameter(xpTokenClientConfig, "");
        xpTokenClientConfig.ColorUtils(xpTokenClientConfigModule.FlutterError);
        xpTokenClientConfig.ColorUtilsCompanion(xpTokenClientConfig.FlutterError());
        xpTokenClientConfig.ColorUtils(xpTokenClientConfigModule.ColorUtils);
        xpTokenClientConfig.FlutterError(xpTokenClientConfigModule.IsEnabledMessage);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(XpTokenClientConfigModule xpTokenClientConfigModule, XpTokenClientConfig xpTokenClientConfig) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(xpTokenClientConfigModule, xpTokenClientConfig);
        }
        FlutterError(xpTokenClientConfigModule, xpTokenClientConfig);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
