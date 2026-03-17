package br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.extensions.StringExtKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "FlutterError", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentPartialAnalyticsImpl implements RotativeLoanPaymentPartialAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics FlutterError;

    @Inject
    public RotativeLoanPaymentPartialAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.FlutterError = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics.RotativeLoanPaymentPartialAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics.RotativeLoanPaymentPartialAnalyticsImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = RotativeLoanPaymentPartialAnalyticsImpl.IsEnabledMessageCompanion(p0, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessage + 113;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 38 / 0;
                }
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 32 / 0;
        }
    }

    private static final AnalyticsEventBuilder FlutterError(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.IsEnabledMessage("xp - app - lg - credito - investidor - pagar contrato - parcial");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ColorUtilsCompanion + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics.RotativeLoanPaymentPartialAnalytics
    public final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics.RotativeLoanPaymentPartialAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) obj;
                if (i4 == 0) {
                    return RotativeLoanPaymentPartialAnalyticsImpl.ColorUtilsCompanion(str, selectContentAnalyticsEventBuilder);
                }
                RotativeLoanPaymentPartialAnalyticsImpl.ColorUtilsCompanion(str, selectContentAnalyticsEventBuilder);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-pagar-contrato-parcial_click_continuar");
        selectContentAnalyticsEventBuilder.IsEnabledMessage(StringExtKt.IsEnabledMessage(str));
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ColorUtils + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 41;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(str, screenViewAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(str, selectContentAnalyticsEventBuilder);
        }
        IsEnabledMessage(str, selectContentAnalyticsEventBuilder);
        throw null;
    }
}
