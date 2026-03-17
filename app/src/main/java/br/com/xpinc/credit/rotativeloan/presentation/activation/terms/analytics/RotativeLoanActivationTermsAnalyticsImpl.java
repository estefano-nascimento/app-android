package br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "ColorUtils", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationTermsAnalyticsImpl implements RotativeLoanActivationTermsAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Analytics ColorUtilsCompanion;

    @Inject
    public RotativeLoanActivationTermsAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtilsCompanion = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics.RotativeLoanActivationTermsAnalytics
    public final void ColorUtils(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics.RotativeLoanActivationTermsAnalyticsImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanActivationTermsAnalyticsImpl.IsEnabledMessageCompanion(p0, this, (ScreenViewAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = RotativeLoanActivationTermsAnalyticsImpl.IsEnabledMessageCompanion(p0, this, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = FlutterError + 45;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 16 / 0;
        }
    }

    private static final AnalyticsEventBuilder ColorUtils(String str, RotativeLoanActivationTermsAnalyticsImpl rotativeLoanActivationTermsAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.IsEnabledMessage(rotativeLoanActivationTermsAnalyticsImpl.ColorUtilsCompanion.IsEnabledMessage("credito", "investidor", "ativacao", "termo"));
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics.RotativeLoanActivationTermsAnalytics
    public final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics.RotativeLoanActivationTermsAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = RotativeLoanActivationTermsAnalyticsImpl.ColorUtils(this.ColorUtilsCompanion, p0, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 103;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(RotativeLoanActivationTermsAnalyticsImpl rotativeLoanActivationTermsAnalyticsImpl, String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(rotativeLoanActivationTermsAnalyticsImpl.ColorUtilsCompanion.ColorUtils("credito-investidor-ativacao-termo", "click", "aceitar"));
        String lowerCase = StringExtKt.IsEnabledMessage(str).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessage(lowerCase);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 47;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(String str, RotativeLoanActivationTermsAnalyticsImpl rotativeLoanActivationTermsAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(str, rotativeLoanActivationTermsAnalyticsImpl, screenViewAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
        return analyticsEventBuilderColorUtils;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(RotativeLoanActivationTermsAnalyticsImpl rotativeLoanActivationTermsAnalyticsImpl, String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(rotativeLoanActivationTermsAnalyticsImpl, str, selectContentAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }
}
