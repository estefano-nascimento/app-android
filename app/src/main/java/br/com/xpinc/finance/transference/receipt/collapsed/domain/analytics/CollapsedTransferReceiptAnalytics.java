package br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics;

import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/CollapsedTransferReceiptAnalytics;", "Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/ICollapsedTransferReceiptAnalytics;", "Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "", "p2", "<init>", "(Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Ljava/lang/String;)V", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptActivity;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollapsedTransferReceiptAnalytics implements ICollapsedTransferReceiptAnalytics {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final CollapsedTransferReceiptActivity ColorUtilsCompanion;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics ColorUtils;

    @Inject
    public CollapsedTransferReceiptAnalytics(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity, IAnalytics iAnalytics, String str) {
        Intrinsics.checkNotNullParameter(collapsedTransferReceiptActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = collapsedTransferReceiptActivity;
        this.ColorUtils = iAnalytics;
        this.FlutterError = str;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/CollapsedTransferReceiptAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(collapsedTransferReceiptAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(collapsedTransferReceiptAnalytics.FlutterError);
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("fechar");
        int i4 = ColorUtils + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.ICollapsedTransferReceiptAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtils, new Function1() { // from class: br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.CollapsedTransferReceiptAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    analyticsParamsFlutterError = CollapsedTransferReceiptAnalytics.FlutterError(this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj);
                    int i4 = 14 / 0;
                } else {
                    analyticsParamsFlutterError = CollapsedTransferReceiptAnalytics.FlutterError(this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj);
                }
                int i5 = ColorUtilsCompanion + 33;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsParamsFlutterError;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics = (CollapsedTransferReceiptAnalytics) objArr[0];
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(collapsedTransferReceiptAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(collapsedTransferReceiptAnalytics.FlutterError);
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("realizar_outra_transferencia");
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParamsIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.ICollapsedTransferReceiptAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtils, new Function1() { // from class: br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.CollapsedTransferReceiptAnalytics$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 29;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = CollapsedTransferReceiptAnalytics.IsEnabledMessage(this.ColorUtilsCompanion, (AnalyticsImpl.AnalyticsParams) obj);
                int i5 = IsEnabledMessage + 55;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParamsIsEnabledMessage;
            }
        });
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams ToggleMessageCompanion(CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(collapsedTransferReceiptAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(collapsedTransferReceiptAnalytics.FlutterError);
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("compartilhar");
        int i4 = ColorUtils + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.ICollapsedTransferReceiptAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtils, new Function1() { // from class: br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.CollapsedTransferReceiptAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = CollapsedTransferReceiptAnalytics.ColorUtils(this.FlutterError, (AnalyticsImpl.AnalyticsParams) obj);
                int i5 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParamsColorUtils;
            }
        });
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams WakelockPlusApi(CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(collapsedTransferReceiptAnalytics, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(collapsedTransferReceiptAnalytics.FlutterError);
            analyticsParams.FlutterError("clique");
            return analyticsParams.IsEnabledMessage("expandir");
        }
        Intrinsics.checkNotNullParameter(collapsedTransferReceiptAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(collapsedTransferReceiptAnalytics.FlutterError);
        analyticsParams.FlutterError("clique");
        analyticsParams.IsEnabledMessage("expandir");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.ICollapsedTransferReceiptAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessage(this.ColorUtilsCompanion, this.FlutterError);
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~((~i) | i2);
        int i11 = i9 | i10 | (~(i2 | i3));
        int i12 = (~(i3 | i)) | (~(i7 | i));
        int i13 = i8 | i10;
        int i14 = i + i2 + i5 + (793188503 * i4) + (2090109681 * i6);
        int i15 = i14 * i14;
        int i16 = (837707615 * i) + 1286602752 + ((-1676358574) * i2) + (i11 * (-838022063)) + (1676044126 * i12) + ((-838022063) * i13) + ((-838336512) * i5) + (1186463744 * i4) + (1166540800 * i6) + ((-1956446208) * i15);
        int i17 = ((i * 1389925299) - 652765764) + (i2 * 1389927018) + (i11 * 573) + (i12 * (-1146)) + (i13 * 573) + (i5 * 1389926445) + (i4 * (-1551828341)) + (i6 * (-2047638435)) + (i15 * 1214709760);
        if (i16 + (i17 * i17 * 445972480) == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics = (CollapsedTransferReceiptAnalytics) objArr[0];
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[1];
        int i18 = 2 % 2;
        int i19 = ColorUtils + 29;
        IsEnabledMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(collapsedTransferReceiptAnalytics, analyticsParams);
        int i21 = IsEnabledMessageCompanion + 97;
        ColorUtils = i21 % 128;
        int i22 = i21 % 2;
        return analyticsParamsColorUtilsCompanion;
    }

    private static final AnalyticsImpl.AnalyticsParams WakelockPlusApiCompanion(CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) IsEnabledMessage(367703660, -367703659, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{collapsedTransferReceiptAnalytics, analyticsParams});
    }

    static {
        int i = ToggleMessageCompanion + 59;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsToggleMessageCompanion = ToggleMessageCompanion(collapsedTransferReceiptAnalytics, analyticsParams);
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        return analyticsParamsToggleMessageCompanion;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsWakelockPlusApi = WakelockPlusApi(collapsedTransferReceiptAnalytics, analyticsParams);
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return analyticsParamsWakelockPlusApi;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams FlutterError(CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParams2 = (AnalyticsImpl.AnalyticsParams) IsEnabledMessage(367703660, -367703659, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{collapsedTransferReceiptAnalytics, analyticsParams});
        int i3 = ColorUtils + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParams2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) IsEnabledMessage(-492225423, 492225423, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{collapsedTransferReceiptAnalytics, analyticsParams});
    }
}
