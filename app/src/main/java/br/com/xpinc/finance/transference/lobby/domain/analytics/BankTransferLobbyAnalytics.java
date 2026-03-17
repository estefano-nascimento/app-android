package br.com.xpinc.finance.transference.lobby.domain.analytics;

import br.com.xpinc.finance.transference.commons.model.TransferType;
import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/domain/analytics/BankTransferLobbyAnalytics;", "Lbr/com/xpinc/finance/transference/lobby/domain/analytics/IBankTransferLobbyAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyActivity;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyActivity;)V", "", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/finance/transference/commons/model/TransferType;", "(Lbr/com/xpinc/finance/transference/commons/model/TransferType;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankTransferLobbyAnalytics implements IBankTransferLobbyAnalytics {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final BankTransferLobbyActivity ColorUtilsCompanion;

    @Inject
    public BankTransferLobbyAnalytics(IAnalytics iAnalytics, BankTransferLobbyActivity bankTransferLobbyActivity) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(bankTransferLobbyActivity, "");
        this.IsEnabledMessageCompanion = iAnalytics;
        this.ColorUtilsCompanion = bankTransferLobbyActivity;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/domain/analytics/BankTransferLobbyAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.lobby.domain.analytics.IBankTransferLobbyAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtilsCompanion, "ContaDigital_transferir");
        int i4 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.lobby.domain.analytics.IBankTransferLobbyAnalytics
    public final void ColorUtilsCompanion(final TransferType p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.transference.lobby.domain.analytics.BankTransferLobbyAnalytics$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = BankTransferLobbyAnalytics.ColorUtilsCompanion(p0, (AnalyticsImpl.AnalyticsParams) obj);
                int i5 = IsEnabledMessage + 107;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 51 / 0;
                }
                return analyticsParamsColorUtilsCompanion;
            }
        });
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtils(TransferType transferType, AnalyticsImpl.AnalyticsParams analyticsParams) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferType, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_transferir");
        analyticsParams.FlutterError("clique");
        int i2 = WhenMappings.$EnumSwitchMapping$0[transferType.ordinal()];
        if (i2 != 1) {
            int i3 = IsEnabledMessageCompanion + 93;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0 ? i2 == 2 : i2 == 2) {
                str = "botao_transferir_outra_titularidade";
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "botao_transferir_entre_minhas_contas_XP";
            }
        } else {
            str = "botao_transferir_mesma_titularidade";
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str);
        int i4 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[TransferType.values().length];
            try {
                iArr[TransferType.MY_SELF.ordinal()] = 1;
                int i = IsEnabledMessage + 117;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 / 2;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransferType.THIRD_PERSON.ordinal()] = 2;
                int i4 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransferType.BETWEEN_MY_ACCOUNTS.ordinal()] = 3;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        int i = Messages_gKt + 19;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(TransferType transferType, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = ColorUtils(transferType, analyticsParams);
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtils;
    }
}
