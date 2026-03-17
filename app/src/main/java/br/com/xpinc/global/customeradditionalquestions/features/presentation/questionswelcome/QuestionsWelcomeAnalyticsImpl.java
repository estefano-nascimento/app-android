package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeAnalyticsImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "IsEnabledMessage", "()V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "FlutterError", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsWelcomeAnalyticsImpl implements QuestionsWelcomeAnalytics {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Analytics FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CustomerCache ColorUtilsCompanion;

    @Inject
    public QuestionsWelcomeAnalyticsImpl(Analytics analytics, IReporter iReporter, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.FlutterError = analytics;
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtilsCompanion = customerCache;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome.QuestionsWelcomeAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome.QuestionsWelcomeAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = QuestionsWelcomeAnalyticsImpl.IsEnabledMessage(this.IsEnabledMessage, (ScreenViewAnalyticsEventBuilder) obj);
                if (i4 == 0) {
                    int i5 = 47 / 0;
                }
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(QuestionsWelcomeAnalyticsImpl questionsWelcomeAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        Integer numValueOf;
        String str = "";
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(questionsWelcomeAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(questionsWelcomeAnalyticsImpl.FlutterError.IsEnabledMessage("tarefodromo - perguntas adicionais"));
        String simpleName = Reflection.getOrCreateKotlinClass(QuestionsWelcomeFragment.class).getSimpleName();
        if (simpleName == null) {
            int i4 = FlutterError + 69;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str = simpleName;
        }
        screenViewAnalyticsEventBuilder.FlutterError(str);
        Customer customerColorUtils = questionsWelcomeAnalyticsImpl.ColorUtilsCompanion.ColorUtils();
        if (customerColorUtils != null) {
            int i6 = FlutterError + 103;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            numValueOf = Integer.valueOf(customerColorUtils.getType());
        } else {
            int i8 = ColorUtilsCompanion + 115;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            numValueOf = null;
        }
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("tipo_fluxo_cliente", String.valueOf(numValueOf));
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("numero_conta_cliente", questionsWelcomeAnalyticsImpl.ColorUtilsCompanion.ColorUtilsCompanion());
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("attribution_flow", "onboarding");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i10 = FlutterError + 69;
        ColorUtilsCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 21 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome.QuestionsWelcomeAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.FlutterError.ToggleMessage(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome.QuestionsWelcomeAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = QuestionsWelcomeAnalyticsImpl.ColorUtilsCompanion((SelectContentAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessage + 95;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder FlutterError(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_tarefodromo-perguntas adicionais_click_continuar");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("continuar");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("attribution_flow", "onboarding");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = FlutterError + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessage + 47;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            int i2 = 25 / 0;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(selectContentAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(QuestionsWelcomeAnalyticsImpl questionsWelcomeAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(questionsWelcomeAnalyticsImpl, screenViewAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }
}
