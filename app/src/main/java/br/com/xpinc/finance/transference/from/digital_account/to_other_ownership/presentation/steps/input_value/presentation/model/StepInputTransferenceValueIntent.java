package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "", "<init>", "()V", "DuplicityBottomSheet", "ValueChanged", "DateToggleChecked", "DateSelected", "OpenDatePicker", "GoToSummary", "RetryClicked", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateSelected;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateToggleChecked;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$GoToSummary;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OpenDatePicker;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$RetryClicked;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$ValueChanged;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StepInputTransferenceValueIntent {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V", "ContinueAnywayClicked", "CancelClicked", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet$CancelClicked;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet$ContinueAnywayClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class DuplicityBottomSheet extends StepInputTransferenceValueIntent {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet$ContinueAnywayClicked;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ContinueAnywayClicked extends DuplicityBottomSheet {
            private static int ColorUtils = 0;
            public static final ContinueAnywayClicked INSTANCE = new ContinueAnywayClicked();
            private static int IsEnabledMessageCompanion = 1;

            private ContinueAnywayClicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 57;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }

        private DuplicityBottomSheet() {
            super(null);
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet$CancelClicked;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DuplicityBottomSheet;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class CancelClicked extends DuplicityBottomSheet {
            private static int FlutterError = 0;
            public static final CancelClicked INSTANCE = new CancelClicked();
            private static int IsEnabledMessageCompanion = 1;

            private CancelClicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 71;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        }

        public /* synthetic */ DuplicityBottomSheet(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private StepInputTransferenceValueIntent() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$ValueChanged;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "", "typedValue", "<init>", "(D)V", "component1", "()D", "copy", "(D)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$ValueChanged;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getTypedValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ValueChanged extends StepInputTransferenceValueIntent {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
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
            int i2 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.typedValue);
            int i4 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 88 / 0;
            }
            return iM;
        }

        public final double getTypedValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 117;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            double d = this.typedValue;
            int i5 = i2 + 35;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        
            r8 = 49 / 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        
            if ((!(r8 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged)) == false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        
            r2 = r2 + 97;
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessage = r2 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            if ((r2 % 2) != 0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            if (java.lang.Double.compare(r7.typedValue, ((br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged) r8).typedValue) == 0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r7 == r8) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r7 == r8) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r2 = r2 + 41;
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessage = r2 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if ((r2 % 2) != 0) goto L11;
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
                int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessage
                int r1 = r1 + 15
                int r2 = r1 % 128
                br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L16
                r1 = 25
                int r1 = r1 / r4
                if (r7 != r8) goto L25
                goto L18
            L16:
                if (r7 != r8) goto L25
            L18:
                int r2 = r2 + 41
                int r8 = r2 % 128
                br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessage = r8
                int r2 = r2 % r0
                if (r2 != 0) goto L24
                r8 = 49
                int r8 = r8 / r4
            L24:
                return r3
            L25:
                boolean r1 = r8 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged
                r1 = r1 ^ r3
                if (r1 == 0) goto L35
                int r2 = r2 + 97
                int r8 = r2 % 128
                br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.IsEnabledMessage = r8
                int r2 = r2 % r0
                if (r2 != 0) goto L34
                return r3
            L34:
                return r4
            L35:
                br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent$ValueChanged r8 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged) r8
                double r0 = r7.typedValue
                double r5 = r8.typedValue
                int r8 = java.lang.Double.compare(r0, r5)
                if (r8 == 0) goto L42
                return r4
            L42:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent.ValueChanged.equals(java.lang.Object):boolean");
        }

        public final ValueChanged copy(double typedValue) {
            int i = 2 % 2;
            ValueChanged valueChanged = new ValueChanged(typedValue);
            int i2 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return valueChanged;
        }

        public final double component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.typedValue;
            }
            throw null;
        }

        public static /* synthetic */ ValueChanged copy$default(ValueChanged valueChanged, double d, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 81;
            IsEnabledMessage = i3 % 128;
            int i4 = i & 1;
            if (i3 % 2 != 0 ? i4 != 0 : i4 != 0) {
                d = valueChanged.typedValue;
            }
            ValueChanged valueChangedCopy = valueChanged.copy(d);
            int i5 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return valueChangedCopy;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateToggleChecked;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "", "isEnabled", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateToggleChecked;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DateToggleChecked extends StepInputTransferenceValueIntent {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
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
            int i2 = IsEnabledMessage + 79;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final boolean isEnabled() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isEnabled;
            int i5 = i2 + 3;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
            int i4 = FlutterError + 45;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return iM;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 41;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i4 + 63;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(other instanceof DateToggleChecked)) {
                int i8 = i2 + 77;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (this.isEnabled == ((DateToggleChecked) other).isEnabled) {
                return true;
            }
            int i10 = i4 + 117;
            int i11 = i10 % 128;
            IsEnabledMessage = i11;
            int i12 = i10 % 2;
            int i13 = i11 + 1;
            FlutterError = i13 % 128;
            if (i13 % 2 == 0) {
                return false;
            }
            throw null;
        }

        public final DateToggleChecked copy(boolean isEnabled) {
            int i = 2 % 2;
            DateToggleChecked dateToggleChecked = new DateToggleChecked(isEnabled);
            int i2 = IsEnabledMessage + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return dateToggleChecked;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean z = this.isEnabled;
            int i4 = i3 + 9;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        public static /* synthetic */ DateToggleChecked copy$default(DateToggleChecked dateToggleChecked, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 35;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 95;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                z = dateToggleChecked.isEnabled;
            }
            DateToggleChecked dateToggleCheckedCopy = dateToggleChecked.copy(z);
            int i8 = IsEnabledMessage + 49;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 50 / 0;
            }
            return dateToggleCheckedCopy;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateSelected;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "Ljava/util/Date;", "date", "<init>", "(Ljava/util/Date;)V", "component1", "()Ljava/util/Date;", "copy", "(Ljava/util/Date;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$DateSelected;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/Date;", "getDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DateSelected extends StepInputTransferenceValueIntent {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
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
            int i2 = FlutterError + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                this.date.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.date.hashCode();
            int i3 = FlutterError + 87;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final Date getDate() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 103;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Date date = this.date;
            int i5 = i2 + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return date;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 111;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof DateSelected)) {
                int i4 = FlutterError + 93;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.date, ((DateSelected) other).date)) {
                return true;
            }
            int i6 = FlutterError + 11;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final DateSelected copy(Date date) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(date, "");
            DateSelected dateSelected = new DateSelected(date);
            int i2 = FlutterError + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return dateSelected;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Date component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 85;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.date;
            }
            throw null;
        }

        public static /* synthetic */ DateSelected copy$default(DateSelected dateSelected, Date date, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 31;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i & 1;
            if (i3 % 2 != 0 ? i5 != 0 : i5 != 0) {
                int i6 = i4 + 117;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                date = dateSelected.date;
                int i8 = i4 + 17;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            }
            return dateSelected.copy(date);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$OpenDatePicker;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OpenDatePicker extends StepInputTransferenceValueIntent {
        private static int FlutterError = 0;
        public static final OpenDatePicker INSTANCE = new OpenDatePicker();
        private static int IsEnabledMessageCompanion = 1;

        private OpenDatePicker() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 115;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$GoToSummary;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GoToSummary extends StepInputTransferenceValueIntent {
        private static int ColorUtilsCompanion = 1;
        public static final GoToSummary INSTANCE = new GoToSummary();
        private static int IsEnabledMessageCompanion;

        private GoToSummary() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent$RetryClicked;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RetryClicked extends StepInputTransferenceValueIntent {
        private static int ColorUtils = 0;
        public static final RetryClicked INSTANCE = new RetryClicked();
        private static int IsEnabledMessage = 1;

        private RetryClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 57;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StepInputTransferenceValueIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
