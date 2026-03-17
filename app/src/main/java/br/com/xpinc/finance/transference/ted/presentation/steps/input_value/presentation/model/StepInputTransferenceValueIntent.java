package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "", "<init>", "()V", "DuplicityBottomSheet", "LimitsBottomSheet", "OverdraftBottomSheet", "ValueChanged", "DateToggleChecked", "DateSelected", "OpenDatePicker", "GoToSummary", "RetryClicked", "ChangeLimitClicked", "CheckLimitClicked", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$ChangeLimitClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$CheckLimitClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateSelected;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateToggleChecked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$GoToSummary;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OpenDatePicker;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OverdraftBottomSheet;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$RetryClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$ValueChanged;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StepInputTransferenceValueIntent {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V", "ContinueAnywayClicked", "CancelClicked", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet$CancelClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet$ContinueAnywayClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class DuplicityBottomSheet extends StepInputTransferenceValueIntent {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet$ContinueAnywayClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ContinueAnywayClicked extends DuplicityBottomSheet {
            private static int ColorUtils = 1;
            public static final ContinueAnywayClicked INSTANCE = new ContinueAnywayClicked();
            private static int IsEnabledMessageCompanion;

            private ContinueAnywayClicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 41;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 54 / 0;
                }
            }
        }

        private DuplicityBottomSheet() {
            super(null);
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet$CancelClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class CancelClicked extends DuplicityBottomSheet {
            private static int FlutterError = 0;
            public static final CancelClicked INSTANCE = new CancelClicked();
            private static int IsEnabledMessage = 1;

            private CancelClicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 11;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 85 / 0;
                }
            }
        }

        public /* synthetic */ DuplicityBottomSheet(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private StepInputTransferenceValueIntent() {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V", "AdjustValueClicked", "ChangeDateClicked", "RaiseValueLaterClicked", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet$AdjustValueClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet$ChangeDateClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet$RaiseValueLaterClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class LimitsBottomSheet extends StepInputTransferenceValueIntent {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet$AdjustValueClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class AdjustValueClicked extends LimitsBottomSheet {
            private static int FlutterError = 0;
            public static final AdjustValueClicked INSTANCE = new AdjustValueClicked();
            private static int IsEnabledMessageCompanion = 1;

            private AdjustValueClicked() {
                super(null);
            }

            static {
                int i = FlutterError + 17;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 72 / 0;
                }
            }
        }

        private LimitsBottomSheet() {
            super(null);
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet$ChangeDateClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ChangeDateClicked extends LimitsBottomSheet {
            private static int ColorUtilsCompanion = 1;
            public static final ChangeDateClicked INSTANCE = new ChangeDateClicked();
            private static int IsEnabledMessageCompanion;

            private ChangeDateClicked() {
                super(null);
            }

            static {
                int i = ColorUtilsCompanion + 53;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet$RaiseValueLaterClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$LimitsBottomSheet;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class RaiseValueLaterClicked extends LimitsBottomSheet {
            private static int FlutterError = 1;
            public static final RaiseValueLaterClicked INSTANCE = new RaiseValueLaterClicked();
            private static int IsEnabledMessageCompanion;

            private RaiseValueLaterClicked() {
                super(null);
            }

            static {
                int i = FlutterError + 35;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        public /* synthetic */ LimitsBottomSheet(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OverdraftBottomSheet;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V", "DepositClicked", "ContinueClicked", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OverdraftBottomSheet$ContinueClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OverdraftBottomSheet$DepositClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class OverdraftBottomSheet extends StepInputTransferenceValueIntent {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OverdraftBottomSheet$DepositClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OverdraftBottomSheet;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class DepositClicked extends OverdraftBottomSheet {
            public static final DepositClicked INSTANCE = new DepositClicked();
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private DepositClicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 53;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 41 / 0;
                }
            }
        }

        private OverdraftBottomSheet() {
            super(null);
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OverdraftBottomSheet$ContinueClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OverdraftBottomSheet;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ContinueClicked extends OverdraftBottomSheet {
            private static int FlutterError = 0;
            public static final ContinueClicked INSTANCE = new ContinueClicked();
            private static int IsEnabledMessageCompanion = 1;

            private ContinueClicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 43;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        }

        public /* synthetic */ OverdraftBottomSheet(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$ValueChanged;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "", "typedValue", "<init>", "(D)V", "component1", "()D", "copy", "(D)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$ValueChanged;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getTypedValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ValueChanged extends StepInputTransferenceValueIntent {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final double typedValue;

        public ValueChanged(double d) {
            super(null);
            this.typedValue = d;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this.typedValue;
            StringBuilder sb = new StringBuilder("ValueChanged(typedValue=");
            sb.append(d);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.typedValue);
            int i4 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return iM;
            }
            throw null;
        }

        public final double getTypedValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 31;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            double d = this.typedValue;
            int i5 = i2 + 119;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return d;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r8 instanceof br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged) != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (java.lang.Double.compare(r7.typedValue, ((br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged) r8).typedValue) == 0) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r7 == r8) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r7 == r8) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r2 = r2 + 33;
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessageCompanion = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r8) {
            /*
                r7 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessageCompanion
                int r1 = r1 + 101
                int r2 = r1 % 128
                br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessage = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L16
                r1 = 16
                int r1 = r1 / r4
                if (r7 != r8) goto L20
                goto L18
            L16:
                if (r7 != r8) goto L20
            L18:
                int r2 = r2 + 33
                int r8 = r2 % 128
                br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessageCompanion = r8
                int r2 = r2 % r0
                return r3
            L20:
                boolean r0 = r8 instanceof br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged
                if (r0 != 0) goto L25
                return r4
            L25:
                br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent$ValueChanged r8 = (br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged) r8
                double r0 = r7.typedValue
                double r5 = r8.typedValue
                int r8 = java.lang.Double.compare(r0, r5)
                if (r8 == 0) goto L32
                return r4
            L32:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.equals(java.lang.Object):boolean");
        }

        public final ValueChanged copy(double typedValue) {
            int i = 2 % 2;
            ValueChanged valueChanged = new ValueChanged(typedValue);
            int i2 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return valueChanged;
        }

        public final double component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.typedValue;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ValueChanged copy$default(ValueChanged valueChanged, double d, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 87;
            IsEnabledMessage = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
                int i6 = i3 + 17;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    double d2 = valueChanged.typedValue;
                    throw null;
                }
                d = valueChanged.typedValue;
            }
            return valueChanged.copy(d);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateToggleChecked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "", "isEnabled", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateToggleChecked;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DateToggleChecked extends StepInputTransferenceValueIntent {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final boolean isEnabled;

        public DateToggleChecked(boolean z) {
            super(null);
            this.isEnabled = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.isEnabled;
            StringBuilder sb = new StringBuilder("DateToggleChecked(isEnabled=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final boolean isEnabled() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.isEnabled;
            int i5 = i3 + 99;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
            if (i3 != 0) {
                int i4 = 29 / 0;
            }
            return iM;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i2 % 128;
                return !(i2 % 2 != 0);
            }
            if (other instanceof DateToggleChecked) {
                if (this.isEnabled == ((DateToggleChecked) other).isEnabled) {
                    return true;
                }
                int i3 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            int i5 = IsEnabledMessageCompanion + 1;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 75;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final DateToggleChecked copy(boolean isEnabled) {
            int i = 2 % 2;
            DateToggleChecked dateToggleChecked = new DateToggleChecked(isEnabled);
            int i2 = IsEnabledMessageCompanion + 123;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return dateToggleChecked;
            }
            throw null;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 51;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            boolean z = this.isEnabled;
            int i4 = i2 + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        public static /* synthetic */ DateToggleChecked copy$default(DateToggleChecked dateToggleChecked, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 27;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i & 1;
            if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
                z = dateToggleChecked.isEnabled;
                int i6 = i4 + 81;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            DateToggleChecked dateToggleCheckedCopy = dateToggleChecked.copy(z);
            int i8 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return dateToggleCheckedCopy;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateSelected;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "Ljava/util/Date;", "date", "<init>", "(Ljava/util/Date;)V", "component1", "()Ljava/util/Date;", "copy", "(Ljava/util/Date;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateSelected;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/Date;", "getDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DateSelected extends StepInputTransferenceValueIntent {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final Date date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DateSelected(Date date) {
            super(null);
            Intrinsics.checkNotNullParameter(date, "");
            this.date = date;
        }

        public final String toString() {
            int i = 2 % 2;
            Date date = this.date;
            StringBuilder sb = new StringBuilder("DateSelected(date=");
            sb.append(date);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.date.hashCode();
            int i4 = ColorUtils + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final Date getDate() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 53;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            Date date = this.date;
            int i4 = i3 + 99;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return date;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 5;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(!(other instanceof DateSelected))) {
                return Intrinsics.areEqual(this.date, ((DateSelected) other).date);
            }
            int i4 = ColorUtils;
            int i5 = i4 + 61;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 93;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final DateSelected copy(Date date) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(date, "");
            DateSelected dateSelected = new DateSelected(date);
            int i2 = IsEnabledMessage + 119;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return dateSelected;
            }
            throw null;
        }

        public final Date component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 49;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            Date date = this.date;
            int i5 = i3 + 59;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return date;
        }

        public static /* synthetic */ DateSelected copy$default(DateSelected dateSelected, Date date, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 97;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i & 1;
            if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
                int i6 = i4 + 105;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                date = dateSelected.date;
                if (i7 == 0) {
                    int i8 = 87 / 0;
                }
            }
            return dateSelected.copy(date);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OpenDatePicker;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OpenDatePicker extends StepInputTransferenceValueIntent {
        public static final OpenDatePicker INSTANCE = new OpenDatePicker();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private OpenDatePicker() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 115;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 33 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$GoToSummary;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GoToSummary extends StepInputTransferenceValueIntent {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final GoToSummary INSTANCE = new GoToSummary();

        private GoToSummary() {
            super(null);
        }

        static {
            int i = FlutterError + 85;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$RetryClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RetryClicked extends StepInputTransferenceValueIntent {
        private static int FlutterError = 0;
        public static final RetryClicked INSTANCE = new RetryClicked();
        private static int IsEnabledMessage = 1;

        private RetryClicked() {
            super(null);
        }

        static {
            int i = FlutterError + 19;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$ChangeLimitClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChangeLimitClicked extends StepInputTransferenceValueIntent {
        private static int ColorUtils = 0;
        public static final ChangeLimitClicked INSTANCE = new ChangeLimitClicked();
        private static int IsEnabledMessageCompanion = 1;

        private ChangeLimitClicked() {
            super(null);
        }

        static {
            int i = ColorUtils + 103;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$CheckLimitClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CheckLimitClicked extends StepInputTransferenceValueIntent {
        private static int ColorUtilsCompanion = 1;
        public static final CheckLimitClicked INSTANCE = new CheckLimitClicked();
        private static int IsEnabledMessageCompanion;

        private CheckLimitClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StepInputTransferenceValueIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
