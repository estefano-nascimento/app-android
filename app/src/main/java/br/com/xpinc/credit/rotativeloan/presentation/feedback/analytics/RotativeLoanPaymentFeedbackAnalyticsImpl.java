package br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics;

import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\f\"\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\r\u001a\u00020\t2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\f\"\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;", "p1", "", "ColorUtils", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;[Ljava/lang/String;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;)V", "([Ljava/lang/String;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentFeedbackAnalyticsImpl implements RotativeLoanPaymentFeedbackAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final Analytics IsEnabledMessage;

    @Inject
    public RotativeLoanPaymentFeedbackAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.IsEnabledMessage = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics.RotativeLoanPaymentFeedbackAnalytics
    public final void ColorUtils(String p0, RotativeLoanFeedbackVO.AnalyticsType p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p1 == RotativeLoanFeedbackVO.AnalyticsType.PAYMENT) {
            ColorUtilsCompanion(p0, "credito", "investidor", "pagar contrato", "resumo", "pagamento com sucesso");
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        if (p1 == RotativeLoanFeedbackVO.AnalyticsType.ACTIVATION) {
            int i6 = ColorUtils + 19;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            ColorUtilsCompanion(p0, "credito", "investidor", "ativacao", "sucesso");
        }
    }

    private final void ColorUtilsCompanion(final String p0, final String... p1) {
        int i = 2 % 2;
        this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics.RotativeLoanPaymentFeedbackAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = RotativeLoanPaymentFeedbackAnalyticsImpl.ColorUtils(p0, this, p1, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 85;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilderColorUtils;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, RotativeLoanPaymentFeedbackAnalyticsImpl rotativeLoanPaymentFeedbackAnalyticsImpl, String[] strArr, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentFeedbackAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(strArr, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.IsEnabledMessage(rotativeLoanPaymentFeedbackAnalyticsImpl.IsEnabledMessage.IsEnabledMessage((String[]) Arrays.copyOf(strArr, strArr.length)));
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics.RotativeLoanPaymentFeedbackAnalytics
    public final void IsEnabledMessageCompanion(RotativeLoanFeedbackVO.AnalyticsType p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 == RotativeLoanFeedbackVO.AnalyticsType.PAYMENT) {
            int i4 = IsEnabledMessageCompanion + 17;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                ColorUtilsCompanion("credito-investidor-pagar-contrato-finalizado", "click", "fechar");
                return;
            }
            String[] strArr = new String[3];
            strArr[1] = "credito-investidor-pagar-contrato-finalizado";
            strArr[1] = "click";
            strArr[5] = "fechar";
            ColorUtilsCompanion(strArr);
            return;
        }
        if (p0 == RotativeLoanFeedbackVO.AnalyticsType.ACTIVATION) {
            int i5 = IsEnabledMessageCompanion + 117;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                ColorUtilsCompanion("credito-investidor-ativacao-sucesso", "click", "fechar");
                return;
            }
            String[] strArr2 = new String[2];
            strArr2[0] = "credito-investidor-ativacao-sucesso";
            strArr2[0] = "click";
            strArr2[4] = "fechar";
            ColorUtilsCompanion(strArr2);
        }
    }

    private final void ColorUtilsCompanion(final String... p0) {
        int i = 2 % 2;
        this.IsEnabledMessage.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics.RotativeLoanPaymentFeedbackAnalyticsImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 93;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentFeedbackAnalyticsImpl rotativeLoanPaymentFeedbackAnalyticsImpl = this.ColorUtils;
                if (i4 == 0) {
                    return RotativeLoanPaymentFeedbackAnalyticsImpl.IsEnabledMessage(rotativeLoanPaymentFeedbackAnalyticsImpl, p0, (SelectContentAnalyticsEventBuilder) obj);
                }
                RotativeLoanPaymentFeedbackAnalyticsImpl.IsEnabledMessage(rotativeLoanPaymentFeedbackAnalyticsImpl, p0, (SelectContentAnalyticsEventBuilder) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 61 / 0;
        }
    }

    private static final AnalyticsEventBuilder FlutterError(RotativeLoanPaymentFeedbackAnalyticsImpl rotativeLoanPaymentFeedbackAnalyticsImpl, String[] strArr, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentFeedbackAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(strArr, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(rotativeLoanPaymentFeedbackAnalyticsImpl.IsEnabledMessage.ColorUtils((String[]) Arrays.copyOf(strArr, strArr.length)));
        selectContentAnalyticsEventBuilder.IsEnabledMessage("concluir");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ColorUtils + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 1;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, RotativeLoanPaymentFeedbackAnalyticsImpl rotativeLoanPaymentFeedbackAnalyticsImpl, String[] strArr, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, rotativeLoanPaymentFeedbackAnalyticsImpl, strArr, screenViewAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(RotativeLoanPaymentFeedbackAnalyticsImpl rotativeLoanPaymentFeedbackAnalyticsImpl, String[] strArr, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(rotativeLoanPaymentFeedbackAnalyticsImpl, strArr, selectContentAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }
}
