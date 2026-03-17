package br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.extensions.StringExtKt;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "ColorUtils", "(Ljava/lang/String;)V", "IsEnabledMessage", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsHomeAnalyticsImpl implements RotativeLoanContractsHomeAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics ColorUtils;

    @Inject
    public RotativeLoanContractsHomeAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtils = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalytics
    public final void ColorUtils(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsEventBuilder analyticsEventBuilderColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    analyticsEventBuilderColorUtils = RotativeLoanContractsHomeAnalyticsImpl.ColorUtils(p0, (ScreenViewAnalyticsEventBuilder) obj);
                    int i4 = 1 / 0;
                } else {
                    analyticsEventBuilderColorUtils = RotativeLoanContractsHomeAnalyticsImpl.ColorUtils(p0, (ScreenViewAnalyticsEventBuilder) obj);
                }
                int i5 = ColorUtils + 95;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 82 / 0;
                }
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.IsEnabledMessage("xp - app - lg - credito - investidor - contratos");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = FlutterError + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanContractsHomeAnalyticsImpl.ColorUtils(p0, (SelectContentAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = RotativeLoanContractsHomeAnalyticsImpl.ColorUtils(p0, (SelectContentAnalyticsEventBuilder) obj);
                int i4 = ColorUtils + 53;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 84 / 0;
                }
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-contratos_click_ver-detalhes");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("ver detalhes");
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        String lowerCase = StringExtKt.IsEnabledMessage(str).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("tab", lowerCase);
        int i4 = FlutterError + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalyticsImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = RotativeLoanContractsHomeAnalyticsImpl.IsEnabledMessage(p0, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = FlutterError + 83;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 3 / 0;
                }
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-contratos_click_pagar");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("pagar");
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        String lowerCase = StringExtKt.IsEnabledMessage(str).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("tab", lowerCase);
        int i4 = FlutterError + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 65;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(str, selectContentAnalyticsEventBuilder);
        int i4 = FlutterError + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(str, selectContentAnalyticsEventBuilder);
        int i4 = FlutterError + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, screenViewAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 19 / 0;
        }
        int i5 = FlutterError + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }
}
