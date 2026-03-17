package br.com.xpinc.stock.analysis.watchlist.create.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "FlutterError", "()V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreateWatchlistAnalyticsImpl implements CreateWatchlistAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Analytics FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtils;

    @Inject
    public CreateWatchlistAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.FlutterError = analytics;
        this.ColorUtils = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalyticsImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = CreateWatchlistAnalyticsImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (CustomAnalyticsEventBuilder) obj);
                int i5 = FlutterError + 63;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilderIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(CreateWatchlistAnalyticsImpl createWatchlistAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(createWatchlistAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = createWatchlistAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - criar watchlist");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "CreateWatchlistActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Ativos", "Criar nova lista");
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalytics
    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) obj;
                if (i4 == 0) {
                    return CreateWatchlistAnalyticsImpl.IsEnabledMessage(str, customAnalyticsEventBuilder);
                }
                CreateWatchlistAnalyticsImpl.IsEnabledMessage(str, customAnalyticsEventBuilder);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder FlutterError(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-criar-lista_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str2);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Bolsa_Ativos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_lista", "Criar lista");
        int i4 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalytics
    public final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsEventBuilder analyticsEventBuilderColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 37;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    analyticsEventBuilderColorUtils = CreateWatchlistAnalyticsImpl.ColorUtils(p0, (CustomAnalyticsEventBuilder) obj);
                    int i4 = 91 / 0;
                } else {
                    analyticsEventBuilderColorUtils = CreateWatchlistAnalyticsImpl.ColorUtils(p0, (CustomAnalyticsEventBuilder) obj);
                }
                int i5 = IsEnabledMessageCompanion + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 82 / 0;
        }
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-criar-lista_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str2);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Buscar_Ativos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_lista", "Incluir ativos");
        int i4 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 69;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            int i2 = 41 / 0;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(CreateWatchlistAnalyticsImpl createWatchlistAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(createWatchlistAnalyticsImpl, customAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(str, customAnalyticsEventBuilder);
        }
        ColorUtilsCompanion(str, customAnalyticsEventBuilder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(str, customAnalyticsEventBuilder);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(str, customAnalyticsEventBuilder);
        int i3 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderFlutterError;
    }
}
