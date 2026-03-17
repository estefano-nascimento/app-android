package br.com.xpinc.credit.rotativeloan.presentation.home.analytics;

import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.extensions.StringExtKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0012R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "FlutterError", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "()V", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalyticsImpl$ResumeClick;", "p1", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalyticsImpl$ResumeClick;Ljava/lang/String;)V", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Companion", "ResumeClick"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanHomeAnalyticsImpl implements RotativeLoanHomeAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~((~i2) | i7);
        int i9 = ~i3;
        int i10 = i8 | (~(i9 | i2)) | (~(i5 | i2));
        int i11 = i7 | i2;
        int i12 = i9 | i11;
        int i13 = i5 + i2 + i4 + ((-1542968645) * i6) + (1789173782 * i);
        int i14 = i13 * i13;
        int i15 = (1553370224 * i5) + 752877568 + ((-368479342) * i2) + (i10 * 1186558865) + (1921849566 * i11) + (1186558865 * i12) + ((-1555038208) * i4) + (1802502144 * i6) + (148897792 * i) + (289275904 * i14);
        int i16 = (i5 * (-930071408)) + 1959937684 + (i2 * (-930070194)) + (i10 * 607) + (i11 * (-1214)) + (i12 * 607) + (i4 * (-930070801)) + (i6 * 1059663509) + (i * (-1428764534)) + (i14 * 484573184);
        int i17 = i15 + (i16 * i16 * 411172864);
        return i17 != 1 ? i17 != 2 ? FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    @Inject
    public RotativeLoanHomeAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtils = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanHomeAnalyticsImpl rotativeLoanHomeAnalyticsImpl = (RotativeLoanHomeAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        rotativeLoanHomeAnalyticsImpl.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanHomeAnalyticsImpl.FlutterError(str, (ScreenViewAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = RotativeLoanHomeAnalyticsImpl.FlutterError(str, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = IsEnabledMessageCompanion + 121;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
            screenViewAnalyticsEventBuilder.FlutterError(str);
            screenViewAnalyticsEventBuilder.IsEnabledMessage("xp - app - lg - credito - investidor - home");
            screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
            screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.IsEnabledMessage("xp - app - lg - credito - investidor - home");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("credito investidor");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i3 = IsEnabledMessageCompanion + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalyticsImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = RotativeLoanHomeAnalyticsImpl.ColorUtilsCompanion((SelectContentAnalyticsEventBuilder) obj);
                int i5 = FlutterError + 105;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilderColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-home_click_faq");
            selectContentAnalyticsEventBuilder.IsEnabledMessage("ajuda");
            return selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        }
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-home_click_faq");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("ajuda");
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalytics
    public final void ColorUtils(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanHomeAnalyticsImpl.ColorUtils(p0, (SelectContentAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = RotativeLoanHomeAnalyticsImpl.ColorUtils(p0, (SelectContentAnalyticsEventBuilder) obj);
                int i4 = FlutterError + 113;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-home_click_entenda-o-limite-dinamico");
        selectContentAnalyticsEventBuilder.IsEnabledMessage(StringExtKt.IsEnabledMessage(str));
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessageCompanion + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalytics
    public final void IsEnabledMessageCompanion(final ResumeClick p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalyticsImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = RotativeLoanHomeAnalyticsImpl.FlutterError(p0, p1, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = FlutterError + 89;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(ResumeClick resumeClick, String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(resumeClick, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(resumeClick.ColorUtils());
        selectContentAnalyticsEventBuilder.IsEnabledMessage(StringExtKt.IsEnabledMessage(str));
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessageCompanion + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = RotativeLoanHomeAnalyticsImpl.ColorUtilsCompanion(p0, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 107;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 52 / 0;
                }
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 6 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str = (String) objArr[0];
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.ColorUtilsCompanion("card");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-home_click_card");
            selectContentAnalyticsEventBuilder.IsEnabledMessage(StringExtKt.IsEnabledMessage(str));
            return selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("card");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_credito-investidor-home_click_card");
        selectContentAnalyticsEventBuilder.IsEnabledMessage(StringExtKt.IsEnabledMessage(str));
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalytics
    public final void IsEnabledMessageCompanion(final String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = RotativeLoanHomeAnalyticsImpl.ColorUtilsCompanion(p0, p1, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 26 / 0;
                }
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtils(String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(StringExtKt.IsEnabledMessage(str));
            selectContentAnalyticsEventBuilder.IsEnabledMessage(StringExtKt.IsEnabledMessage(str2));
            return selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(StringExtKt.IsEnabledMessage(str));
        selectContentAnalyticsEventBuilder.IsEnabledMessage(StringExtKt.IsEnabledMessage(str2));
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        throw null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalyticsImpl$ResumeClick;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "()Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ResumeClick {
        private static final /* synthetic */ ResumeClick[] FlutterError;
        private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
        private static int Messages_gKt = 1;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApi = 1;
        private static int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessage;
        public static final ResumeClick IsEnabledMessage = new ResumeClick("CONDITIONS", 0, "app_credito-investidor-home_click_entenda-as-condicoes");
        public static final ResumeClick ColorUtilsCompanion = new ResumeClick("ACTIVATE_DIGITAL_ACCOUNT", 1, "app_credito-investidor-home_click_ativar-conta-digital");

        private ResumeClick(String str, int i, String str2) {
            this.IsEnabledMessage = str2;
        }

        static {
            ResumeClick[] resumeClickArrColorUtilsCompanion = ColorUtilsCompanion();
            FlutterError = resumeClickArrColorUtilsCompanion;
            IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(resumeClickArrColorUtilsCompanion);
            int i = Messages_gKt + 33;
            WakelockPlusApiCompanion = i % 128;
            int i2 = i % 2;
        }

        public static ResumeClick valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 27;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            ResumeClick resumeClick = (ResumeClick) Enum.valueOf(ResumeClick.class, str);
            int i4 = WakelockPlusApi + 37;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return resumeClick;
        }

        public static ResumeClick[] values() {
            ResumeClick[] resumeClickArr;
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 7;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                resumeClickArr = (ResumeClick[]) FlutterError.clone();
                int i3 = 77 / 0;
            } else {
                resumeClickArr = (ResumeClick[]) FlutterError.clone();
            }
            int i4 = ToggleMessageCompanion + 7;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                return resumeClickArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 85;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessage;
            }
            throw null;
        }

        private static final /* synthetic */ ResumeClick[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 15;
            int i3 = i2 % 128;
            WakelockPlusApi = i3;
            int i4 = i2 % 2;
            ResumeClick[] resumeClickArr = {IsEnabledMessage, ColorUtilsCompanion};
            int i5 = i3 + 91;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return resumeClickArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalytics
    public final void FlutterError(String p0) {
        ColorUtilsCompanion(new Object[]{this, p0}, R.animator.FlutterError(), 603997629, R.animator.FlutterError(), R.animator.FlutterError(), -603997627, R.animator.FlutterError());
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtilsCompanion(new Object[]{selectContentAnalyticsEventBuilder}, R.animator.FlutterError(), -2099329952, R.animator.FlutterError(), R.animator.FlutterError(), 2099329952, R.animator.FlutterError());
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtilsCompanion(new Object[]{str, selectContentAnalyticsEventBuilder}, R.animator.FlutterError(), 25513703, R.animator.FlutterError(), R.animator.FlutterError(), -25513702, R.animator.FlutterError());
    }

    static {
        int i = ColorUtils + 19;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 67 / 0;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        AnalyticsEventBuilder analyticsEventBuilder;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtilsCompanion(new Object[]{selectContentAnalyticsEventBuilder}, R.animator.FlutterError(), -2099329952, R.animator.FlutterError(), R.animator.FlutterError(), 2099329952, R.animator.FlutterError());
            int i3 = 79 / 0;
        } else {
            analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtilsCompanion(new Object[]{selectContentAnalyticsEventBuilder}, R.animator.FlutterError(), -2099329952, R.animator.FlutterError(), R.animator.FlutterError(), 2099329952, R.animator.FlutterError());
        }
        int i4 = FlutterError + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilder;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(str, screenViewAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(str, str2, selectContentAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(str, str2, selectContentAnalyticsEventBuilder);
        int i3 = IsEnabledMessageCompanion + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderColorUtils;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(str, selectContentAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (AnalyticsEventBuilder) ColorUtilsCompanion(new Object[]{str, selectContentAnalyticsEventBuilder}, R.animator.FlutterError(), 25513703, R.animator.FlutterError(), R.animator.FlutterError(), -25513702, R.animator.FlutterError());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(ResumeClick resumeClick, String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(resumeClick, str, selectContentAnalyticsEventBuilder);
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return analyticsEventBuilderIsEnabledMessage;
    }
}
