package br.com.xpinc.stock.home.investment.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/home/investment/domain/InvestmentAnalyticsImpl;", "Lbr/com/xpinc/stock/home/investment/domain/InvestmentAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "", "ColorUtils", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAnalyticsImpl implements InvestmentAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Analytics IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = i8 | i5;
        int i10 = (~(i7 | i8)) | (~(i7 | i5)) | (~i9);
        int i11 = ~i5;
        int i12 = (~(i3 | i11 | i2)) | (~(i7 | i11 | i8)) | (~(i9 | i2));
        int i13 = ~(i8 | i11 | i2);
        int i14 = i5 + i2 + i + ((-973178360) * i6) + (1542423572 * i4);
        int i15 = i14 * i14;
        int i16 = (((-1657973228) * i5) - 1073741824) + ((-187520530) * i2) + ((-735226349) * i10) + (i12 * 735226349) + (735226349 * i13) + ((-922746880) * i) + (1207959552 * i6) + ((-1275068416) * i4) + (196542464 * i15);
        int i17 = (i5 * (-490823948)) + 944362368 + (i2 * (-490821954)) + (i10 * (-997)) + (i12 * 997) + (i13 * 997) + (i * (-490822951)) + (i6 * 2145288392) + (i4 * 779328756) + (i15 * (-1138819072));
        int i18 = i16 + (i17 * i17 * 1440284672);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public InvestmentAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessage = analytics;
        this.ColorUtils = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.investment.domain.InvestmentAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    analyticsEventBuilderIsEnabledMessageCompanion = InvestmentAnalyticsImpl.IsEnabledMessageCompanion(this.ColorUtils, (ScreenViewAnalyticsEventBuilder) obj);
                    int i4 = 28 / 0;
                } else {
                    analyticsEventBuilderIsEnabledMessageCompanion = InvestmentAnalyticsImpl.IsEnabledMessageCompanion(this.ColorUtils, (ScreenViewAnalyticsEventBuilder) obj);
                }
                int i5 = FlutterError + 57;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 46 / 0;
                }
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
    }

    private static final AnalyticsEventBuilder ToggleMessageCompanion(InvestmentAnalyticsImpl investmentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = investmentAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Investir");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("InvestmentFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "sucesso_widget_investir");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(InvestmentAnalyticsImpl investmentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = investmentAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Investir");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("InvestmentFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "sem_lista_personalizada");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.investment.domain.InvestmentAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = InvestmentAnalyticsImpl.ColorUtilsCompanion(this.IsEnabledMessage, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilderColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder Messages_gKt(InvestmentAnalyticsImpl investmentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = investmentAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Investir");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("InvestmentFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "erro_widget_investir");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.investment.domain.InvestmentAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = InvestmentAnalyticsImpl.ColorUtils(this.ColorUtilsCompanion, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 87;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilderColorUtils;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder WakelockPlusApiCompanion(InvestmentAnalyticsImpl investmentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = investmentAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Investir");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("InvestmentFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "widget_investir_carregando");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.IsEnabledMessage.ToggleMessage(new Function1() { // from class: br.com.xpinc.stock.home.investment.domain.InvestmentAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 53;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
                AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) InvestmentAnalyticsImpl.IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 268236185, iIsEnabledMessageCompanion, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{(SelectContentAnalyticsEventBuilder) obj}, -268236184, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                int i5 = ColorUtilsCompanion + 19;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilder;
            }
        });
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        selectContentAnalyticsEventBuilder.IsEnabledMessage("tentar_novamente");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("app_renda-variavel-widget-investir_click_%1$s", Arrays.copyOf(new Object[]{"tentar_novamente"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str);
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "home_rv");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("erro_listar_filtros", "tentar_novamente");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics
    public final void ColorUtils(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.ToggleMessage(new Function1() { // from class: br.com.xpinc.stock.home.investment.domain.InvestmentAnalyticsImpl$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = InvestmentAnalyticsImpl.IsEnabledMessage(p0, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 111;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        selectContentAnalyticsEventBuilder.IsEnabledMessage("mostrar_todos");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_VARIANT, str);
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "Investir");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-widget-investir_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str2);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics
    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.ToggleMessage(new Function1() { // from class: br.com.xpinc.stock.home.investment.domain.InvestmentAnalyticsImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {p0, (SelectContentAnalyticsEventBuilder) obj};
                    return (AnalyticsEventBuilder) InvestmentAnalyticsImpl.IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 176781470, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, -176781470, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                }
                Object[] objArr2 = {p0, (SelectContentAnalyticsEventBuilder) obj};
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        selectContentAnalyticsEventBuilder.IsEnabledMessage("filtragem_ativos");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "home_rv");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_VARIANT, str);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-widget-investir_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str2);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.IsEnabledMessage.ToggleMessage(new Function1() { // from class: br.com.xpinc.stock.home.investment.domain.InvestmentAnalyticsImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 123;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = InvestmentAnalyticsImpl.IsEnabledMessageCompanion((SelectContentAnalyticsEventBuilder) obj);
                int i5 = FlutterError + 15;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        selectContentAnalyticsEventBuilder.IsEnabledMessage("pesquisar_ativos");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("app_renda-variavel-widget-investir_click_%1$s", Arrays.copyOf(new Object[]{"pesquisar_ativos"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str);
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Investir", "pesquisar_ativos");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/investment/domain/InvestmentAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        InvestmentAnalyticsImpl investmentAnalyticsImpl = (InvestmentAnalyticsImpl) objArr[0];
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = (ScreenViewAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(investmentAnalyticsImpl, screenViewAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(selectContentAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 83 / 0;
        }
        return analyticsEventBuilderColorUtilsCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 658176453, iIsEnabledMessageCompanion, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{str, selectContentAnalyticsEventBuilder}, -658176450, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
        int i4 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return analyticsEventBuilder;
    }

    private static final AnalyticsEventBuilder FlutterError(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        Object[] objArr = {str, selectContentAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 658176453, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, -658176450, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessageCompanion + 119;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        Object[] objArr = {str, selectContentAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 176781470, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, -176781470, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(str, selectContentAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(InvestmentAnalyticsImpl investmentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApiCompanion = WakelockPlusApiCompanion(investmentAnalyticsImpl, screenViewAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
        return analyticsEventBuilderWakelockPlusApiCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(InvestmentAnalyticsImpl investmentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        Object[] objArr = {investmentAnalyticsImpl, screenViewAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1432773373, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, 1432773375, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(InvestmentAnalyticsImpl investmentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderToggleMessageCompanion = ToggleMessageCompanion(investmentAnalyticsImpl, screenViewAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return analyticsEventBuilderToggleMessageCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        Object[] objArr = {selectContentAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 268236185, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, -268236184, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(InvestmentAnalyticsImpl investmentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderMessages_gKt = Messages_gKt(investmentAnalyticsImpl, screenViewAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        int i5 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return analyticsEventBuilderMessages_gKt;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(selectContentAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
