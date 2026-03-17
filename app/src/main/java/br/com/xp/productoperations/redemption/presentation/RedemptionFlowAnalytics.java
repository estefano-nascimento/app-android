package br.com.xp.productoperations.redemption.presentation;

import br.com.topaz.g0.f;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\rJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\rJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\rJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\rJ\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\rJ\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\rJ\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u001c\u0010\u0016\u001a\u00020\b8\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0019\"\u0004\b\u001a\u0010\rR\u001c\u0010\u0015\u001a\u00020\b8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0019\"\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowAnalytics;", "", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "WakelockPlusApiCompanioncodec2", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "WakelockPlusApi", "ColorUtils", "WakelockPlusApiCompanion", "()V", "Messages_gKt", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ToggleMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RedemptionFlowAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Analytics IsEnabledMessage;
    private String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalyticsCache ColorUtils;
    private String IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = (~(i7 | i8 | (~i5))) | (~(i2 | i3 | i5));
        int i10 = (~(i8 | i5)) | (~(i8 | i2));
        int i11 = (~(i5 | i3)) | i2;
        int i12 = i2 + i3 + i4 + (1661237432 * i) + (961048624 * i6);
        int i13 = i12 * i12;
        int i14 = ((119520104 * i2) - 281083904) + ((-1329838950) * i3) + (i9 * 724679527) + (724679527 * i10) + ((-724679527) * i11) + ((-605159424) * i4) + ((-1559232512) * i) + (1553989632 * i6) + (2020540416 * i13);
        int i15 = (i2 * (-2040814728)) + 92927091 + (i3 * (-2040813538)) + (i9 * (-595)) + (i10 * (-595)) + (i11 * 595) + (i4 * (-2040814133)) + (i * (-1614655000)) + (i6 * 500164112) + (i13 * 184877056);
        int i16 = i14 + (i15 * i15 * 1800994816);
        return i16 != 1 ? i16 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public RedemptionFlowAnalytics(Analytics analytics, IAnalyticsCache iAnalyticsCache) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(iAnalyticsCache, "");
        this.IsEnabledMessage = analytics;
        this.ColorUtils = iAnalyticsCache;
        this.FlutterError = "";
        this.IsEnabledMessageCompanion = "";
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final RedemptionFlowAnalytics redemptionFlowAnalytics = (RedemptionFlowAnalytics) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        final String strIsEnabledMessage = redemptionFlowAnalytics.IsEnabledMessage.IsEnabledMessage("resgate fundos", (String) objArr[2]);
        redemptionFlowAnalytics.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.RedemptionFlowAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 35;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    RedemptionFlowAnalytics.$r8$lambda$gSMexvnm9_fei8csFJShYv4vySw(strIsEnabledMessage, str, redemptionFlowAnalytics, (ScreenViewAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$gSMexvnm9_fei8csFJShYv4vySw = RedemptionFlowAnalytics.$r8$lambda$gSMexvnm9_fei8csFJShYv4vySw(strIsEnabledMessage, str, redemptionFlowAnalytics, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = ColorUtils + 119;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return analyticsEventBuilder$r8$lambda$gSMexvnm9_fei8csFJShYv4vySw;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 73;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, String str2, RedemptionFlowAnalytics redemptionFlowAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(redemptionFlowAnalytics, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(str);
        screenViewAnalyticsEventBuilder.FlutterError(str2);
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion(redemptionFlowAnalytics.FlutterError);
        screenViewAnalyticsEventBuilder.ToggleMessage("resgate fundos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("assetName", redemptionFlowAnalytics.IsEnabledMessageCompanion);
        int i4 = ColorUtils + 1;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    public final void WakelockPlusApiCompanioncodec2(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessage("ab_test_fundos_1", new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.RedemptionFlowAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderM315$r8$lambda$eWoPOHYXDqPbx5Irz7QmasnA6o = RedemptionFlowAnalytics.m315$r8$lambda$eWoPOHYXDqPbx5Irz7QmasnA6o(p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 69;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilderM315$r8$lambda$eWoPOHYXDqPbx5Irz7QmasnA6o;
                }
                throw null;
            }
        });
        int i2 = Messages_gKt + 83;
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
        int i2 = Messages_gKt + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
            customAnalyticsEventBuilder.IsEnabledMessageCompanion("is ab teste", str);
            customAnalyticsEventBuilder.WakelockPlusApi("v2");
            return customAnalyticsEventBuilder.ToggleMessage("resgate fundos");
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("is ab teste", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.ToggleMessage("resgate fundos");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ToggleMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0, "valor"});
        int i4 = ColorUtils + 19;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void WakelockPlusApi(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0, "quantidade"});
        int i4 = ColorUtils + 111;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0, "agendamento"});
        int i4 = ColorUtils + 43;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RedemptionFlowAnalytics redemptionFlowAnalytics = (RedemptionFlowAnalytics) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{redemptionFlowAnalytics, str, "conta destino"});
        int i4 = Messages_gKt + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void WakelockPlusApiCompanion(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0, "resumo"});
        int i4 = Messages_gKt + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtils();
        int i4 = ColorUtils + 99;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
    }

    public final void Messages_gKt(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int iColorUtils = f.ColorUtils();
            ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0, "termo de agendamento"});
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtils2 = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils2, f.ColorUtils(), new Object[]{this, p0, "termo de agendamento"});
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RedemptionFlowAnalytics redemptionFlowAnalytics = (RedemptionFlowAnalytics) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{redemptionFlowAnalytics, str, "ordem duplicada"});
        int i4 = Messages_gKt + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0, "erro"});
        int i4 = Messages_gKt + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0, "bloqueio legal"});
        int i4 = ColorUtils + 79;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void ToggleMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
        int i4 = ColorUtils + 5;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(String p0) {
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 426534171, -426534170, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0});
    }

    public final void IsEnabledMessage(String p0) {
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 1053664203, -1053664203, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0});
    }

    private final void ColorUtilsCompanion(String p0, String p1) {
        int iColorUtils = f.ColorUtils();
        ColorUtilsCompanion(f.ColorUtils(), 628982377, -628982375, f.ColorUtils(), iColorUtils, f.ColorUtils(), new Object[]{this, p0, p1});
    }

    static {
        int i = WakelockPlusApi + 101;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$gSMexvnm9_fei8csFJShYv4vySw(String str, String str2, RedemptionFlowAnalytics redemptionFlowAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, redemptionFlowAnalytics, screenViewAnalyticsEventBuilder);
        int i4 = Messages_gKt + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$eWoPOHYXDqPbx5Ir-z7QmasnA6o, reason: not valid java name */
    public static /* synthetic */ AnalyticsEventBuilder m315$r8$lambda$eWoPOHYXDqPbx5Irz7QmasnA6o(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(str, customAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return analyticsEventBuilderColorUtilsCompanion;
    }
}
