package br.com.xpinc.finance.navigations.model.payment;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import java.util.Date;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V", "PayingCreditCardBill", "PayingBill", "Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentNavDirection$PayingBill;", "Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentNavDirection$PayingCreditCardBill;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ToPaymentNavDirection implements NavDirection {
    private ToPaymentNavDirection() {
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0014J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eJ\u001d\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0012R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentNavDirection$PayingCreditCardBill;", "Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentNavDirection;", "Landroid/os/Parcelable;", "", "barcode", "", "amountToBePaid", "Ljava/util/Date;", "dueDate", "", "flow", "<init>", "(Ljava/lang/String;DLjava/util/Date;I)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "()Ljava/util/Date;", "component4", "()I", "copy", "(Ljava/lang/String;DLjava/util/Date;I)Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentNavDirection$PayingCreditCardBill;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getBarcode", "D", "getAmountToBePaid", "Ljava/util/Date;", "getDueDate", "I", "getFlow"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PayingCreditCardBill extends ToPaymentNavDirection implements Parcelable {
        public static final Parcelable.Creator<PayingCreditCardBill> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        private final double amountToBePaid;
        private final String barcode;
        private final Date dueDate;
        private final int flow;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PayingCreditCardBill(String str, double d, Date date, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(date, "");
            this.barcode = str;
            this.amountToBePaid = d;
            this.dueDate = date;
            this.flow = i;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtils + 93;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.barcode);
            dest.writeDouble(this.amountToBePaid);
            dest.writeSerializable(this.dueDate);
            dest.writeInt(this.flow);
            int i4 = IsEnabledMessageCompanion + 97;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.barcode;
            double d = this.amountToBePaid;
            Date date = this.dueDate;
            int i2 = this.flow;
            StringBuilder sb = new StringBuilder("PayingCreditCardBill(barcode=");
            sb.append(str);
            sb.append(", amountToBePaid=");
            sb.append(d);
            sb.append(", dueDate=");
            sb.append(date);
            sb.append(", flow=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtils + 39;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((this.barcode.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.amountToBePaid)) * 31) + this.dueDate.hashCode()) * 31) + this.flow;
            int i4 = ColorUtils + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final int getFlow() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this.flow;
            int i5 = i3 + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final Date getDueDate() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.dueDate;
            }
            throw null;
        }

        public final String getBarcode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.barcode;
            }
            throw null;
        }

        public final double getAmountToBePaid() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 23;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.amountToBePaid;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PayingCreditCardBill)) {
                int i2 = IsEnabledMessageCompanion + 33;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            PayingCreditCardBill payingCreditCardBill = (PayingCreditCardBill) other;
            if (!Intrinsics.areEqual(this.barcode, payingCreditCardBill.barcode)) {
                int i4 = ColorUtils + 119;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Double.compare(this.amountToBePaid, payingCreditCardBill.amountToBePaid) == 0) {
                if (Intrinsics.areEqual(this.dueDate, payingCreditCardBill.dueDate)) {
                    return this.flow == payingCreditCardBill.flow;
                }
                int i6 = ColorUtils + 87;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = IsEnabledMessageCompanion;
            int i9 = i8 + 45;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            int i11 = i8 + 33;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        public final PayingCreditCardBill copy(String barcode, double amountToBePaid, Date dueDate, int flow) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(barcode, "");
            Intrinsics.checkNotNullParameter(dueDate, "");
            PayingCreditCardBill payingCreditCardBill = new PayingCreditCardBill(barcode, amountToBePaid, dueDate, flow);
            int i2 = ColorUtils + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return payingCreditCardBill;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PayingCreditCardBill> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ PayingCreditCardBill[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PayingCreditCardBill[] payingCreditCardBillArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i5 = IsEnabledMessage + 83;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return payingCreditCardBillArrColorUtilsCompanion;
                }
                throw null;
            }

            private static PayingCreditCardBill[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 9;
                int i4 = i3 % 128;
                IsEnabledMessage = i4;
                int i5 = i3 % 2;
                PayingCreditCardBill[] payingCreditCardBillArr = new PayingCreditCardBill[i];
                int i6 = i4 + 3;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return payingCreditCardBillArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ PayingCreditCardBill createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 65;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtilsCompanion(parcel);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                PayingCreditCardBill payingCreditCardBillColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i3 = IsEnabledMessage + 91;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return payingCreditCardBillColorUtilsCompanion;
            }

            private static PayingCreditCardBill ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                PayingCreditCardBill payingCreditCardBill = new PayingCreditCardBill(parcel.readString(), parcel.readDouble(), (Date) parcel.readSerializable(), parcel.readInt());
                int i2 = IsEnabledMessage + 45;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return payingCreditCardBill;
            }
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.flow;
            if (i3 != 0) {
                int i5 = 57 / 0;
            }
            return i4;
        }

        public final Date component3() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 93;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Date date = this.dueDate;
            int i5 = i2 + 89;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return date;
        }

        public final double component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 41;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.amountToBePaid;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 117;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.barcode;
                int i4 = 52 / 0;
            } else {
                str = this.barcode;
            }
            int i5 = i2 + 115;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ PayingCreditCardBill copy$default(PayingCreditCardBill payingCreditCardBill, String str, double d, Date date, int i, int i2, Object obj) {
            int i3 = 2 % 2;
            if ((i2 & 1) != 0) {
                str = payingCreditCardBill.barcode;
            }
            String str2 = str;
            if ((i2 & 2) != 0) {
                int i4 = IsEnabledMessageCompanion + 105;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                d = payingCreditCardBill.amountToBePaid;
            }
            double d2 = d;
            if ((i2 & 4) != 0) {
                int i6 = IsEnabledMessageCompanion + 77;
                int i7 = i6 % 128;
                ColorUtils = i7;
                if (i6 % 2 == 0) {
                    Date date2 = payingCreditCardBill.dueDate;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                date = payingCreditCardBill.dueDate;
                int i8 = i7 + 65;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
            Date date3 = date;
            if ((i2 & 8) != 0) {
                i = payingCreditCardBill.flow;
            }
            return payingCreditCardBill.copy(str2, d2, date3, i);
        }

        static {
            int i = IsEnabledMessage + 21;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\nJ\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentNavDirection$PayingBill;", "Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentNavDirection;", "Landroid/os/Parcelable;", "", "barcode", "Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "paymentFlowType", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;)Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentNavDirection$PayingBill;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getBarcode", "Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "getPaymentFlowType"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PayingBill extends ToPaymentNavDirection implements Parcelable {
        public static final Parcelable.Creator<PayingBill> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String barcode;
        private final PaymentFlowType paymentFlowType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PayingBill(String str, PaymentFlowType paymentFlowType) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(paymentFlowType, "");
            this.barcode = str;
            this.paymentFlowType = paymentFlowType;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtils + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            Intrinsics.checkNotNullParameter(dest, "");
            if (i3 != 0) {
                dest.writeString(this.barcode);
                dest.writeString(this.paymentFlowType.name());
                obj.hashCode();
                throw null;
            }
            dest.writeString(this.barcode);
            dest.writeString(this.paymentFlowType.name());
            int i4 = IsEnabledMessage + 35;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.barcode;
            PaymentFlowType paymentFlowType = this.paymentFlowType;
            StringBuilder sb = new StringBuilder("PayingBill(barcode=");
            sb.append(str);
            sb.append(", paymentFlowType=");
            sb.append(paymentFlowType);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.barcode.hashCode() * 31) + this.paymentFlowType.hashCode();
            int i4 = ColorUtils + 99;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final PaymentFlowType getPaymentFlowType() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PaymentFlowType paymentFlowType = this.paymentFlowType;
            if (i3 == 0) {
                int i4 = 48 / 0;
            }
            return paymentFlowType;
        }

        public final String getBarcode() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 47;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.barcode;
            int i4 = i2 + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PayingBill)) {
                int i2 = IsEnabledMessage + 71;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0;
            }
            PayingBill payingBill = (PayingBill) other;
            if (!Intrinsics.areEqual(this.barcode, payingBill.barcode)) {
                int i3 = IsEnabledMessage + 73;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (this.paymentFlowType != payingBill.paymentFlowType) {
                int i5 = ColorUtils + 3;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            int i7 = IsEnabledMessage + 47;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PayingBill> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ PayingBill[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PayingBill[] payingBillArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return payingBillArrIsEnabledMessage;
            }

            private static PayingBill[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                PayingBill[] payingBillArr = new PayingBill[i];
                int i6 = i4 + 17;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return payingBillArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ PayingBill createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                PayingBill payingBillColorUtils = ColorUtils(parcel);
                int i4 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return payingBillColorUtils;
                }
                throw null;
            }

            private static PayingBill ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                PayingBill payingBill = new PayingBill(parcel.readString(), PaymentFlowType.valueOf(parcel.readString()));
                int i2 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return payingBill;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        public final PayingBill copy(String barcode, PaymentFlowType paymentFlowType) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(barcode, "");
            Intrinsics.checkNotNullParameter(paymentFlowType, "");
            PayingBill payingBill = new PayingBill(barcode, paymentFlowType);
            int i2 = IsEnabledMessage + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return payingBill;
        }

        public final PaymentFlowType component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 67;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            PaymentFlowType paymentFlowType = this.paymentFlowType;
            int i5 = i3 + 105;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return paymentFlowType;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 13;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.barcode;
            int i5 = i3 + 69;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ PayingBill copy$default(PayingBill payingBill, String str, PaymentFlowType paymentFlowType, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 37;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 7;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    String str2 = payingBill.barcode;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str = payingBill.barcode;
            }
            if ((i & 2) != 0) {
                int i7 = i3 + 57;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                paymentFlowType = payingBill.paymentFlowType;
            }
            return payingBill.copy(str, paymentFlowType);
        }

        static {
            int i = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ ToPaymentNavDirection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
