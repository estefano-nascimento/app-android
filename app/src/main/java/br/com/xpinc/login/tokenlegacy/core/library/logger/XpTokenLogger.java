package br.com.xpinc.login.tokenlegacy.core.library.logger;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0005J-\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u0011¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogger;", "", "<init>", "()V", "log", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;", "isDebugMode", "", "isDebug", "", "logger", "logEvent", FirebaseAnalytics.Param.LEVEL, "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogLevel;", "message", "", Constants.EXCEPTION, "Lkotlin/Exception;", "Ljava/lang/Exception;", "(Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogLevel;Ljava/lang/String;Ljava/lang/Exception;)V", "token-legacy_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpTokenLogger {
    private static TokenLogger ColorUtils = null;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    public static final XpTokenLogger IsEnabledMessageCompanion = new XpTokenLogger();
    private static int WakelockPlusApiCompanion = 1;

    private XpTokenLogger() {
    }

    public static /* synthetic */ void IsEnabledMessage(XpTokenLogLevel xpTokenLogLevel, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtilsCompanion(xpTokenLogLevel, str, null);
        int i4 = WakelockPlusApiCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static void ColorUtilsCompanion(XpTokenLogLevel xpTokenLogLevel, String str, Exception exc) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpTokenLogLevel, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (ColorUtils != null) {
            String strIsEnabledMessage = xpTokenLogLevel.IsEnabledMessage();
            StringBuilder sb = new StringBuilder("XpToken[");
            sb.append(strIsEnabledMessage);
            sb.append("]");
            String string = sb.toString();
            TokenLogger tokenLogger = ColorUtils;
            if (tokenLogger == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                tokenLogger = null;
            }
            xpTokenLogLevel.ColorUtilsCompanion(string, str, null, tokenLogger);
        }
        int i4 = ColorUtilsCompanion + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = FlutterError + 29;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
