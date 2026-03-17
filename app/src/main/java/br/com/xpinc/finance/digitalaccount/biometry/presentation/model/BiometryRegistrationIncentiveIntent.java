package br.com.xpinc.finance.digitalaccount.biometry.presentation.model;

import br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent;", "", "Load", "OpenTerms", "GoToInvestmentAccount", "Register", "NavigationError", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$GoToInvestmentAccount;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$Load;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$NavigationError;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$OpenTerms;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$Register;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BiometryRegistrationIncentiveIntent {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$Load;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent;", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;", "status", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;)V", "component1", "()Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;", "copy", "(Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$Load;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Load implements BiometryRegistrationIncentiveIntent {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final BiometryRegistrationStatus status;

        public Load(BiometryRegistrationStatus biometryRegistrationStatus) {
            Intrinsics.checkNotNullParameter(biometryRegistrationStatus, "");
            this.status = biometryRegistrationStatus;
        }

        public final String toString() {
            int i = 2 % 2;
            BiometryRegistrationStatus biometryRegistrationStatus = this.status;
            StringBuilder sb = new StringBuilder("Load(status=");
            sb.append(biometryRegistrationStatus);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.status.hashCode();
            if (i3 == 0) {
                int i4 = 82 / 0;
            }
            return iHashCode;
        }

        public final BiometryRegistrationStatus getStatus() {
            int i = 2 % 2;
            int i2 = ColorUtils + 73;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            BiometryRegistrationStatus biometryRegistrationStatus = this.status;
            int i5 = i3 + 67;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return biometryRegistrationStatus;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 1;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof Load) {
                return this.status == ((Load) other).status;
            }
            int i4 = ColorUtilsCompanion + 51;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Load copy(BiometryRegistrationStatus status) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(status, "");
            Load load = new Load(status);
            int i2 = ColorUtils + 51;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return load;
            }
            throw null;
        }

        public final BiometryRegistrationStatus component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 105;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            BiometryRegistrationStatus biometryRegistrationStatus = this.status;
            int i5 = i2 + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return biometryRegistrationStatus;
        }

        public static /* synthetic */ Load copy$default(Load load, BiometryRegistrationStatus biometryRegistrationStatus, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 73;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                biometryRegistrationStatus = load.status;
            }
            Load loadCopy = load.copy(biometryRegistrationStatus);
            int i8 = ColorUtilsCompanion + 103;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                return loadCopy;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$OpenTerms;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OpenTerms implements BiometryRegistrationIncentiveIntent {
        private static int FlutterError = 0;
        public static final OpenTerms INSTANCE = new OpenTerms();
        private static int IsEnabledMessage = 1;

        private OpenTerms() {
        }

        static {
            int i = IsEnabledMessage + 51;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$GoToInvestmentAccount;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GoToInvestmentAccount implements BiometryRegistrationIncentiveIntent {
        private static int FlutterError = 0;
        public static final GoToInvestmentAccount INSTANCE = new GoToInvestmentAccount();
        private static int IsEnabledMessageCompanion = 1;

        private GoToInvestmentAccount() {
        }

        static {
            int i = IsEnabledMessageCompanion + 27;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 4 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$Register;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Register implements BiometryRegistrationIncentiveIntent {
        private static int ColorUtilsCompanion = 0;
        public static final Register INSTANCE = new Register();
        private static int IsEnabledMessage = 1;

        private Register() {
        }

        static {
            int i = IsEnabledMessage + 19;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$NavigationError;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent$NavigationError;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getThrowable"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigationError implements BiometryRegistrationIncentiveIntent {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final Throwable throwable;

        public NavigationError(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "");
            this.throwable = th;
        }

        public final String toString() {
            int i = 2 % 2;
            Throwable th = this.throwable;
            StringBuilder sb = new StringBuilder("NavigationError(throwable=");
            sb.append(th);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.throwable.hashCode();
            int i4 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 20 / 0;
            }
            return iHashCode;
        }

        public final Throwable getThrowable() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 79;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Throwable th = this.throwable;
            int i5 = i2 + 47;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 18 / 0;
            }
            return th;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 37;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                int i5 = i2 + 59;
                ColorUtilsCompanion = i5 % 128;
                return i5 % 2 == 0;
            }
            if (!(other instanceof NavigationError)) {
                return false;
            }
            if (!(!Intrinsics.areEqual(this.throwable, ((NavigationError) other).throwable))) {
                return true;
            }
            int i6 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final NavigationError copy(Throwable throwable) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(throwable, "");
            NavigationError navigationError = new NavigationError(throwable);
            int i2 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return navigationError;
        }

        public final Throwable component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 35;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Throwable th = this.throwable;
            int i5 = i2 + 81;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 47 / 0;
            }
            return th;
        }

        public static /* synthetic */ NavigationError copy$default(NavigationError navigationError, Throwable th, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i & 1;
            if (i3 % 2 == 0 ? i4 != 0 : i4 != 0) {
                th = navigationError.throwable;
            }
            NavigationError navigationErrorCopy = navigationError.copy(th);
            int i5 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return navigationErrorCopy;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }
}
