package br.com.xpinc.finance.loading.presentation.model;

import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationStatus;
import br.com.xpinc.finance.loading.domain.model.FinanceNavigationEnum;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \u000e2\u00020\u0001:\t\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u000eB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\b\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "", "", "navigationId", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;", "biometricStatus", "<init>", "(ILbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;)V", "I", "getNavigationId", "()I", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;", "getBiometricStatus", "()Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;", "Companion", "DigitalAccount", "DigitalAccountFromBiometricRegistration", "InvestmentAccountWithoutActivationFromBiometricRegistration", "InvestmentAccount", "BiometryIncentive", "BiometryPending", "BiometryBlocked", "FlutterHome", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$BiometryBlocked;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$BiometryIncentive;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$BiometryPending;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$DigitalAccount;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$DigitalAccountFromBiometricRegistration;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$FlutterHome;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$InvestmentAccount;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$InvestmentAccountWithoutActivationFromBiometricRegistration;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FinanceNavigationType {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final BiometryRegistrationStatus biometricStatus;
    private final int navigationId;

    private FinanceNavigationType(int i, BiometryRegistrationStatus biometryRegistrationStatus) {
        this.navigationId = i;
        this.biometricStatus = biometryRegistrationStatus;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceNavigationType(int i, BiometryRegistrationStatus biometryRegistrationStatus, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        if ((i2 & 2) != 0) {
            int i3 = FlutterError + 111;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                defaultConstructorMarker2.hashCode();
                throw null;
            }
            int i4 = 2 % 2;
            biometryRegistrationStatus = null;
        }
        this(i, biometryRegistrationStatus, defaultConstructorMarker2);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$DigitalAccount;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DigitalAccount extends FinanceNavigationType {
        private static int ColorUtilsCompanion = 0;
        public static final DigitalAccount INSTANCE = new DigitalAccount();
        private static int IsEnabledMessage = 1;

        private DigitalAccount() {
            super(R.id.IsEnabledMessage, null, 2, 0 == true ? 1 : 0);
        }

        static {
            int i = IsEnabledMessage + 125;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$DigitalAccountFromBiometricRegistration;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DigitalAccountFromBiometricRegistration extends FinanceNavigationType {
        private static int FlutterError = 0;
        public static final DigitalAccountFromBiometricRegistration INSTANCE = new DigitalAccountFromBiometricRegistration();
        private static int IsEnabledMessage = 1;

        private DigitalAccountFromBiometricRegistration() {
            super(R.id.FlutterError, null, 2, 0 == true ? 1 : 0);
        }

        static {
            int i = FlutterError + 103;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$InvestmentAccountWithoutActivationFromBiometricRegistration;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class InvestmentAccountWithoutActivationFromBiometricRegistration extends FinanceNavigationType {
        private static int FlutterError = 1;
        public static final InvestmentAccountWithoutActivationFromBiometricRegistration INSTANCE = new InvestmentAccountWithoutActivationFromBiometricRegistration();
        private static int IsEnabledMessageCompanion;

        private InvestmentAccountWithoutActivationFromBiometricRegistration() {
            super(R.id.ColorUtils, null, 2, 0 == true ? 1 : 0);
        }

        static {
            int i = IsEnabledMessageCompanion + 3;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$InvestmentAccount;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class InvestmentAccount extends FinanceNavigationType {
        private static int ColorUtils = 0;
        public static final InvestmentAccount INSTANCE = new InvestmentAccount();
        private static int IsEnabledMessageCompanion = 1;

        private InvestmentAccount() {
            super(R.id.Messages_gKt, null, 2, 0 == true ? 1 : 0);
        }

        static {
            int i = ColorUtils + 105;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$BiometryIncentive;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BiometryIncentive extends FinanceNavigationType {
        public static final BiometryIncentive INSTANCE = new BiometryIncentive();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private BiometryIncentive() {
            super(R.id.ColorUtilsCompanion, null, 2, 0 == true ? 1 : 0);
        }

        static {
            int i = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$BiometryPending;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BiometryPending extends FinanceNavigationType {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final BiometryPending INSTANCE = new BiometryPending();

        private BiometryPending() {
            super(R.id.ColorUtilsCompanion, BiometryRegistrationStatus.IsEnabledMessage, null);
        }

        static {
            int i = ColorUtils + 93;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$BiometryBlocked;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BiometryBlocked extends FinanceNavigationType {
        private static int FlutterError = 0;
        public static final BiometryBlocked INSTANCE = new BiometryBlocked();
        private static int IsEnabledMessageCompanion = 1;

        private BiometryBlocked() {
            super(R.id.ColorUtilsCompanion, BiometryRegistrationStatus.FlutterError, null);
        }

        static {
            int i = FlutterError + 53;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 44 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$FlutterHome;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FlutterHome extends FinanceNavigationType {
        private static int ColorUtils = 1;
        public static final FlutterHome INSTANCE = new FlutterHome();
        private static int IsEnabledMessage;

        private FlutterHome() {
            super(R.id.IsEnabledMessageCompanion, null, 2, 0 == true ? 1 : 0);
        }

        static {
            int i = ColorUtils + 99;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/loading/domain/model/FinanceNavigationEnum;", "p0", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "FlutterError", "(Lbr/com/xpinc/finance/loading/domain/model/FinanceNavigationEnum;)Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static FinanceNavigationType FlutterError(FinanceNavigationEnum p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            switch (WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) {
                case 1:
                    return DigitalAccount.INSTANCE;
                case 2:
                    InvestmentAccount investmentAccount = InvestmentAccount.INSTANCE;
                    int i2 = ColorUtilsCompanion + 93;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    return investmentAccount;
                case 3:
                    return BiometryIncentive.INSTANCE;
                case 4:
                    return BiometryPending.INSTANCE;
                case 5:
                    BiometryBlocked biometryBlocked = BiometryBlocked.INSTANCE;
                    int i4 = FlutterError + 29;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        return biometryBlocked;
                    }
                    int i5 = 3 / 2;
                    return biometryBlocked;
                case 6:
                    return FlutterHome.INSTANCE;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            static {
                int[] iArr = new int[FinanceNavigationEnum.values().length];
                try {
                    iArr[FinanceNavigationEnum.DIGITAL_ACCOUNT_HOME.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FinanceNavigationEnum.INVESTMENT_ACCOUNT_WITHOUT_ACTIVATION_HOME.ordinal()] = 2;
                    int i = 2 % 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FinanceNavigationEnum.BIOMETRY_INCENTIVE.ordinal()] = 3;
                    int i2 = IsEnabledMessage + 5;
                    FlutterError = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FinanceNavigationEnum.BIOMETRY_PENDING.ordinal()] = 4;
                    int i4 = FlutterError + 45;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[FinanceNavigationEnum.BIOMETRY_INELIGIBLE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[FinanceNavigationEnum.FLUTTER.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getNavigationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.navigationId;
        int i6 = i2 + 69;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 75 / 0;
        }
        return i5;
    }

    public final BiometryRegistrationStatus getBiometricStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationStatus biometryRegistrationStatus = this.biometricStatus;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return biometryRegistrationStatus;
    }

    public /* synthetic */ FinanceNavigationType(int i, BiometryRegistrationStatus biometryRegistrationStatus, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, biometryRegistrationStatus);
    }

    static {
        int i = ColorUtils + 85;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
