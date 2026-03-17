package br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/BankContactsAnalytics;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/IBankContactsAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsActivity;", "p1", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsActivity;Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;)V", "", "ColorUtilsCompanion", "()V", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "ColorUtils", "(Ljava/util/List;)V", "", "FlutterError", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "IsEnabledMessage", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsActivity;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsAnalytics implements IBankContactsAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BankTransferContactsLobbyType FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final BankContactsActivity ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    @Inject
    public BankContactsAnalytics(IAnalytics iAnalytics, BankContactsActivity bankContactsActivity, BankTransferContactsLobbyType bankTransferContactsLobbyType) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(bankContactsActivity, "");
        Intrinsics.checkNotNullParameter(bankTransferContactsLobbyType, "");
        this.IsEnabledMessage = iAnalytics;
        this.ColorUtilsCompanion = bankContactsActivity;
        this.FlutterError = bankTransferContactsLobbyType;
        String strFlutterError = FlutterError();
        StringBuilder sb = new StringBuilder("ContaDigital_");
        sb.append(strFlutterError);
        sb.append("_listagem_de_beneficiarios");
        this.ColorUtils = sb.toString();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/BankContactsAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics.IBankContactsAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessage(this.ColorUtilsCompanion, this.ColorUtils);
        int i4 = IsEnabledMessage + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics.IBankContactsAnalytics
    public final void ColorUtils(List<BankContact> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = IsEnabledMessage + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        for (final BankContact bankContact : p0) {
            IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessage, new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics.BankContactsAnalytics$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i6 = 2 % 2;
                    int i7 = ColorUtilsCompanion + 73;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        BankContactsAnalytics.ColorUtils(this.FlutterError, bankContact, (AnalyticsImpl.AnalyticsParams) obj);
                        throw null;
                    }
                    AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = BankContactsAnalytics.ColorUtils(this.FlutterError, bankContact, (AnalyticsImpl.AnalyticsParams) obj);
                    int i8 = ColorUtilsCompanion + 43;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return analyticsParamsColorUtils;
                }
            });
        }
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(BankContactsAnalytics bankContactsAnalytics, BankContact bankContact, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContactsAnalytics, "");
        Intrinsics.checkNotNullParameter(bankContact, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(bankContactsAnalytics.ColorUtils);
        analyticsParams.FlutterError("clique");
        String name = bankContact.getName();
        StringBuilder sb = new StringBuilder("erro_em_");
        sb.append(name);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(sb.toString());
        int i2 = Messages_gKt + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    private final String FlutterError() {
        int i = 2 % 2;
        BankTransferContactsLobbyType bankTransferContactsLobbyType = this.FlutterError;
        if (!Intrinsics.areEqual(bankTransferContactsLobbyType, BankTransferContactsLobbyType.Pix.INSTANCE)) {
            if (Intrinsics.areEqual(bankTransferContactsLobbyType, BankTransferContactsLobbyType.Transference.INSTANCE)) {
                return "Transferir";
            }
            throw new NoWhenBranchMatchedException();
        }
        int i2 = Messages_gKt + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = i3 + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 4;
        }
        return "Pix";
    }

    static {
        int i = WakelockPlusApiCompanion + 53;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 89 / 0;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(BankContactsAnalytics bankContactsAnalytics, BankContact bankContact, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(bankContactsAnalytics, bankContact, analyticsParams);
        int i4 = IsEnabledMessage + 43;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtilsCompanion;
    }
}
