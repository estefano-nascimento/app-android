package br.com.xpinc.stock.home.quickaccess.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalyticsImpl;", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "ColorUtils", "()V", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessAnalyticsImpl implements QuickAccessAnalytics {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final XpIncBrandsRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = ~i;
        int i10 = (~(i7 | i8 | i9)) | (~(i5 | i6));
        int i11 = ~(i | i6);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i6);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i5 + i6 + i2 + (1349231875 * i4) + (1735201104 * i3);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i5) + 1558183936 + (237349861 * i6) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i2) + ((-1337982976) * i4) + (469762048 * i3) + (1272971264 * i16);
        int i18 = ((i5 * 236314795) - 374860141) + (i6 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i2 * 236313959) + (i4 * (-66979019)) + (i3 * (-1872492752)) + (i16 * (-417333248));
        return i17 + ((i18 * i18) * 639631360) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public QuickAccessAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.ColorUtilsCompanion = analytics;
        this.FlutterError = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalytics
    public final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalyticsImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 71;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    QuickAccessAnalyticsImpl.IsEnabledMessage(p0, (SelectContentAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = QuickAccessAnalyticsImpl.IsEnabledMessage(p0, (SelectContentAnalyticsEventBuilder) obj);
                int i4 = ColorUtils + 85;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        selectContentAnalyticsEventBuilder.IsEnabledMessage(str);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-widget-acesso-rapido_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str2);
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "home_rv");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalyticsImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = QuickAccessAnalyticsImpl.ColorUtilsCompanion(this.ColorUtils, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ToggleMessageCompanion(QuickAccessAnalyticsImpl quickAccessAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = quickAccessAnalyticsImpl.FlutterError.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Acesso Rapido");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("QuickAccessFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "sucesso_widget_acesso_rapido");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalyticsImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) QuickAccessAnalyticsImpl.IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this.ColorUtilsCompanion, (ScreenViewAnalyticsEventBuilder) obj}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1595174770, -1595174770);
                int i5 = IsEnabledMessageCompanion + 107;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilder;
                }
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        QuickAccessAnalyticsImpl quickAccessAnalyticsImpl = (QuickAccessAnalyticsImpl) objArr[0];
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = (ScreenViewAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = quickAccessAnalyticsImpl.FlutterError.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Acesso Rapido");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("QuickAccessFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "erro_widget_acesso_rapido");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    QuickAccessAnalyticsImpl.FlutterError(this.ColorUtils, (ScreenViewAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = QuickAccessAnalyticsImpl.FlutterError(this.ColorUtils, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = ColorUtilsCompanion + 91;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ColorUtils(QuickAccessAnalyticsImpl quickAccessAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = quickAccessAnalyticsImpl.FlutterError.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Acesso Rapido");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("QuickAccessFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "widget_acesso_rapido_carregando");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuickAccessAnalyticsImpl quickAccessAnalyticsImpl = (QuickAccessAnalyticsImpl) objArr[0];
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = (ScreenViewAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{quickAccessAnalyticsImpl, screenViewAnalyticsEventBuilder}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1124754326, -1124754325);
        int i4 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(QuickAccessAnalyticsImpl quickAccessAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{quickAccessAnalyticsImpl, screenViewAnalyticsEventBuilder}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1124754326, -1124754325);
    }

    static {
        int i = FlutterError + 17;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(QuickAccessAnalyticsImpl quickAccessAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{quickAccessAnalyticsImpl, screenViewAnalyticsEventBuilder}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1595174770, -1595174770);
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(str, selectContentAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(QuickAccessAnalyticsImpl quickAccessAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderToggleMessageCompanion = ToggleMessageCompanion(quickAccessAnalyticsImpl, screenViewAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(QuickAccessAnalyticsImpl quickAccessAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(quickAccessAnalyticsImpl, screenViewAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        int i5 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return analyticsEventBuilderColorUtils;
        }
        throw null;
    }
}
