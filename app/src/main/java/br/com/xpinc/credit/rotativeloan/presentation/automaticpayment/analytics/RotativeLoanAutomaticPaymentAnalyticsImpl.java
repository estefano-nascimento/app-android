package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics;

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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\b\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "", "(Z)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanAutomaticPaymentAnalyticsImpl implements RotativeLoanAutomaticPaymentAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Analytics ColorUtils;

    @Inject
    public RotativeLoanAutomaticPaymentAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtils = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics.RotativeLoanAutomaticPaymentAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics.RotativeLoanAutomaticPaymentAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                if (i4 != 0) {
                    return RotativeLoanAutomaticPaymentAnalyticsImpl.IsEnabledMessage(str, this, (ScreenViewAnalyticsEventBuilder) obj);
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = RotativeLoanAutomaticPaymentAnalyticsImpl.IsEnabledMessage(str, this, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = 63 / 0;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtils(String str, RotativeLoanAutomaticPaymentAnalyticsImpl rotativeLoanAutomaticPaymentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.IsEnabledMessage(rotativeLoanAutomaticPaymentAnalyticsImpl.ColorUtils.IsEnabledMessage("credito", "investidor", "pagamento", "automatico"));
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics.RotativeLoanAutomaticPaymentAnalytics
    public final void IsEnabledMessage(final boolean p0) {
        int i = 2 % 2;
        final boolean z = !p0;
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics.RotativeLoanAutomaticPaymentAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanAutomaticPaymentAnalyticsImpl.FlutterError(this.ColorUtilsCompanion, p0, z, (SelectContentAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = RotativeLoanAutomaticPaymentAnalyticsImpl.FlutterError(this.ColorUtilsCompanion, p0, z, (SelectContentAnalyticsEventBuilder) obj);
                int i4 = ColorUtils + 103;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(RotativeLoanAutomaticPaymentAnalyticsImpl rotativeLoanAutomaticPaymentAnalyticsImpl, boolean z, boolean z2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("switch");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(rotativeLoanAutomaticPaymentAnalyticsImpl.ColorUtils.ColorUtils("credito-investidor-pagamento-automatico", "click", "alterar"));
        selectContentAnalyticsEventBuilder.IsEnabledMessage(z ^ true ? "desabilitado" : "habilitado");
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        if (z2) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 51;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = "habilitar";
        } else {
            str = "desabilitar";
        }
        return selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("action", str);
    }

    static {
        int i = ColorUtilsCompanion + 101;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(String str, RotativeLoanAutomaticPaymentAnalyticsImpl rotativeLoanAutomaticPaymentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(str, rotativeLoanAutomaticPaymentAnalyticsImpl, screenViewAnalyticsEventBuilder);
        int i4 = ColorUtils + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(RotativeLoanAutomaticPaymentAnalyticsImpl rotativeLoanAutomaticPaymentAnalyticsImpl, boolean z, boolean z2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(rotativeLoanAutomaticPaymentAnalyticsImpl, z, z2, selectContentAnalyticsEventBuilder);
        }
        IsEnabledMessage(rotativeLoanAutomaticPaymentAnalyticsImpl, z, z2, selectContentAnalyticsEventBuilder);
        throw null;
    }
}
