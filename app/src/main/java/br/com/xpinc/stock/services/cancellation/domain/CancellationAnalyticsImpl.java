package br.com.xpinc.stock.services.cancellation.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType;
import com.google.common.primitives.ImmutableDoubleArray;
import com.google.firebase.analytics.FirebaseAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalyticsImpl;", "Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationReasonType;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationReasonType;)V", "IsEnabledMessage", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "FlutterError", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CancellationAnalyticsImpl implements CancellationAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpIncBrandsRepository IsEnabledMessageCompanion;
    private final Analytics IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i2;
        int i9 = ~i5;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = (~(i5 | i2)) | (~(i7 | i9));
        int i12 = ~(i9 | i3 | i2);
        int i13 = i3 + i2 + i6 + ((-194346734) * i4) + (9035316 * i);
        int i14 = i13 * i13;
        int i15 = (((-787818500) * i3) - 443744256) + ((-1492047866) * i2) + (352114683 * i10) + (i11 * (-352114683)) + ((-352114683) * i12) + ((-1139933184) * i6) + (1190920192 * i4) + (1456996352 * i) + ((-1774911488) * i14);
        int i16 = (i3 * 1174986172) + 1294669563 + (i2 * 1174986598) + (i10 * (-213)) + (i11 * 213) + (i12 * 213) + (i6 * 1174986385) + (i4 * (-1060063438)) + (i * 107475828) + (i14 * 168099840);
        if (i15 + (i16 * i16 * 40566784) != 1) {
            return IsEnabledMessage(objArr);
        }
        CancellationAnalyticsImpl cancellationAnalyticsImpl = (CancellationAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[3];
        int i17 = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = cancellationAnalyticsImpl.IsEnabledMessageCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - cancelamento servico");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "CancellationActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Desativar - Tentar novamente");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", str);
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("motivo", str2);
        int i18 = ColorUtilsCompanion + 17;
        ColorUtils = i18 % 128;
        int i19 = i18 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Inject
    public CancellationAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessage = analytics;
        this.IsEnabledMessageCompanion = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.services.cancellation.domain.CancellationAnalytics
    public final void IsEnabledMessageCompanion(final String p0, final CancellationReasonType p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationAnalyticsImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = CancellationAnalyticsImpl.IsEnabledMessage(this.IsEnabledMessageCompanion, p1, p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessage + 49;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 68 / 0;
        }
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(CancellationAnalyticsImpl cancellationAnalyticsImpl, CancellationReasonType cancellationReasonType, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = cancellationAnalyticsImpl.IsEnabledMessageCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - cancelamento servico");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "CancellationActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        if (cancellationReasonType == null) {
            int i3 = ColorUtils + 109;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[cancellationReasonType.ordinal()];
        }
        if (i == -1 || i == 1) {
            customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Desativar - Motivo");
            int i4 = ColorUtilsCompanion + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = ColorUtils + 63;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0 ? i == 2 : i == 4) {
                customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Desativar - Modal venda ativos");
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Desativar - Comentario");
            }
        }
        return customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", str);
    }

    @Override // br.com.xpinc.stock.services.cancellation.domain.CancellationAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = CancellationAnalyticsImpl.IsEnabledMessage(this.IsEnabledMessage, p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 121;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtils(CancellationAnalyticsImpl cancellationAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = cancellationAnalyticsImpl.IsEnabledMessageCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - cancelamento servico");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "CancellationActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Desativar - Indisponivel");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", str);
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CancellationAnalyticsImpl cancellationAnalyticsImpl = (CancellationAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = cancellationAnalyticsImpl.IsEnabledMessageCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - cancelamento servico");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "CancellationActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Desativar - Token");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", str);
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("motivo", str2);
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.services.cancellation.domain.CancellationAnalytics
    public final void IsEnabledMessage(final String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationAnalyticsImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 55;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = CancellationAnalyticsImpl.ColorUtilsCompanion(this.ColorUtils, p0, p1, (CustomAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 35;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(CancellationAnalyticsImpl cancellationAnalyticsImpl, String str, String str2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = cancellationAnalyticsImpl.IsEnabledMessageCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - cancelamento servico");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "CancellationActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Desativar - Sucesso");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", str);
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("motivo", str2);
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.services.cancellation.domain.CancellationAnalytics
    public final void ColorUtilsCompanion(final String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    CancellationAnalyticsImpl.FlutterError(this.ColorUtilsCompanion, p0, p1, (CustomAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = CancellationAnalyticsImpl.FlutterError(this.ColorUtilsCompanion, p0, p1, (CustomAnalyticsEventBuilder) obj);
                int i4 = IsEnabledMessageCompanion + 75;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final AnalyticsEventBuilder ToggleMessageCompanion(CancellationAnalyticsImpl cancellationAnalyticsImpl, String str, String str2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) FlutterError(new Object[]{cancellationAnalyticsImpl, str, str2, customAnalyticsEventBuilder}, ImmutableDoubleArray.Builder.IsEnabledMessage(), -1606858753, 1606858753, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage());
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(CancellationAnalyticsImpl cancellationAnalyticsImpl, String str, String str2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) FlutterError(new Object[]{cancellationAnalyticsImpl, str, str2, customAnalyticsEventBuilder}, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1758010153, -1758010152, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage());
    }

    static {
        int i = IsEnabledMessageCompanion + 103;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(CancellationAnalyticsImpl cancellationAnalyticsImpl, String str, String str2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) FlutterError(new Object[]{cancellationAnalyticsImpl, str, str2, customAnalyticsEventBuilder}, ImmutableDoubleArray.Builder.IsEnabledMessage(), -1606858753, 1606858753, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage());
        int i4 = ColorUtils + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilder;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(CancellationAnalyticsImpl cancellationAnalyticsImpl, String str, String str2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[4];
        if (i2 % 2 != 0) {
            objArr[0] = cancellationAnalyticsImpl;
            objArr[1] = str;
            objArr[2] = str2;
            objArr[3] = customAnalyticsEventBuilder;
            int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
            int iIsEnabledMessage2 = ImmutableDoubleArray.Builder.IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        objArr[0] = cancellationAnalyticsImpl;
        objArr[1] = str;
        objArr[2] = str2;
        objArr[3] = customAnalyticsEventBuilder;
        int iIsEnabledMessage3 = ImmutableDoubleArray.Builder.IsEnabledMessage();
        int iIsEnabledMessage4 = ImmutableDoubleArray.Builder.IsEnabledMessage();
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) FlutterError(objArr, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1758010153, -1758010152, ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage3, iIsEnabledMessage4);
        int i3 = ColorUtils + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return analyticsEventBuilder;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(CancellationAnalyticsImpl cancellationAnalyticsImpl, CancellationReasonType cancellationReasonType, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(cancellationAnalyticsImpl, cancellationReasonType, str, customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[CancellationReasonType.values().length];
            try {
                iArr[CancellationReasonType.ColorUtils.ordinal()] = 1;
                int i = FlutterError + 39;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 5 % 5;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CancellationReasonType.IsEnabledMessageCompanion.ordinal()] = 2;
                int i4 = IsEnabledMessageCompanion + 21;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CancellationReasonType.IsEnabledMessage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(CancellationAnalyticsImpl cancellationAnalyticsImpl, String str, String str2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(cancellationAnalyticsImpl, str, str2, customAnalyticsEventBuilder);
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(CancellationAnalyticsImpl cancellationAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(cancellationAnalyticsImpl, str, customAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(cancellationAnalyticsImpl, str, customAnalyticsEventBuilder);
        int i3 = ColorUtilsCompanion + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return analyticsEventBuilderColorUtils;
        }
        throw null;
    }
}
