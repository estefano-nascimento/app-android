package br.com.xpinc.stock.home.content.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/home/content/domain/ContentAnalyticsImpl;", "Lbr/com/xpinc/stock/home/content/domain/ContentAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "FlutterError", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContentAnalyticsImpl implements ContentAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i5;
        int i8 = (~(i7 | i4)) | i3;
        int i9 = (~(i7 | (~i4))) | (~((~i3) | i7)) | (~(i3 | i5 | i4));
        int i10 = ~(i4 | i3);
        int i11 = i3 + i5 + i + ((-813770285) * i6) + (135932771 * i2);
        int i12 = i11 * i11;
        int i13 = (526900465 * i3) + 74317824 + ((-1745228167) * i5) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i) + (1331953664 * i6) + ((-366739456) * i2) + ((-1308753920) * i12);
        int i14 = (i3 * 1149714451) + 247108311 + (i5 * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i * 1149713731) + (i6 * 1918847289) + (i2 * (-2006650391)) + (i12 * 460980224);
        return i13 + ((i14 * i14) * (-1418592256)) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    @Inject
    public ContentAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessageCompanion = analytics;
        this.IsEnabledMessage = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.home.content.domain.ContentAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.stock.home.content.domain.ContentAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 17;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = ContentAnalyticsImpl.IsEnabledMessageCompanion(p0, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 41;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilderIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        selectContentAnalyticsEventBuilder.IsEnabledMessage(str);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-widget-conteudo_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str2);
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "home_rv");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ColorUtilsCompanion + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.content.domain.ContentAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.content.domain.ContentAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = ContentAnalyticsImpl.FlutterError(this.IsEnabledMessage, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ContentAnalyticsImpl contentAnalyticsImpl = (ContentAnalyticsImpl) objArr[0];
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = (ScreenViewAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contentAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = contentAnalyticsImpl.IsEnabledMessage.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Conteudos");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("ContentFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "sucesso_widget_conteudos");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 0 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.content.domain.ContentAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.content.domain.ContentAnalyticsImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ContentAnalyticsImpl contentAnalyticsImpl = this.FlutterError;
                ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = (ScreenViewAnalyticsEventBuilder) obj;
                if (i4 == 0) {
                    return ContentAnalyticsImpl.IsEnabledMessage(contentAnalyticsImpl, screenViewAnalyticsEventBuilder);
                }
                ContentAnalyticsImpl.IsEnabledMessage(contentAnalyticsImpl, screenViewAnalyticsEventBuilder);
                throw null;
            }
        });
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(ContentAnalyticsImpl contentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contentAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = contentAnalyticsImpl.IsEnabledMessage.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Conteudos");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("ContentFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "erro_widget_conteudos");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.home.content.domain.ContentAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.content.domain.ContentAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = ContentAnalyticsImpl.ColorUtils(this.IsEnabledMessageCompanion, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = FlutterError + 21;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilderColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ContentAnalyticsImpl contentAnalyticsImpl = (ContentAnalyticsImpl) objArr[0];
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = (ScreenViewAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contentAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = contentAnalyticsImpl.IsEnabledMessage.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Conteudos");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("ContentFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "widget_conteudos_carregando");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/content/domain/ContentAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final AnalyticsEventBuilder WakelockPlusApi(ContentAnalyticsImpl contentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        Object[] objArr = {contentAnalyticsImpl, screenViewAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) ColorUtilsCompanion(PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -507116447, PigeonApiWebResourceError.ColorUtils(), 507116447, objArr, PigeonApiWebResourceError.ColorUtils());
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(ContentAnalyticsImpl contentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        Object[] objArr = {contentAnalyticsImpl, screenViewAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) ColorUtilsCompanion(PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -1043421497, PigeonApiWebResourceError.ColorUtils(), 1043421498, objArr, PigeonApiWebResourceError.ColorUtils());
    }

    static {
        int i = ToggleMessageCompanion + 55;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(str, selectContentAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        return analyticsEventBuilderFlutterError;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(ContentAnalyticsImpl contentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(contentAnalyticsImpl, screenViewAnalyticsEventBuilder);
        }
        ColorUtilsCompanion(contentAnalyticsImpl, screenViewAnalyticsEventBuilder);
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(ContentAnalyticsImpl contentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtilsCompanion(PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -507116447, iColorUtils, 507116447, new Object[]{contentAnalyticsImpl, screenViewAnalyticsEventBuilder}, PigeonApiWebResourceError.ColorUtils());
        int i4 = ColorUtils + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return analyticsEventBuilder;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(ContentAnalyticsImpl contentAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtilsCompanion(PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -1043421497, iColorUtils, 1043421498, new Object[]{contentAnalyticsImpl, screenViewAnalyticsEventBuilder}, PigeonApiWebResourceError.ColorUtils());
        int i4 = ColorUtils + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return analyticsEventBuilder;
    }
}
