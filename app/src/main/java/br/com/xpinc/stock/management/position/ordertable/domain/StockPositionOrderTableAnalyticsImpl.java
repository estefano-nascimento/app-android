package br.com.xpinc.stock.management.position.ordertable.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.stock.commons.extensions.StringExtensionsKt;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalyticsImpl;", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "ColorUtils", "()V", "FlutterError", "", "IsEnabledMessage", "(Z)V", "", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionOrderTableAnalyticsImpl implements StockPositionOrderTableAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics IsEnabledMessageCompanion;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~((~i4) | i7);
        int i9 = (~i2) | (~(i7 | i4));
        int i10 = i4 | i2 | i7;
        int i11 = i2 + i5 + i6 + (1635157569 * i) + ((-1141649966) * i3);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i2) - 711983104) + (488484398 * i5) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i6) + (1462763520 * i) + (1566572544 * i3) + (1631846400 * i12);
        int i14 = (i2 * 1521345644) + 2088555610 + (i5 * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i6 * 1521345871) + (i * (-1382509809)) + (i3 * 37969358) + (i12 * (-671350784));
        int i15 = i13 + (i14 * i14 * (-1069809664));
        if (i15 != 1) {
            return i15 != 2 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
        }
        final StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl = (StockPositionOrderTableAnalyticsImpl) objArr[0];
        int i16 = 2 % 2;
        stockPositionOrderTableAnalyticsImpl.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i17 = 2 % 2;
                int i18 = ColorUtils + 115;
                IsEnabledMessage = i18 % 128;
                if (i18 % 2 != 0) {
                    return (AnalyticsEventBuilder) StockPositionOrderTableAnalyticsImpl.FlutterError(new Object[]{this.FlutterError, (CustomAnalyticsEventBuilder) obj}, zzqq.ColorUtilsCompanion(), 1778702839, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -1778702837, zzqq.ColorUtilsCompanion());
                }
                throw null;
            }
        });
        int i17 = IsEnabledMessageCompanion + 125;
        ColorUtils = i17 % 128;
        int i18 = i17 % 2;
        return null;
    }

    @Inject
    public StockPositionOrderTableAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessageCompanion = analytics;
        this.IsEnabledMessage = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalyticsImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = StockPositionOrderTableAnalyticsImpl.ColorUtils(this.ColorUtils, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 93;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 90 / 0;
                }
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockPositionOrderTableAnalyticsImpl.IsEnabledMessage.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - tabela ordem");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockPositionOrderTableActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", "Personalizar listagem");
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static final AnalyticsEventBuilder FlutterError(StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockPositionOrderTableAnalyticsImpl.IsEnabledMessage.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - tabela ordem");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockPositionOrderTableActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", StringExtensionsKt.ColorUtils("Personalizar listagem", "sair sem salvar"));
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final String strIsEnabledMessage;
        final StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl = (StockPositionOrderTableAnalyticsImpl) objArr[0];
        int i = 2 % 2;
        Object obj = null;
        if (((Boolean) objArr[1]).booleanValue()) {
            int i2 = ColorUtils + 95;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                StringExtensionsKt.ColorUtils("Personalizar listagem", "Sucesso");
                obj.hashCode();
                throw null;
            }
            strIsEnabledMessage = StringExtensionsKt.ColorUtils("Personalizar listagem", "Sucesso");
        } else {
            strIsEnabledMessage = StringExtensionsKt.IsEnabledMessage("Personalizar listagem", "Erro");
            int i3 = IsEnabledMessageCompanion + 15;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        stockPositionOrderTableAnalyticsImpl.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 89;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl2 = this.IsEnabledMessageCompanion;
                if (i7 != 0) {
                    return StockPositionOrderTableAnalyticsImpl.FlutterError(stockPositionOrderTableAnalyticsImpl2, strIsEnabledMessage, (CustomAnalyticsEventBuilder) obj2);
                }
                StockPositionOrderTableAnalyticsImpl.FlutterError(stockPositionOrderTableAnalyticsImpl2, strIsEnabledMessage, (CustomAnalyticsEventBuilder) obj2);
                throw null;
            }
        });
        return null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockPositionOrderTableAnalyticsImpl.IsEnabledMessage.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - tabela ordem");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockPositionOrderTableActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", str);
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = StockPositionOrderTableAnalyticsImpl.FlutterError(p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ToggleMessage(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str2);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", StringExtensionsKt.ColorUtils("Personalizar listagem", "sair sem salvar"));
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_listagem", "sair sem salvar");
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = StockPositionOrderTableAnalyticsImpl.IsEnabledMessageCompanion(p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilderIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str2);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", StringExtensionsKt.ColorUtils("Personalizar listagem", "sair sem salvar"));
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_listagem", "cancelar");
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalytics
    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = StockPositionOrderTableAnalyticsImpl.ColorUtils(p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilderColorUtils;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str2);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", "Personalizar listagem");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_listagem", "Personalizar listagem");
        int i4 = ColorUtils + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl = (StockPositionOrderTableAnalyticsImpl) objArr[0];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(stockPositionOrderTableAnalyticsImpl, customAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(stockPositionOrderTableAnalyticsImpl, customAnalyticsEventBuilder);
        int i3 = ColorUtils + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderFlutterError;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalytics
    public final void IsEnabledMessage(boolean p0) {
        FlutterError(new Object[]{this, Boolean.valueOf(p0)}, zzqq.ColorUtilsCompanion(), 1871492209, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -1871492209, zzqq.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalytics
    public final void FlutterError() {
        FlutterError(new Object[]{this}, zzqq.ColorUtilsCompanion(), 1271128948, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -1271128947, zzqq.ColorUtilsCompanion());
    }

    static {
        int i = ToggleMessageCompanion + 65;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(stockPositionOrderTableAnalyticsImpl, customAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderToggleMessage = ToggleMessage(str, customAnalyticsEventBuilder);
        int i4 = ColorUtils + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderToggleMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(str, customAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(stockPositionOrderTableAnalyticsImpl, str, customAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 91;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(str, customAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) FlutterError(new Object[]{stockPositionOrderTableAnalyticsImpl, customAnalyticsEventBuilder}, zzqq.ColorUtilsCompanion(), 1778702839, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -1778702837, zzqq.ColorUtilsCompanion());
    }
}
