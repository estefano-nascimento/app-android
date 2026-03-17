package br.com.xpinc.mobile.commons.analytics.v4.utils;

import com.dynatrace.android.agent.Global;
import java.text.Normalizer;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/utils/AnalyticsUtils;", "", "<init>", "()V", "", "p0", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnalyticsUtils {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final AnalyticsUtils INSTANCE = new AnalyticsUtils();
    private static int IsEnabledMessage = 1;

    private AnalyticsUtils() {
    }

    public static String IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strNormalize = Normalizer.normalize(p0, Normalizer.Form.NFD);
        Regex regex = new Regex("\\p{InCombiningDiacriticalMarks}+");
        Intrinsics.checkNotNull(strNormalize);
        String lowerCase = regex.replace(strNormalize, "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        String strTake = StringsKt.take(new Regex("\\s+").replace(new Regex("[^A-Za-z0-9 ]").replace(lowerCase, ""), Global.HYPHEN), 100);
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 68 / 0;
        }
        return strTake;
    }

    static {
        int i = IsEnabledMessage + 125;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
