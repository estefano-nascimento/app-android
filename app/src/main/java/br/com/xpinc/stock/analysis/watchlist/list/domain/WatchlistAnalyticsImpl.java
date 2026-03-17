package br.com.xpinc.stock.analysis.watchlist.list.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.metrics.model.AppMetricsAnalyticsEntry;
import br.com.xpinc.mobile.commons.analytics.metrics.model.AppMetricsAnalyticsEvent;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda56;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000b\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\r\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\fJ!\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "ColorUtilsCompanion", "()V", "FlutterError", "", "", "(Ljava/lang/String;I)V", "ColorUtils", "(Ljava/lang/String;)V", "WakelockPlusApi", "IsEnabledMessage", "IsEnabledMessageCompanion", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistAnalyticsImpl implements WatchlistAnalytics {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Analytics IsEnabledMessage;
    private final RemoteConfigRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i2)) | i9;
        int i11 = (~((~i2) | i7 | i4)) | (~(i8 | i));
        int i12 = i + i4 + i6 + (531708263 * i5) + ((-608630064) * i3);
        int i13 = i12 * i12;
        int i14 = (i * (-228234701)) + 730857472 + ((-228234701) * i4) + (i9 * (-1010133554)) + (i10 * (-1010133554)) + ((-1010133554) * i11) + ((-1238368256) * i6) + ((-45088768) * i5) + ((-419430400) * i3) + ((-1471938560) * i13);
        int i15 = ((i * (-1679524527)) - 150938974) + (i4 * (-1679524527)) + (i9 * 282) + (i10 * 282) + (i11 * 282) + (i6 * (-1679524245)) + (i5 * (-166744051)) + (i3 * 2062148848) + (i13 * (-865337344));
        int i16 = i14 + (i15 * i15 * (-1617166336));
        if (i16 == 1) {
            int i17 = 2 % 2;
            ((WatchlistAnalyticsImpl) objArr[0]).IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i18 = 2 % 2;
                    int i19 = ColorUtilsCompanion + 65;
                    FlutterError = i19 % 128;
                    int i20 = i19 % 2;
                    AnalyticsEventBuilder analyticsEventBuilderColorUtils = WatchlistAnalyticsImpl.ColorUtils((CustomAnalyticsEventBuilder) obj);
                    if (i20 == 0) {
                        int i21 = 96 / 0;
                    }
                    return analyticsEventBuilderColorUtils;
                }
            });
            int i18 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i18 % 128;
            int i19 = i18 % 2;
            return null;
        }
        if (i16 == 2) {
            WatchlistAnalyticsImpl watchlistAnalyticsImpl = (WatchlistAnalyticsImpl) objArr[0];
            final String str = (String) objArr[1];
            int i20 = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            watchlistAnalyticsImpl.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda8
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i21 = 2 % 2;
                    int i22 = FlutterError + 13;
                    ColorUtilsCompanion = i22 % 128;
                    int i23 = i22 % 2;
                    AnalyticsEventBuilder analyticsEventBuilderColorUtils = WatchlistAnalyticsImpl.ColorUtils(str, (CustomAnalyticsEventBuilder) obj);
                    int i24 = FlutterError + 35;
                    ColorUtilsCompanion = i24 % 128;
                    int i25 = i24 % 2;
                    return analyticsEventBuilderColorUtils;
                }
            });
            int i21 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i21 % 128;
            int i22 = i21 % 2;
            return null;
        }
        if (i16 == 3) {
            return ColorUtils(objArr);
        }
        if (i16 != 4) {
            return i16 != 5 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }
        final WatchlistAnalyticsImpl watchlistAnalyticsImpl2 = (WatchlistAnalyticsImpl) objArr[0];
        int i23 = 2 % 2;
        watchlistAnalyticsImpl2.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i24 = 2 % 2;
                int i25 = IsEnabledMessage + 25;
                ColorUtils = i25 % 128;
                int i26 = i25 % 2;
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = WatchlistAnalyticsImpl.FlutterError(this.FlutterError, (CustomAnalyticsEventBuilder) obj);
                if (i26 != 0) {
                    int i27 = 16 / 0;
                }
                return analyticsEventBuilderFlutterError;
            }
        });
        int i24 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i24 % 128;
        int i25 = i24 % 2;
        return null;
    }

    @Inject
    public WatchlistAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.IsEnabledMessage = analytics;
        this.ColorUtilsCompanion = xpIncBrandsRepository;
        this.FlutterError = remoteConfigRepository;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String str;
        WatchlistAnalyticsImpl watchlistAnalyticsImpl = (WatchlistAnalyticsImpl) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[2]).booleanValue();
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = watchlistAnalyticsImpl.ColorUtilsCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - watchlist");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "WatchlistFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        if (zBooleanValue) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 53;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (zBooleanValue2) {
                int i5 = i2 + 113;
                ColorUtilsCompanion = i5 % 128;
                str = "Watchlist auto gerada";
                if (i5 % 2 != 0) {
                    int i6 = 43 / 0;
                }
            } else {
                str = "Carteira Automatizada";
            }
            customAnalyticsEventBuilder.IsEnabledMessageCompanion("Modal", str);
        }
        return customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Ativos", "Lista Ativos");
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsEventBuilder analyticsEventBuilderColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    analyticsEventBuilderColorUtils = WatchlistAnalyticsImpl.ColorUtils(this.FlutterError, (CustomAnalyticsEventBuilder) obj);
                    int i4 = 45 / 0;
                } else {
                    analyticsEventBuilderColorUtils = WatchlistAnalyticsImpl.ColorUtils(this.FlutterError, (CustomAnalyticsEventBuilder) obj);
                }
                int i5 = ColorUtils + 3;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(WatchlistAnalyticsImpl watchlistAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = watchlistAnalyticsImpl.ColorUtilsCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - watchlist");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "WatchlistFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Ativos", "Menu Visualizar Lista Por");
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 59 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(WatchlistAnalyticsImpl watchlistAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = watchlistAnalyticsImpl.ColorUtilsCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - watchlist");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "WatchlistFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Ativos", "Menu Editar Lista");
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void FlutterError(final String p0, final int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.VIEW_ITEM_LIST, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = WatchlistAnalyticsImpl.ColorUtilsCompanion(p0, p1, (CustomAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 27;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilderColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str = (String) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Lista Ativos");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_LIST_ID, "Bolsa_Ativos");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_LIST_NAME, str);
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_quantity", String.valueOf(iIntValue));
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                IsEnabledMessage = i3 % 128;
                CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) obj;
                if (i3 % 2 != 0) {
                    WatchlistAnalyticsImpl.IsEnabledMessageCompanion(customAnalyticsEventBuilder);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = WatchlistAnalyticsImpl.IsEnabledMessageCompanion(customAnalyticsEventBuilder);
                int i4 = IsEnabledMessageCompanion + 53;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 10 / 0;
                }
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(new Object[]{"Deletar lista"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", "Deletar lista");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Bolsa_Ativos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_lista", "Deletar lista");
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 57;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistAnalyticsImpl.IsEnabledMessage(this.ColorUtils, p0, (CustomAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = WatchlistAnalyticsImpl.IsEnabledMessage(this.ColorUtils, p0, (CustomAnalyticsEventBuilder) obj);
                int i4 = FlutterError + 95;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return analyticsEventBuilderIsEnabledMessage;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(WatchlistAnalyticsImpl watchlistAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = watchlistAnalyticsImpl.ColorUtilsCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - watchlist");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "WatchlistFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Ativos", str);
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.FlutterError.IsEnabledMessage("stocks_watchlist_connection_logs_enabled")) {
            String strColorUtils = this.ColorUtilsCompanion.ColorUtils();
            StringBuilder sb = new StringBuilder();
            sb.append(strColorUtils);
            sb.append(" - app - lg - watchlist");
            final String string = sb.toString();
            this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 107;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    String str = string;
                    CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) obj;
                    if (i6 == 0) {
                        return WatchlistAnalyticsImpl.IsEnabledMessage(str, customAnalyticsEventBuilder);
                    }
                    AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = WatchlistAnalyticsImpl.IsEnabledMessage(str, customAnalyticsEventBuilder);
                    int i7 = 29 / 0;
                    return analyticsEventBuilderIsEnabledMessage;
                }
            });
            int i4 = IsEnabledMessageCompanion + 37;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 / 3;
            }
        }
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" - connection error");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "WatchlistFragment");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = customAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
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
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Bolsa_Ativos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("refresh", str);
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static final AnalyticsEventBuilder ToggleMessageCompanion(CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(new Object[]{"Carteira Automatizada"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", "Carteira Automatizada");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Bolsa_Ativos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("fechar_modal", "Carteira Automatizada");
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = WatchlistAnalyticsImpl.FlutterError((CustomAnalyticsEventBuilder) obj);
                if (i4 != 0) {
                    int i5 = 96 / 0;
                }
                int i6 = ColorUtilsCompanion + 31;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 82 / 0;
                }
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(new Object[]{"Carteira Automatizada"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", "Carteira Automatizada");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Bolsa_Ativos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("ativar_servico", "Carteira Automatizada");
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void IsEnabledMessageCompanion(final String p0, final Throwable p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.FlutterError.IsEnabledMessage("stocks_watchlist_connection_logs_enabled")) {
            final AppMetricsAnalyticsEvent appMetricsAnalyticsEvent = new AppMetricsAnalyticsEvent(null, null, new AppMetricsAnalyticsEntry(p0, p1) { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$logConnectionMessage$event$1
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;
                private final Map<String, Object> IsEnabledMessage;

                {
                    Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("tag", "rv-watchlist"), TuplesKt.to("tag-message", p0));
                    if (p1 != null) {
                        String message = p1.getMessage();
                        if (message == null) {
                            message = p1.toString();
                            int i4 = IsEnabledMessageCompanion + 21;
                            ColorUtilsCompanion = i4 % 128;
                            if (i4 % 2 == 0) {
                                int i5 = 2 % 2;
                            }
                        }
                        mapMutableMapOf.put("mensagem_erro", message);
                        int i6 = IsEnabledMessageCompanion + 105;
                        ColorUtilsCompanion = i6 % 128;
                        if (i6 % 2 == 0) {
                            int i7 = 2 % 2;
                        }
                    }
                    this.IsEnabledMessage = mapMutableMapOf;
                }

                @Override // br.com.xpinc.mobile.commons.analytics.metrics.model.AppMetricsAnalyticsEntry
                public final Map<String, Object> getParams() {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 103;
                    int i6 = i5 % 128;
                    ColorUtilsCompanion = i6;
                    if (i5 % 2 != 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    Map<String, Object> map = this.IsEnabledMessage;
                    int i7 = i6 + 89;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return map;
                }
            }, 3, null);
            this.IsEnabledMessage.IsEnabledMessage(appMetricsAnalyticsEvent.getName(), new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl$$ExternalSyntheticLambda6
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 93;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = WatchlistAnalyticsImpl.ColorUtilsCompanion(appMetricsAnalyticsEvent, (CustomAnalyticsEventBuilder) obj);
                    int i7 = FlutterError + 73;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 26 / 0;
                    }
                    return analyticsEventBuilderColorUtilsCompanion;
                }
            });
            int i4 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static final AnalyticsEventBuilder ColorUtils(AppMetricsAnalyticsEvent appMetricsAnalyticsEvent, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appMetricsAnalyticsEvent, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.WakelockPlusApi(appMetricsAnalyticsEvent.getTaggingVersion());
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = customAnalyticsEventBuilder.ColorUtilsCompanion(appMetricsAnalyticsEvent.getMetric().getParams());
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void FlutterError(String p0) {
        ColorUtils(new Object[]{this, p0}, 1878731628, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1878731626, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void FlutterError() {
        ColorUtils(new Object[]{this}, 983007045, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -983007041, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics
    public final void IsEnabledMessage() {
        ColorUtils(new Object[]{this}, -1627877073, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1627877074, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
    }

    private static final AnalyticsEventBuilder FlutterError(WatchlistAnalyticsImpl watchlistAnalyticsImpl, boolean z, boolean z2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtils(new Object[]{watchlistAnalyticsImpl, Boolean.valueOf(z), Boolean.valueOf(z2), customAnalyticsEventBuilder}, -1683748511, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1683748511, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
    }

    private static final AnalyticsEventBuilder FlutterError(String str, int i, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtils(new Object[]{str, Integer.valueOf(i), customAnalyticsEventBuilder}, -782028431, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 782028434, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtils(new Object[]{customAnalyticsEventBuilder}, -432517338, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 432517343, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApi + 71;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(WatchlistAnalyticsImpl watchlistAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(watchlistAnalyticsImpl, str, customAnalyticsEventBuilder);
        }
        ColorUtilsCompanion(watchlistAnalyticsImpl, str, customAnalyticsEventBuilder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(WatchlistAnalyticsImpl watchlistAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(watchlistAnalyticsImpl, customAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        int i5 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderToggleMessageCompanion = ToggleMessageCompanion(customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(WatchlistAnalyticsImpl watchlistAnalyticsImpl, boolean z, boolean z2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtils(new Object[]{watchlistAnalyticsImpl, Boolean.valueOf(z), Boolean.valueOf(z2), customAnalyticsEventBuilder}, -1683748511, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1683748511, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilder;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(String str, int i, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer numValueOf = Integer.valueOf(i);
        Object[] objArr = new Object[3];
        if (i4 != 0) {
            objArr[0] = str;
            objArr[1] = numValueOf;
            objArr[2] = customAnalyticsEventBuilder;
            int iColorUtilsCompanion = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
            throw null;
        }
        objArr[0] = str;
        objArr[1] = numValueOf;
        objArr[2] = customAnalyticsEventBuilder;
        int iColorUtilsCompanion3 = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtils(objArr, -782028431, iColorUtilsCompanion3, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 782028434, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), iColorUtilsCompanion4);
        int i5 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return analyticsEventBuilder;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(WatchlistAnalyticsImpl watchlistAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(watchlistAnalyticsImpl, customAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(AppMetricsAnalyticsEvent appMetricsAnalyticsEvent, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(appMetricsAnalyticsEvent, customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtils;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(str, customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = customAnalyticsEventBuilder;
            int iColorUtilsCompanion = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
            throw null;
        }
        objArr[0] = customAnalyticsEventBuilder;
        int iColorUtilsCompanion3 = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtils(objArr, -432517338, iColorUtilsCompanion3, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 432517343, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), iColorUtilsCompanion4);
        int i3 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return analyticsEventBuilder;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(str, customAnalyticsEventBuilder);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, customAnalyticsEventBuilder);
        int i3 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }
}
