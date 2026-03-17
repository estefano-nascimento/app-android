package br.com.xp.productoperations.success.deflector.presentation;

import br.com.xp.shared.investment.model.ProductTypes;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.utils.AnalyticsUtils;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\n\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalyticsImpl;", "Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "IsEnabledMessage", "", "p1", "ColorUtilsCompanion", "(ILjava/lang/String;)V", "(I)Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessDeflectorAnalyticsImpl implements SuccessDeflectorAnalytics {
    private static final String ColorUtils;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Analytics ColorUtils;

    @Inject
    public SuccessDeflectorAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtils = analytics;
    }

    @Override // br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorAnalytics
    public final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final String strIsEnabledMessage = this.ColorUtils.IsEnabledMessage("resgate fundos", "sucesso");
        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorAnalyticsImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    SuccessDeflectorAnalyticsImpl.$r8$lambda$RcLlF7M9n6HODBl8RqT9a3aidZc(strIsEnabledMessage, p0, (ScreenViewAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$RcLlF7M9n6HODBl8RqT9a3aidZc = SuccessDeflectorAnalyticsImpl.$r8$lambda$RcLlF7M9n6HODBl8RqT9a3aidZc(strIsEnabledMessage, p0, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = IsEnabledMessage + 125;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return analyticsEventBuilder$r8$lambda$RcLlF7M9n6HODBl8RqT9a3aidZc;
                }
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ColorUtils(String str, String str2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(str);
        Intrinsics.checkNotNullExpressionValue("SuccessDeflectorActivity", "");
        screenViewAnalyticsEventBuilder.FlutterError("SuccessDeflectorActivity");
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion(ColorUtils);
        screenViewAnalyticsEventBuilder.ToggleMessage("resgate fundos - sucesso");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("ab_test_fundos", str2);
        int i4 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.IsEnabledMessage("ab_test_fundos_1", new Function1() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$sVUM0naWwqKiblh8w3CqFmN3R2I = SuccessDeflectorAnalyticsImpl.$r8$lambda$sVUM0naWwqKiblh8w3CqFmN3R2I(p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 59;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilder$r8$lambda$sVUM0naWwqKiblh8w3CqFmN3R2I;
            }
        });
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
            customAnalyticsEventBuilder.IsEnabledMessageCompanion("is ab test", str);
            customAnalyticsEventBuilder.WakelockPlusApi("v2");
            return customAnalyticsEventBuilder.ToggleMessage("resgate fundos - sucesso");
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("is ab test", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.ToggleMessage("resgate fundos - sucesso");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorAnalytics
    public final void ColorUtilsCompanion(final int p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Analytics analytics = this.ColorUtils;
        AnalyticsUtils analyticsUtils = AnalyticsUtils.INSTANCE;
        final String strColorUtils = analytics.ColorUtils("resgate", "click", AnalyticsUtils.IsEnabledMessage(p1));
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorAnalyticsImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessageCompanion = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$sPJKRYvOWjv_8JqnQfs0T7rv9oc = SuccessDeflectorAnalyticsImpl.$r8$lambda$sPJKRYvOWjv_8JqnQfs0T7rv9oc(strColorUtils, p1, this, p0, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 17;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilder$r8$lambda$sPJKRYvOWjv_8JqnQfs0T7rv9oc;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, String str2, SuccessDeflectorAnalyticsImpl successDeflectorAnalyticsImpl, int i, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(successDeflectorAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion);
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str);
        selectContentAnalyticsEventBuilder.IsEnabledMessage(str2);
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        selectContentAnalyticsEventBuilder.ToggleMessage("resgate fundos - sucesso");
        selectContentAnalyticsEventBuilder.WakelockPlusApiCompanion(ColorUtils);
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("ab_test_fundos_1", IsEnabledMessage(i));
        int i5 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static String IsEnabledMessage(int p0) {
        int i = 2 % 2;
        StringBuilder sb = new StringBuilder("card_");
        sb.append(p0);
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalyticsImpl$Companion;", "", "<init>", "()V", "", "ColorUtils", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        String lowerCase = ProductTypes.FUNDOS_DE_INVESTIMENTO.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        ColorUtils = lowerCase;
        int i = ToggleMessageCompanion + 69;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$sVUM0naWwqKiblh8w3CqFmN3R2I(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(str, customAnalyticsEventBuilder);
        }
        IsEnabledMessageCompanion(str, customAnalyticsEventBuilder);
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$sPJKRYvOWjv_8JqnQfs0T7rv9oc(String str, String str2, SuccessDeflectorAnalyticsImpl successDeflectorAnalyticsImpl, int i, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return IsEnabledMessageCompanion(str, str2, successDeflectorAnalyticsImpl, i, selectContentAnalyticsEventBuilder);
        }
        IsEnabledMessageCompanion(str, str2, successDeflectorAnalyticsImpl, i, selectContentAnalyticsEventBuilder);
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$RcLlF7M9n6HODBl8RqT9a3aidZc(String str, String str2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(str, str2, screenViewAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderColorUtils;
        }
        throw null;
    }
}
