package br.com.xpinc.stock.home.automatedwallet.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalyticsImpl;", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "()V", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutomatedWalletAnalyticsImpl implements AutomatedWalletAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final XpIncBrandsRepository ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Analytics IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = ~((~i3) | i7 | i6);
        int i9 = ~i6;
        int i10 = (~(i7 | i3)) | (~(i7 | i9)) | (~(i9 | i3));
        int i11 = (~(i9 | i5)) | i3;
        int i12 = i5 + i3 + i4 + ((-946781377) * i) + ((-59450693) * i2);
        int i13 = i12 * i12;
        int i14 = (((-143250568) * i5) - 346488832) + (357422218 * i3) + (i8 * (-1897147255)) + ((-1897147255) * i10) + (1897147255 * i11) + ((-2040397824) * i4) + ((-1205993472) * i) + ((-1651113984) * i2) + ((-884408320) * i13);
        int i15 = ((i5 * 358501064) - 1042343473) + (i3 * 358500518) + (i8 * (-273)) + (i10 * (-273)) + (i11 * 273) + (i4 * 358500791) + (i * (-249165559)) + (i2 * 1905372845) + (i13 * 573505536);
        return i14 + ((i15 * i15) * (-553189376)) != 1 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public AutomatedWalletAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessage = analytics;
        this.ColorUtils = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.ToggleMessage(new Function1() { // from class: br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalyticsImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {p0, (SelectContentAnalyticsEventBuilder) obj};
                AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) AutomatedWalletAnalyticsImpl.FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1565473633, ErrorTypeConstructor.ColorUtils(), -1565473632, ErrorTypeConstructor.ColorUtils(), objArr);
                int i5 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilder;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtils(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        selectContentAnalyticsEventBuilder.IsEnabledMessage(str);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-carteira-automatizada_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str2);
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "carteira_automatizada");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = AutomatedWalletAnalyticsImpl.ColorUtilsCompanion(this.IsEnabledMessage, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 101;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder WakelockPlusApiCompanion(AutomatedWalletAnalyticsImpl automatedWalletAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(automatedWalletAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = automatedWalletAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Carteiras Automatizadas");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("AutomatedWalletFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "sucesso_widget_carteiras_automatizadas");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 85 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalyticsImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessage, (ScreenViewAnalyticsEventBuilder) obj};
                AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) AutomatedWalletAnalyticsImpl.FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 626927804, ErrorTypeConstructor.ColorUtils(), -626927804, ErrorTypeConstructor.ColorUtils(), objArr);
                int i5 = FlutterError + 79;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilder;
            }
        });
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 70 / 0;
        }
    }

    private static final AnalyticsEventBuilder FlutterError(AutomatedWalletAnalyticsImpl automatedWalletAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(automatedWalletAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = automatedWalletAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Carteiras Automatizadas");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("AutomatedWalletFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "erro_widget_carteiras_automatizadas");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalyticsImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    AutomatedWalletAnalyticsImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (ScreenViewAnalyticsEventBuilder) obj);
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = AutomatedWalletAnalyticsImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = FlutterError + 67;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return analyticsEventBuilderIsEnabledMessageCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(AutomatedWalletAnalyticsImpl automatedWalletAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(automatedWalletAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strColorUtils = automatedWalletAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - home_rv - widget Carteiras Automatizadas");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.FlutterError("AutomatedWalletFragment");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("home_rv", "widget_carteiras_automatizadas_carregando");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(str, selectContentAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AutomatedWalletAnalyticsImpl automatedWalletAnalyticsImpl = (AutomatedWalletAnalyticsImpl) objArr[0];
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = (ScreenViewAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(automatedWalletAnalyticsImpl, screenViewAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        int i5 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return analyticsEventBuilderFlutterError;
        }
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanion + 103;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        Object[] objArr = {str, selectContentAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1565473633, ErrorTypeConstructor.ColorUtils(), -1565473632, ErrorTypeConstructor.ColorUtils(), objArr);
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(AutomatedWalletAnalyticsImpl automatedWalletAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(automatedWalletAnalyticsImpl, screenViewAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(AutomatedWalletAnalyticsImpl automatedWalletAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApiCompanion = WakelockPlusApiCompanion(automatedWalletAnalyticsImpl, screenViewAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        int i5 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return analyticsEventBuilderWakelockPlusApiCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(AutomatedWalletAnalyticsImpl automatedWalletAnalyticsImpl, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        Object[] objArr = {automatedWalletAnalyticsImpl, screenViewAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 626927804, ErrorTypeConstructor.ColorUtils(), -626927804, ErrorTypeConstructor.ColorUtils(), objArr);
    }
}
