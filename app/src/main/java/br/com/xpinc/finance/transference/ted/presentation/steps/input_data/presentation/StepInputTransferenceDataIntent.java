package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceDataFieldType;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent;", "", "<init>", "()V", "RetryClicked", "GoToValueStepClicked", "AccountTypeSelected", "SaveContactToggleClicked", "QueryChanged", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$AccountTypeSelected;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$GoToValueStepClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$QueryChanged;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$RetryClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$SaveContactToggleClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StepInputTransferenceDataIntent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$RetryClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RetryClicked extends StepInputTransferenceDataIntent {
        private static int ColorUtils = 1;
        public static final RetryClicked INSTANCE = new RetryClicked();
        private static int IsEnabledMessage;

        private RetryClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 55;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    private StepInputTransferenceDataIntent() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$GoToValueStepClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GoToValueStepClicked extends StepInputTransferenceDataIntent {
        private static int FlutterError = 1;
        public static final GoToValueStepClicked INSTANCE = new GoToValueStepClicked();
        private static int IsEnabledMessage;

        private GoToValueStepClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 65;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$AccountTypeSelected;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AccountTypeSelected extends StepInputTransferenceDataIntent {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final AccountType FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccountTypeSelected(AccountType accountType) {
            super(null);
            Intrinsics.checkNotNullParameter(accountType, "");
            this.FlutterError = accountType;
        }

        public final String toString() {
            int i = 2 % 2;
            AccountType accountType = this.FlutterError;
            StringBuilder sb = new StringBuilder("AccountTypeSelected(FlutterError=");
            sb.append(accountType);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 91;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = ColorUtils + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final AccountType IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            AccountType accountType = this.FlutterError;
            int i5 = i3 + 5;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return accountType;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof AccountTypeSelected)) {
                int i2 = ColorUtilsCompanion + 19;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 1 / 0;
                }
                return false;
            }
            if (this.FlutterError == ((AccountTypeSelected) p0).FlutterError) {
                return true;
            }
            int i4 = ColorUtils + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$SaveContactToggleClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Z", "IsEnabledMessage", "()Z", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SaveContactToggleClicked extends StepInputTransferenceDataIntent {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final boolean FlutterError;

        public SaveContactToggleClicked(boolean z) {
            super(null);
            this.FlutterError = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.FlutterError;
            StringBuilder sb = new StringBuilder("SaveContactToggleClicked(FlutterError=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 71 / 0;
            }
            return string;
        }

        public final boolean IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean z = this.FlutterError;
            int i4 = i3 + 7;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 25 / 0;
            }
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
            int i4 = IsEnabledMessageCompanion + 125;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return iM;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof SaveContactToggleClicked) {
                if (this.FlutterError == ((SaveContactToggleClicked) p0).FlutterError) {
                    return true;
                }
                int i2 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            int i4 = IsEnabledMessage;
            int i5 = i4 + 103;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 7;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent$QueryChanged;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent;", "", "p0", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceDataFieldType;", "p1", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceDataFieldType;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceDataFieldType;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceDataFieldType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class QueryChanged extends StepInputTransferenceDataIntent {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final InputTransferenceDataFieldType ColorUtilsCompanion;
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QueryChanged(String str, InputTransferenceDataFieldType inputTransferenceDataFieldType) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(inputTransferenceDataFieldType, "");
            this.IsEnabledMessage = str;
            this.ColorUtilsCompanion = inputTransferenceDataFieldType;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            InputTransferenceDataFieldType inputTransferenceDataFieldType = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("QueryChanged(IsEnabledMessage=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(inputTransferenceDataFieldType);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            return i3 != 0 ? (iHashCode % 76) >>> this.ColorUtilsCompanion.hashCode() : (iHashCode * 31) + this.ColorUtilsCompanion.hashCode();
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 81;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i3 + 93;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 51 / 0;
            }
            return str;
        }

        public final InputTransferenceDataFieldType ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            InputTransferenceDataFieldType inputTransferenceDataFieldType = this.ColorUtilsCompanion;
            int i5 = i3 + 3;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return inputTransferenceDataFieldType;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r6 instanceof br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged) == true) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            r2 = r2 + 121;
            br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged.ColorUtils = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        
            r6 = (br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessage, r6.IsEnabledMessage) != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        
            if (r5.ColorUtilsCompanion == r6.ColorUtilsCompanion) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r2 = r2 + 43;
            br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged.ColorUtils = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged.ColorUtils
                int r1 = r1 + 69
                int r2 = r1 % 128
                br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 != 0) goto L16
                r1 = 47
                int r1 = r1 / r4
                if (r5 != r6) goto L20
                goto L18
            L16:
                if (r5 != r6) goto L20
            L18:
                int r2 = r2 + 43
                int r6 = r2 % 128
                br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged.ColorUtils = r6
                int r2 = r2 % r0
                return r3
            L20:
                boolean r1 = r6 instanceof br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged
                if (r1 == r3) goto L2c
                int r2 = r2 + 121
                int r6 = r2 % 128
                br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged.ColorUtils = r6
                int r2 = r2 % r0
                return r4
            L2c:
                br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent$QueryChanged r6 = (br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged) r6
                java.lang.String r0 = r5.IsEnabledMessage
                java.lang.String r1 = r6.IsEnabledMessage
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 != 0) goto L39
                return r4
            L39:
                br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceDataFieldType r0 = r5.ColorUtilsCompanion
                br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceDataFieldType r6 = r6.ColorUtilsCompanion
                if (r0 == r6) goto L40
                return r4
            L40:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent.QueryChanged.equals(java.lang.Object):boolean");
        }
    }

    public /* synthetic */ StepInputTransferenceDataIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
