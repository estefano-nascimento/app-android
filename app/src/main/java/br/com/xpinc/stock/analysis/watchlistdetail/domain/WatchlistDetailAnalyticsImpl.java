package br.com.xpinc.stock.analysis.watchlistdetail.domain;

import br.com.xp.shared.investment.model.ProductTypes;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.stock.trading.newturbotrade.domain.model.OrderAnalytics;
import br.com.xpinc.widgets.tabbar.R;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0016J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/IWatchlistDetailAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;)V", "", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/AnalyticsGraphType;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/AnalyticsGraphType;)V", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;Ljava/lang/String;)V", "()V", "(Ljava/lang/String;Ljava/lang/String;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailAnalyticsImpl implements IWatchlistDetailAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Analytics ColorUtilsCompanion;
    private final IAnalyticsCache IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i2) | i7);
        int i9 = ~(i3 | i7);
        int i10 = i8 | i9;
        int i11 = i9 | i2;
        int i12 = ~(i7 | i2);
        int i13 = i4 + i2 + i6 + (1577873432 * i5) + (977123338 * i);
        int i14 = i13 * i13;
        int i15 = (((-1026819430) * i4) - 865599488) + ((-647756440) * i2) + (i10 * 189531495) + ((-189531495) * i11) + (189531495 * i12) + ((-837287936) * i6) + ((-767557632) * i5) + (1290797056 * i) + ((-539361280) * i14);
        int i16 = (i4 * (-1177406726)) + 1326046462 + (i2 * (-1177405720)) + (i10 * 503) + (i11 * AppToAppConstants.ERROR_INVALID_CARDINPUT) + (i12 * 503) + (i6 * (-1177406223)) + (i5 * 1546282648) + (i * (-1884272278)) + (i14 * 70909952);
        int i17 = i15 + (i16 * i16 * 451280896);
        if (i17 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i17 != 2) {
            return i17 != 3 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
        }
        WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImpl = (WatchlistDetailAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        int i18 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        watchlistDetailAnalyticsImpl.ColorUtilsCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i19 = 2 % 2;
                int i20 = IsEnabledMessage + 83;
                ColorUtils = i20 % 128;
                if (i20 % 2 != 0) {
                    WatchlistDetailAnalyticsImpl.IsEnabledMessage(str, (CustomAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = WatchlistDetailAnalyticsImpl.IsEnabledMessage(str, (CustomAnalyticsEventBuilder) obj);
                int i21 = IsEnabledMessage + 77;
                ColorUtils = i21 % 128;
                int i22 = i21 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i19 = ColorUtilsCompanion + 81;
        ColorUtils = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    @Inject
    public WatchlistDetailAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository, IAnalyticsCache iAnalyticsCache) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(iAnalyticsCache, "");
        this.ColorUtilsCompanion = analytics;
        this.FlutterError = xpIncBrandsRepository;
        this.IsEnabledMessage = iAnalyticsCache;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics
    public final void IsEnabledMessageCompanion(final String p0, final String p1, final String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.ColorUtilsCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailAnalyticsImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int WakelockPlusApi = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImpl = this.ColorUtils;
                if (i4 != 0) {
                    return WatchlistDetailAnalyticsImpl.IsEnabledMessage(watchlistDetailAnalyticsImpl, p0, p1, p2, (CustomAnalyticsEventBuilder) obj);
                }
                WatchlistDetailAnalyticsImpl.IsEnabledMessage(watchlistDetailAnalyticsImpl, p0, p1, p2, (CustomAnalyticsEventBuilder) obj);
                throw null;
            }
        });
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImpl, String str, String str2, String str3, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = watchlistDetailAnalyticsImpl.FlutterError.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - detalhes ativo");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "WatchlistDetailTabFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Ativos", "Detalhes Produto");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("grafico", str2);
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("view_options", str3);
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics
    public final void ColorUtils(final AnalyticsGraphType p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsEventBuilder analyticsEventBuilderFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    analyticsEventBuilderFlutterError = WatchlistDetailAnalyticsImpl.FlutterError(p0, (CustomAnalyticsEventBuilder) obj);
                    int i4 = 96 / 0;
                } else {
                    analyticsEventBuilderFlutterError = WatchlistDetailAnalyticsImpl.FlutterError(p0, (CustomAnalyticsEventBuilder) obj);
                }
                int i5 = ColorUtils + 125;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(AnalyticsGraphType analyticsGraphType, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsGraphType, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(new Object[]{analyticsGraphType.FlutterError()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", analyticsGraphType.FlutterError());
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Menu Visualizacao Graficos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_visualizacao", analyticsGraphType.FlutterError());
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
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
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Detalhes Produto");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_tempo_grafico", str);
        int i4 = ColorUtils + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics
    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {p0, (CustomAnalyticsEventBuilder) obj};
                AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) WatchlistDetailAnalyticsImpl.ColorUtilsCompanion(R.string.IsEnabledMessage(), -999266717, R.string.IsEnabledMessage(), objArr, 999266717, R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
                int i5 = ColorUtilsCompanion + 1;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilder;
                }
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder FlutterError(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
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
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Detalhes Produto");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_range_grafico", str);
        int i4 = ColorUtilsCompanion + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics
    public final void IsEnabledMessage(final OrderAnalytics p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.IsEnabledMessage(FirebaseAnalytics.Event.VIEW_ITEM, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                OrderAnalytics orderAnalytics = p0;
                if (i4 != 0) {
                    return WatchlistDetailAnalyticsImpl.ColorUtilsCompanion(orderAnalytics, p1, (CustomAnalyticsEventBuilder) obj);
                }
                WatchlistDetailAnalyticsImpl.ColorUtilsCompanion(orderAnalytics, p1, (CustomAnalyticsEventBuilder) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtils(OrderAnalytics orderAnalytics, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderAnalytics, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, orderAnalytics.getQuoteName());
        String quoteCompany = orderAnalytics.getQuoteCompany();
        if (quoteCompany != null) {
            customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_NAME, quoteCompany);
            int i2 = ColorUtils + 37;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 % 5;
            }
        }
        String risk = orderAnalytics.getRisk();
        if (risk != null) {
            customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_risk", risk);
        }
        String variation = orderAnalytics.getVariation();
        if (variation != null) {
            customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_var", variation);
        }
        Double lastPrice = orderAnalytics.getLastPrice();
        if (lastPrice != null) {
            int i4 = ColorUtilsCompanion + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            customAnalyticsEventBuilder.ColorUtilsCompanion("item_ult", lastPrice.doubleValue());
        }
        return customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", str);
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.ColorUtilsCompanion("Bolsa");
            int i3 = 69 / 0;
        } else {
            this.IsEnabledMessage.ColorUtilsCompanion("Bolsa");
        }
        int i4 = ColorUtils + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImpl = (WatchlistDetailAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        watchlistDetailAnalyticsImpl.ColorUtilsCompanion.ColorUtilsCompanion("share_analytics", FirebaseAnalytics.Event.SHARE, new Pair<>("input_item_id", str), new Pair<>("input_item_name", str2), new Pair<>("input_item_category", ProductTypes.RENDA_VARIAVEL), new Pair<>("input_item_variant", "compartilhar_watchlist_detalhe"));
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.IsEnabledMessage, p0, (CustomAnalyticsEventBuilder) obj};
                    throw null;
                }
                Object[] objArr2 = {this.IsEnabledMessage, p0, (CustomAnalyticsEventBuilder) obj};
                AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) WatchlistDetailAnalyticsImpl.ColorUtilsCompanion(R.string.IsEnabledMessage(), -1841246182, R.string.IsEnabledMessage(), objArr2, 1841246185, R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
                int i4 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 88 / 0;
                }
                return analyticsEventBuilder;
            }
        });
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = watchlistDetailAnalyticsImpl.FlutterError.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - detalhes ativo");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "WatchlistDetailTabFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Ativos", "Menu Visualizacao Graficos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str);
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImpl = (WatchlistDetailAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(watchlistDetailAnalyticsImpl, str, customAnalyticsEventBuilder);
        int i4 = ColorUtils + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(str, customAnalyticsEventBuilder);
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics
    public final void IsEnabledMessageCompanion(String p0, String p1) {
        ColorUtilsCompanion(R.string.IsEnabledMessage(), 109746327, R.string.IsEnabledMessage(), new Object[]{this, p0, p1}, -109746326, R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics
    public final void IsEnabledMessageCompanion(String p0) {
        ColorUtilsCompanion(R.string.IsEnabledMessage(), -1395943464, R.string.IsEnabledMessage(), new Object[]{this, p0}, 1395943466, R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    static {
        int i = ToggleMessageCompanion + 107;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(AnalyticsGraphType analyticsGraphType, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(analyticsGraphType, customAnalyticsEventBuilder);
        int i4 = ColorUtils + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        Object[] objArr = {str, customAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) ColorUtilsCompanion(R.string.IsEnabledMessage(), -999266717, R.string.IsEnabledMessage(), objArr, 999266717, R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImpl, String str, String str2, String str3, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(watchlistDetailAnalyticsImpl, str, str2, str3, customAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        int i5 = ColorUtils + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return analyticsEventBuilderFlutterError;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        Object[] objArr = {watchlistDetailAnalyticsImpl, str, customAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) ColorUtilsCompanion(R.string.IsEnabledMessage(), -1841246182, R.string.IsEnabledMessage(), objArr, 1841246185, R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(OrderAnalytics orderAnalytics, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(orderAnalytics, str, customAnalyticsEventBuilder);
        }
        ColorUtils(orderAnalytics, str, customAnalyticsEventBuilder);
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(str, customAnalyticsEventBuilder);
        }
        ColorUtilsCompanion(str, customAnalyticsEventBuilder);
        throw null;
    }
}
