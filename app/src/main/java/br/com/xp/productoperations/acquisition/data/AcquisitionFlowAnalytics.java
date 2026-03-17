package br.com.xp.productoperations.acquisition.data;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import br.com.xp.productoperations.success.domain.model.AnalyticsPurchaseItemEvent;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.OperationPerformedAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsWithQuantityBuilder;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000  2\u00020\u0001:\u0001 B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u0010J\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u000e\u0010\u0012J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\n\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0017J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0019J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u001aR\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u001c\u0010\n\u001a\u00020\r8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u001d\"\u0004\b\u0016\u0010\u001eR\u001c\u0010\u0015\u001a\u00020\r8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u001d\"\u0004\b\u000e\u0010\u001eR\u0016\u0010\u000e\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001f"}, d2 = {"Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowAnalytics;", "", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;)V", "", "", "FlutterError", "(I)V", "Landroid/app/Activity;", "", "IsEnabledMessageCompanion", "(Landroid/app/Activity;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/appcompat/app/AppCompatActivity;", "(Landroidx/appcompat/app/AppCompatActivity;)V", "IsEnabledMessage", "Messages_gKt", "ColorUtilsCompanion", "ColorUtils", "(Landroid/app/Activity;)V", "Lbr/com/xp/productoperations/success/domain/model/AnalyticsPurchaseItemEvent;", "(Lbr/com/xp/productoperations/success/domain/model/AnalyticsPurchaseItemEvent;Ljava/lang/String;)V", "()V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "Ljava/lang/String;", "(Ljava/lang/String;)V", "I", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFlowAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalyticsCache IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~(i | i6);
        int i8 = i2 | i7;
        int i9 = (~(i6 | (~i2))) | i;
        int i10 = i + i2 + i3 + ((-1932811043) * i4) + (1521317780 * i5);
        int i11 = i10 * i10;
        int i12 = ((i * (-919556932)) - 154402816) + ((-919556932) * i2) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i3) + ((-2098724864) * i4) + ((-1398800384) * i5) + ((-1444151296) * i11);
        int i13 = (i * 1794637580) + 2133191799 + (i2 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i3 * 1794637741) + (i4 * (-1844343719)) + (i5 * (-1188939004)) + (i11 * (-394526720));
        int i14 = i12 + (i13 * i13 * 821297152);
        return i14 != 1 ? i14 != 2 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public AcquisitionFlowAnalytics(Analytics analytics, IAnalyticsCache iAnalyticsCache) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(iAnalyticsCache, "");
        this.ColorUtils = analytics;
        this.IsEnabledMessage = iAnalyticsCache;
        this.FlutterError = "";
        this.ColorUtilsCompanion = "";
    }

    private void IsEnabledMessageCompanion(final Activity p0, String p1) {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (this.IsEnabledMessageCompanion == 1) {
            int i4 = Messages_gKt + 93;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            strColorUtilsCompanion = "aplicacao fundos";
        } else {
            strColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        }
        final String strIsEnabledMessage = this.ColorUtils.IsEnabledMessage(strColorUtilsCompanion, p1);
        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xp.productoperations.acquisition.data.AcquisitionFlowAnalytics$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 107;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$UMz9lzE3az5wzasDWfVVKx3IxBo = AcquisitionFlowAnalytics.$r8$lambda$UMz9lzE3az5wzasDWfVVKx3IxBo(p0, strIsEnabledMessage, (ScreenViewAnalyticsEventBuilder) obj);
                int i9 = IsEnabledMessageCompanion + 97;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    return analyticsEventBuilder$r8$lambda$UMz9lzE3az5wzasDWfVVKx3IxBo;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i6 = Messages_gKt + 1;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(Activity activity, String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "");
        screenViewAnalyticsEventBuilder.FlutterError(simpleName);
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilderIsEnabledMessage = screenViewAnalyticsEventBuilder.IsEnabledMessage(str);
        int i4 = ToggleMessage + 71;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return screenViewAnalyticsEventBuilderIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(final String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xp.productoperations.acquisition.data.AcquisitionFlowAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderM235$r8$lambda$pqxTPO6W0iv4uoSTLQIDY1knBs = AcquisitionFlowAnalytics.m235$r8$lambda$pqxTPO6W0iv4uoSTLQIDY1knBs(this.FlutterError, p1, p0, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderM235$r8$lambda$pqxTPO6W0iv4uoSTLQIDY1knBs;
            }
        });
        int i2 = Messages_gKt + 17;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(AcquisitionFlowAnalytics acquisitionFlowAnalytics, String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowAnalytics, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("button");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(acquisitionFlowAnalytics.ColorUtils.ColorUtils("click", str));
        selectContentAnalyticsEventBuilder.IsEnabledMessage(str2);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ToggleMessage + 121;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    public final void IsEnabledMessageCompanion(AppCompatActivity p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion(p0, "valor");
        int i4 = ToggleMessage + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(AppCompatActivity p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion(p0, "quantidade");
        int i4 = ToggleMessage + 57;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
    }

    public final void IsEnabledMessage(AppCompatActivity p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessageCompanion(p0, "agendamento");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessageCompanion(p0, "agendamento");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void Messages_gKt(AppCompatActivity p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion(p0, "resumo");
        int i4 = ToggleMessage + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AcquisitionFlowAnalytics acquisitionFlowAnalytics = (AcquisitionFlowAnalytics) objArr[0];
        Activity activity = (Activity) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(activity, "");
            acquisitionFlowAnalytics.IsEnabledMessageCompanion(activity, "TermoOfertaContinuada");
            int i3 = 63 / 0;
        } else {
            Intrinsics.checkNotNullParameter(activity, "");
            acquisitionFlowAnalytics.IsEnabledMessageCompanion(activity, "TermoOfertaContinuada");
        }
        int i4 = Messages_gKt + 115;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final AcquisitionFlowAnalytics acquisitionFlowAnalytics = (AcquisitionFlowAnalytics) objArr[0];
        final AnalyticsPurchaseItemEvent analyticsPurchaseItemEvent = (AnalyticsPurchaseItemEvent) objArr[1];
        final String str = (String) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsPurchaseItemEvent, "");
        Intrinsics.checkNotNullParameter(str, "");
        final double quantity = analyticsPurchaseItemEvent.getQuantity() * analyticsPurchaseItemEvent.getPrice();
        acquisitionFlowAnalytics.ColorUtils.ColorUtilsCompanion(new Function1() { // from class: br.com.xp.productoperations.acquisition.data.AcquisitionFlowAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int WakelockPlusApi = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = WakelockPlusApi + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$uy9xv0BnOWaDNLLdHyrhSM000Sk = AcquisitionFlowAnalytics.$r8$lambda$uy9xv0BnOWaDNLLdHyrhSM000Sk(this.IsEnabledMessageCompanion, analyticsPurchaseItemEvent, str, quantity, (OperationPerformedAnalyticsEventBuilder) obj);
                int i5 = WakelockPlusApi + 45;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilder$r8$lambda$uy9xv0BnOWaDNLLdHyrhSM000Sk;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ToggleMessage + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 25 / 0;
        }
        return null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(AcquisitionFlowAnalytics acquisitionFlowAnalytics, AnalyticsPurchaseItemEvent analyticsPurchaseItemEvent, String str, double d, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsPurchaseItemEvent, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(operationPerformedAnalyticsEventBuilder, "");
        operationPerformedAnalyticsEventBuilder.WakelockPlusApi("v2");
        operationPerformedAnalyticsEventBuilder.ToggleMessage(acquisitionFlowAnalytics.IsEnabledMessage.ColorUtilsCompanion());
        operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion(analyticsPurchaseItemEvent.getCurrency());
        operationPerformedAnalyticsEventBuilder.FlutterError(str);
        operationPerformedAnalyticsEventBuilder.ColorUtils("XP Minha Carteira");
        operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion(d);
        ItemAnalyticsParamsWithQuantityBuilder itemAnalyticsParamsWithQuantityBuilder = new ItemAnalyticsParamsWithQuantityBuilder();
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion(analyticsPurchaseItemEvent.getId());
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessageCompanion(analyticsPurchaseItemEvent.getName());
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage(analyticsPurchaseItemEvent.getCategory());
        itemAnalyticsParamsWithQuantityBuilder.ColorUtils(analyticsPurchaseItemEvent.getBrand());
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion(analyticsPurchaseItemEvent.getPrice());
        itemAnalyticsParamsWithQuantityBuilder.Messages_gKt(analyticsPurchaseItemEvent.getVariant());
        itemAnalyticsParamsWithQuantityBuilder.FlutterError(analyticsPurchaseItemEvent.getQuantity());
        ProductAnalyticsEventBuilder productAnalyticsEventBuilderFlutterError = operationPerformedAnalyticsEventBuilder.FlutterError(itemAnalyticsParamsWithQuantityBuilder);
        int i2 = ToggleMessage + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return productAnalyticsEventBuilderFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ColorUtils();
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.ColorUtils();
        int i3 = ToggleMessage + 41;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AcquisitionFlowAnalytics acquisitionFlowAnalytics = (AcquisitionFlowAnalytics) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        acquisitionFlowAnalytics.FlutterError = str;
        int i4 = ToggleMessage + 41;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return null;
    }

    public final void ColorUtils(String str) {
        IsEnabledMessageCompanion(-663354233, 663354233, new Object[]{this, str}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    public final void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessageCompanion = p0;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 83;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = str;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
    }

    public final void ColorUtilsCompanion(Activity p0) {
        IsEnabledMessageCompanion(197684094, -197684092, new Object[]{this, p0}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    public static void ColorUtils(AppCompatActivity p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ToggleMessage + 85;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtilsCompanion(AppCompatActivity p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = Messages_gKt + 13;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(AnalyticsPurchaseItemEvent p0, String p1) {
        IsEnabledMessageCompanion(-424525667, 424525668, new Object[]{this, p0, p1}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    static {
        int i = WakelockPlusApi + 103;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 51 / 0;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$uy9xv0BnOWaDNLLdHyrhSM000Sk(AcquisitionFlowAnalytics acquisitionFlowAnalytics, AnalyticsPurchaseItemEvent analyticsPurchaseItemEvent, String str, double d, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionFlowAnalytics, analyticsPurchaseItemEvent, str, d, operationPerformedAnalyticsEventBuilder);
        int i4 = Messages_gKt + 125;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$pqxTPO6W0-iv4uoSTLQIDY1knBs */
    public static /* synthetic */ AnalyticsEventBuilder m235$r8$lambda$pqxTPO6W0iv4uoSTLQIDY1knBs(AcquisitionFlowAnalytics acquisitionFlowAnalytics, String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(acquisitionFlowAnalytics, str, str2, selectContentAnalyticsEventBuilder);
        int i4 = Messages_gKt + 103;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$UMz9lzE3az5wzasDWfVVKx3IxBo(Activity activity, String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(activity, str, screenViewAnalyticsEventBuilder);
        }
        IsEnabledMessageCompanion(activity, str, screenViewAnalyticsEventBuilder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
