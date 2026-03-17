package br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanDeactivationReasonAnalyticsImpl implements RotativeLoanDeactivationReasonAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics FlutterError;

    @Inject
    public RotativeLoanDeactivationReasonAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.FlutterError = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics.RotativeLoanDeactivationReasonAnalytics
    public final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics.RotativeLoanDeactivationReasonAnalyticsImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 119;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                if (i4 != 0) {
                    return RotativeLoanDeactivationReasonAnalyticsImpl.IsEnabledMessageCompanion(str, this, (ScreenViewAnalyticsEventBuilder) obj);
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = RotativeLoanDeactivationReasonAnalyticsImpl.IsEnabledMessageCompanion(str, this, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = 69 / 0;
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(String str, RotativeLoanDeactivationReasonAnalyticsImpl rotativeLoanDeactivationReasonAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.IsEnabledMessage(rotativeLoanDeactivationReasonAnalyticsImpl.FlutterError.IsEnabledMessage("credito", "investidor", "desativacao", "motivo"));
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderToggleMessage = screenViewAnalyticsEventBuilder.ToggleMessage("desativacao");
        int i4 = ColorUtils + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderToggleMessage;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics.RotativeLoanDeactivationReasonAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics.RotativeLoanDeactivationReasonAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanDeactivationReasonAnalyticsImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, p0, (SelectContentAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = RotativeLoanDeactivationReasonAnalyticsImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, p0, (SelectContentAnalyticsEventBuilder) obj);
                int i4 = ColorUtils + 105;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return analyticsEventBuilderColorUtilsCompanion;
                }
                throw null;
            }
        });
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder FlutterError(RotativeLoanDeactivationReasonAnalyticsImpl rotativeLoanDeactivationReasonAnalyticsImpl, String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(rotativeLoanDeactivationReasonAnalyticsImpl.FlutterError.ColorUtils("credito-investidor-desativacao-motivo", "click", "desativar"));
        String lowerCase = StringExtKt.IsEnabledMessage(str).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessage(lowerCase);
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderToggleMessage = selectContentAnalyticsEventBuilder.ToggleMessage("desativacao");
        int i4 = ColorUtils + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(RotativeLoanDeactivationReasonAnalyticsImpl rotativeLoanDeactivationReasonAnalyticsImpl, String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(rotativeLoanDeactivationReasonAnalyticsImpl, str, selectContentAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        int i5 = FlutterError + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return analyticsEventBuilderFlutterError;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(String str, RotativeLoanDeactivationReasonAnalyticsImpl rotativeLoanDeactivationReasonAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(str, rotativeLoanDeactivationReasonAnalyticsImpl, screenViewAnalyticsEventBuilder);
        int i4 = ColorUtils + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }
}
