package br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "FlutterError", "()V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentResumeAnalyticsImpl implements RotativeLoanPaymentResumeAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics IsEnabledMessageCompanion;

    @Inject
    public RotativeLoanPaymentResumeAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.IsEnabledMessageCompanion = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanPaymentResumeAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanPaymentResumeAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    RotativeLoanPaymentResumeAnalyticsImpl.ColorUtils(p0, (ScreenViewAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = RotativeLoanPaymentResumeAnalyticsImpl.ColorUtils(p0, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = ColorUtils + 35;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return analyticsEventBuilderColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
            screenViewAnalyticsEventBuilder.FlutterError(str);
            screenViewAnalyticsEventBuilder.IsEnabledMessage("xp - app - lg - credito - investidor - pagar contrato - resumo");
            screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
            return screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.IsEnabledMessage("xp - app - lg - credito - investidor - pagar contrato - resumo");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i3 = 67 / 0;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanPaymentResumeAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanPaymentResumeAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = RotativeLoanPaymentResumeAnalyticsImpl.IsEnabledMessageCompanion((SelectContentAnalyticsEventBuilder) obj);
                if (i4 == 0) {
                    int i5 = 58 / 0;
                }
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder FlutterError(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-pagar-contrato-resumo_click_pagar");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("pagar");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ColorUtilsCompanion + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    static {
        int i = FlutterError + 71;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(str, screenViewAnalyticsEventBuilder);
        int i4 = ColorUtils + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(selectContentAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }
}
