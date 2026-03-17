package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation;

import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent;", "", "<init>", "()V", "GoToInputValueStep", "QueryChanged", "ConfirmButtonOnBottomSheetClicked", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent$ConfirmButtonOnBottomSheetClicked;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent$GoToInputValueStep;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent$QueryChanged;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StepInputAccountIntent {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent$GoToInputValueStep;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GoToInputValueStep extends StepInputAccountIntent {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToInputValueStep(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("GoToInputValueStep(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 65;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 51;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = ColorUtils + 61;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 54 / 0;
            }
            return iHashCode;
        }

        public final String IsEnabledMessage() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 3;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.FlutterError;
                int i4 = 46 / 0;
            } else {
                str = this.FlutterError;
            }
            int i5 = i2 + 55;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 91;
            ColorUtils = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof GoToInputValueStep)) {
                int i4 = i2 + 55;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((GoToInputValueStep) p0).FlutterError)) {
                return true;
            }
            int i6 = ColorUtils + 27;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
    }

    private StepInputAccountIntent() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent$QueryChanged;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class QueryChanged extends StepInputAccountIntent {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QueryChanged(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtilsCompanion = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("QueryChanged(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 3;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.ColorUtilsCompanion.hashCode();
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i3 = IsEnabledMessage + 55;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 89;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.ColorUtilsCompanion;
            int i4 = i3 + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 99;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof QueryChanged)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((QueryChanged) p0).ColorUtilsCompanion)) {
                return true;
            }
            int i4 = ColorUtils + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent$ConfirmButtonOnBottomSheetClicked;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountIntent;", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ConfirmButtonOnBottomSheetClicked extends StepInputAccountIntent {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final BeneficiaryInformation ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConfirmButtonOnBottomSheetClicked(BeneficiaryInformation beneficiaryInformation) {
            super(null);
            Intrinsics.checkNotNullParameter(beneficiaryInformation, "");
            this.ColorUtils = beneficiaryInformation;
        }

        public final String toString() {
            int i = 2 % 2;
            BeneficiaryInformation beneficiaryInformation = this.ColorUtils;
            StringBuilder sb = new StringBuilder("ConfirmButtonOnBottomSheetClicked(ColorUtils=");
            sb.append(beneficiaryInformation);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 76 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.ColorUtils.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtils.hashCode();
            int i3 = IsEnabledMessageCompanion + 49;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final BeneficiaryInformation ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            BeneficiaryInformation beneficiaryInformation = this.ColorUtils;
            int i5 = i3 + 107;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return beneficiaryInformation;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 113;
                ColorUtils = i5 % 128;
                return i5 % 2 != 0;
            }
            if (!(p0 instanceof ConfirmButtonOnBottomSheetClicked) || !Intrinsics.areEqual(this.ColorUtils, ((ConfirmButtonOnBottomSheetClicked) p0).ColorUtils)) {
                return false;
            }
            int i6 = ColorUtils + 123;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
    }

    public /* synthetic */ StepInputAccountIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
