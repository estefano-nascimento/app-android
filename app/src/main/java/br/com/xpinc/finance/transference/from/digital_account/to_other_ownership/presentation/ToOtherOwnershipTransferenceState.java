package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState;", "", "<init>", "()V", "OnThirdPartyTransferSuccess", "OnThirdPartyTransferError", "OnOtpPlaceholder", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState$OnOtpPlaceholder;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState$OnThirdPartyTransferError;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState$OnThirdPartyTransferSuccess;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ToOtherOwnershipTransferenceState {
    private ToOtherOwnershipTransferenceState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState$OnThirdPartyTransferSuccess;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "FlutterError", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnThirdPartyTransferSuccess extends ToOtherOwnershipTransferenceState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final ReceiptVO IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnThirdPartyTransferSuccess(ReceiptVO receiptVO) {
            super(null);
            Intrinsics.checkNotNullParameter(receiptVO, "");
            this.IsEnabledMessageCompanion = receiptVO;
        }

        public final String toString() {
            int i = 2 % 2;
            ReceiptVO receiptVO = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("OnThirdPartyTransferSuccess(IsEnabledMessageCompanion=");
            sb.append(receiptVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 57;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ReceiptVO receiptVO = this.IsEnabledMessageCompanion;
            if (i3 == 0) {
                return receiptVO.hashCode();
            }
            receiptVO.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ReceiptVO FlutterError() {
            int i = 2 % 2;
            int i2 = FlutterError + 11;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            ReceiptVO receiptVO = this.IsEnabledMessageCompanion;
            int i5 = i3 + 37;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 39 / 0;
            }
            return receiptVO;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess) != false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r1 = r1 + 121;
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess.FlutterError = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            if ((r1 % 2) == 0) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, ((br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess) r6).IsEnabledMessageCompanion) != false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        
            r6 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess.FlutterError + 41;
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess.IsEnabledMessageCompanion = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        
            if ((r6 % 2) == 0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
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
                int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess.IsEnabledMessageCompanion
                int r2 = r1 + 79
                int r3 = r2 % 128
                br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess.FlutterError = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L16
                r2 = 92
                int r2 = r2 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r2 = r6 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess
                if (r2 != 0) goto L28
                int r1 = r1 + 121
                int r6 = r1 % 128
                br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess.FlutterError = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L27
                return r3
            L27:
                return r4
            L28:
                br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState$OnThirdPartyTransferSuccess r6 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess) r6
                br.com.xpinc.financecomponenents.success.model.ReceiptVO r1 = r5.IsEnabledMessageCompanion
                br.com.xpinc.financecomponenents.success.model.ReceiptVO r6 = r6.IsEnabledMessageCompanion
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L42
                int r6 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess.FlutterError
                int r6 = r6 + 41
                int r1 = r6 % 128
                br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L40
                return r4
            L40:
                r6 = 0
                throw r6
            L42:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess.equals(java.lang.Object):boolean");
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState$OnThirdPartyTransferError;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnThirdPartyTransferError extends ToOtherOwnershipTransferenceState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnThirdPartyTransferError(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("OnThirdPartyTransferError(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 125;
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
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 27;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof OnThirdPartyTransferError)) {
                int i2 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!Intrinsics.areEqual(this.ColorUtils, ((OnThirdPartyTransferError) p0).ColorUtils)) {
                return false;
            }
            int i3 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState$OnOtpPlaceholder;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceState;", "", "p0", "<init>", "(J)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "J", "ColorUtilsCompanion", "()J", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnOtpPlaceholder extends ToOtherOwnershipTransferenceState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final long IsEnabledMessageCompanion;

        public OnOtpPlaceholder(long j) {
            super(null);
            this.IsEnabledMessageCompanion = j;
        }

        public final String toString() {
            int i = 2 % 2;
            long j = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("OnOtpPlaceholder(IsEnabledMessageCompanion=");
            sb.append(j);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 23;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 41;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
                obj.hashCode();
                throw null;
            }
            int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
            int i3 = ColorUtils + 93;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return iM;
            }
            throw null;
        }

        public final long ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 47;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            long j = this.IsEnabledMessageCompanion;
            int i4 = i3 + 59;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 59 / 0;
            }
            return j;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessage + 15;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(p0 instanceof OnOtpPlaceholder)) {
                int i3 = ColorUtils + 123;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (this.IsEnabledMessageCompanion != ((OnOtpPlaceholder) p0).IsEnabledMessageCompanion) {
                return false;
            }
            int i5 = IsEnabledMessage + 11;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ ToOtherOwnershipTransferenceState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
