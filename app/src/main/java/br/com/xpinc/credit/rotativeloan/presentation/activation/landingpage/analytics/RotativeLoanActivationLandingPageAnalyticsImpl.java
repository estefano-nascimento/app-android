package br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics;

import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.extensions.StringExtKt;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessage", "()V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationLandingPageAnalyticsImpl implements RotativeLoanActivationLandingPageAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i);
        int i11 = i9 | i10 | (~(i8 | i));
        int i12 = i10 | i2;
        int i13 = ~i;
        int i14 = (~(i2 | i13 | i3)) | (~(i7 | i13 | i8)) | (~(i8 | i3 | i));
        int i15 = i3 + i + i5 + ((-1329026341) * i4) + ((-1277752516) * i6);
        int i16 = i15 * i15;
        int i17 = ((1212708917 * i3) - 1912602624) + ((-659060787) * i) + ((-1871769704) * i11) + (i12 * 935884852) + (935884852 * i14) + (276824064 * i5) + (494927872 * i4) + (1577058304 * i6) + ((-1783103488) * i16);
        int i18 = (i3 * 595972471) + 129777640 + (i * 595971967) + (i11 * (-504)) + (i12 * 252) + (i14 * 252) + (i5 * 595972219) + (i4 * (-1341978823)) + (i6 * 731850196) + (i16 * 1869086720);
        return i17 + ((i18 * i18) * (-846725120)) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public RotativeLoanActivationLandingPageAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessageCompanion = analytics;
        this.FlutterError = xpIncBrandsRepository;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanActivationLandingPageAnalyticsImpl rotativeLoanActivationLandingPageAnalyticsImpl = (RotativeLoanActivationLandingPageAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String lowerCase = rotativeLoanActivationLandingPageAnalyticsImpl.FlutterError.ColorUtils().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        rotativeLoanActivationLandingPageAnalyticsImpl.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanActivationLandingPageAnalyticsImpl.ColorUtilsCompanion(str, lowerCase, (ScreenViewAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = RotativeLoanActivationLandingPageAnalyticsImpl.ColorUtilsCompanion(str, lowerCase, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, String str2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" - app - lg - credito - investidor - landing page");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(sb.toString());
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalytics
    public final void FlutterError(final String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanActivationLandingPageAnalyticsImpl.IsEnabledMessage(p0, p1, (SelectContentAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = RotativeLoanActivationLandingPageAnalyticsImpl.IsEnabledMessage(p0, p1, (SelectContentAnalyticsEventBuilder) obj);
                int i4 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtils(String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(StringExtKt.IsEnabledMessage(str));
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        String lowerCase = StringExtKt.IsEnabledMessage(str2).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilderIsEnabledMessage = selectContentAnalyticsEventBuilder.IsEnabledMessage(lowerCase);
        int i4 = ColorUtils + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return selectContentAnalyticsEventBuilderIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 11;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (AnalyticsEventBuilder) RotativeLoanActivationLandingPageAnalyticsImpl.IsEnabledMessage(-421915487, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 421915488, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{p0, (SelectContentAnalyticsEventBuilder) obj});
                }
                throw null;
            }
        });
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-landing-page_click_ativar");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        String lowerCase = StringExtKt.IsEnabledMessage(str).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilderIsEnabledMessage = selectContentAnalyticsEventBuilder.IsEnabledMessage(lowerCase);
        int i4 = ColorUtils + 41;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return selectContentAnalyticsEventBuilderIsEnabledMessage;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalyticsImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = RotativeLoanActivationLandingPageAnalyticsImpl.ColorUtilsCompanion((SelectContentAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 42 / 0;
                }
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ColorUtils(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-landing-page_click_help-center");
            selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
            selectContentAnalyticsEventBuilder.IsEnabledMessage("ajuda");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-landing-page_click_help-center");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilderIsEnabledMessage = selectContentAnalyticsEventBuilder.IsEnabledMessage("ajuda");
        int i3 = FlutterError + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return selectContentAnalyticsEventBuilderIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, selectContentAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalytics
    public final void ColorUtilsCompanion(String p0) {
        IsEnabledMessage(-974062681, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 974062681, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this, p0});
    }

    static {
        int i = Messages_gKt + 39;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(str, str2, selectContentAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(str, str2, selectContentAnalyticsEventBuilder);
        int i3 = FlutterError + 71;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return analyticsEventBuilderColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(String str, String str2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, screenViewAnalyticsEventBuilder);
        int i4 = ColorUtils + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(selectContentAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 0 / 0;
        }
        int i5 = FlutterError + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return analyticsEventBuilderColorUtils;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) IsEnabledMessage(-421915487, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 421915488, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{str, selectContentAnalyticsEventBuilder});
    }
}
