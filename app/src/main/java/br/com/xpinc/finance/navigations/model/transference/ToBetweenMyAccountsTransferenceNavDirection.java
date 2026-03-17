package br.com.xpinc.finance.navigations.model.transference;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/transference/ToBetweenMyAccountsTransferenceNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V", "FromDigitalAccountToInvestmentAccount", "FromInvestmentAccountToDigitalAccount", "Lbr/com/xpinc/finance/navigations/model/transference/ToBetweenMyAccountsTransferenceNavDirection$FromDigitalAccountToInvestmentAccount;", "Lbr/com/xpinc/finance/navigations/model/transference/ToBetweenMyAccountsTransferenceNavDirection$FromInvestmentAccountToDigitalAccount;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ToBetweenMyAccountsTransferenceNavDirection implements NavDirection {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/transference/ToBetweenMyAccountsTransferenceNavDirection$FromDigitalAccountToInvestmentAccount;", "Lbr/com/xpinc/finance/navigations/model/transference/ToBetweenMyAccountsTransferenceNavDirection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FromDigitalAccountToInvestmentAccount extends ToBetweenMyAccountsTransferenceNavDirection {
        public static final FromDigitalAccountToInvestmentAccount INSTANCE = new FromDigitalAccountToInvestmentAccount();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private FromDigitalAccountToInvestmentAccount() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private ToBetweenMyAccountsTransferenceNavDirection() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/transference/ToBetweenMyAccountsTransferenceNavDirection$FromInvestmentAccountToDigitalAccount;", "Lbr/com/xpinc/finance/navigations/model/transference/ToBetweenMyAccountsTransferenceNavDirection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FromInvestmentAccountToDigitalAccount extends ToBetweenMyAccountsTransferenceNavDirection {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final FromInvestmentAccountToDigitalAccount INSTANCE = new FromInvestmentAccountToDigitalAccount();

        private FromInvestmentAccountToDigitalAccount() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 107;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ ToBetweenMyAccountsTransferenceNavDirection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
