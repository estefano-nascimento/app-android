package br.com.xp.productoperations.success.data;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xp.shared.investment.model.ProductTypes;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/productoperations/success/data/SuccessOrderAnalytics;", "", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;)V", "Landroidx/appcompat/app/AppCompatActivity;", "", "", "p2", "p3", "", "ColorUtilsCompanion", "(Landroidx/appcompat/app/AppCompatActivity;ILjava/lang/String;Ljava/lang/String;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessOrderAnalytics {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private final IAnalyticsCache ColorUtils;
    private final Analytics FlutterError;

    @Inject
    public SuccessOrderAnalytics(Analytics analytics, IAnalyticsCache iAnalyticsCache) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(iAnalyticsCache, "");
        this.FlutterError = analytics;
        this.ColorUtils = iAnalyticsCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/success/data/SuccessOrderAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtilsCompanion(final AppCompatActivity p0, final int p1, final String p2, final String p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        final String strIsEnabledMessage = this.FlutterError.IsEnabledMessage(p2, "sucesso");
        this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xp.productoperations.success.data.SuccessOrderAnalytics$$ExternalSyntheticLambda0
            private static int WakelockPlusApi = 1;
            private static int WakelockPlusApiCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = WakelockPlusApiCompanion + 115;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$SkDzafYgsMFd3BXdNiASYrApIbE = SuccessOrderAnalytics.$r8$lambda$SkDzafYgsMFd3BXdNiASYrApIbE(strIsEnabledMessage, p0, p1, p2, p3, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = WakelockPlusApiCompanion + 53;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilder$r8$lambda$SkDzafYgsMFd3BXdNiASYrApIbE;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, AppCompatActivity appCompatActivity, int i, String str2, String str3, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(str);
        String simpleName = appCompatActivity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "");
        screenViewAnalyticsEventBuilder.FlutterError(simpleName);
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        ProductTypes.Companion companion = ProductTypes.INSTANCE;
        String lowerCase = ProductTypes.Companion.ColorUtils(Integer.valueOf(i)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion(lowerCase);
        screenViewAnalyticsEventBuilder.ToggleMessage(str2);
        String lowerCase2 = str3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("assetName", lowerCase2);
        int i5 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ToggleMessage + 113;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 71 / 0;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$SkDzafYgsMFd3BXdNiASYrApIbE(String str, AppCompatActivity appCompatActivity, int i, String str2, String str3, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, appCompatActivity, i, str2, str3, screenViewAnalyticsEventBuilder);
        if (i4 == 0) {
            int i5 = 58 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }
}
