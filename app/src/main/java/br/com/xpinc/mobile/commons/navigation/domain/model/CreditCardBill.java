package br.com.xpinc.mobile.commons.navigation.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.digitalaccount.XpDigitalAccountPaymentFlow;
import java.util.Date;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/domain/model/CreditCardBill;", "Landroid/os/Parcelable;", "", "amountToBePaid", "Ljava/util/Date;", "dueDate", "Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/XpDigitalAccountPaymentFlow;", "flow", "<init>", "(DLjava/util/Date;Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/XpDigitalAccountPaymentFlow;)V", "component1", "()D", "component2", "()Ljava/util/Date;", "component3", "()Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/XpDigitalAccountPaymentFlow;", "copy", "(DLjava/util/Date;Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/XpDigitalAccountPaymentFlow;)Lbr/com/xpinc/mobile/commons/navigation/domain/model/CreditCardBill;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getAmountToBePaid", "Ljava/util/Date;", "getDueDate", "Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/XpDigitalAccountPaymentFlow;", "getFlow"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreditCardBill implements Parcelable {
    public static final Parcelable.Creator<CreditCardBill> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final double amountToBePaid;
    private final Date dueDate;
    private final XpDigitalAccountPaymentFlow flow;

    public CreditCardBill(double d, Date date, XpDigitalAccountPaymentFlow xpDigitalAccountPaymentFlow) {
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(xpDigitalAccountPaymentFlow, "");
        this.amountToBePaid = d;
        this.dueDate = date;
        this.flow = xpDigitalAccountPaymentFlow;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CreditCardBill(double d, Date date, XpDigitalAccountPaymentFlow xpDigitalAccountPaymentFlow, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError + 45;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                xpDigitalAccountPaymentFlow = XpDigitalAccountPaymentFlow.ColorUtils;
                int i3 = IsEnabledMessage + 109;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } else {
                XpDigitalAccountPaymentFlow xpDigitalAccountPaymentFlow2 = XpDigitalAccountPaymentFlow.ColorUtils;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        this(d, date, xpDigitalAccountPaymentFlow);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeDouble(this.amountToBePaid);
            dest.writeSerializable(this.dueDate);
            dest.writeString(this.flow.name());
            int i4 = 35 / 0;
        } else {
            dest.writeDouble(this.amountToBePaid);
            dest.writeSerializable(this.dueDate);
            dest.writeString(this.flow.name());
        }
        int i5 = IsEnabledMessage + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 61 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.amountToBePaid;
        Date date = this.dueDate;
        XpDigitalAccountPaymentFlow xpDigitalAccountPaymentFlow = this.flow;
        StringBuilder sb = new StringBuilder("CreditCardBill(amountToBePaid=");
        sb.append(d);
        sb.append(", dueDate=");
        sb.append(date);
        sb.append(", flow=");
        sb.append(xpDigitalAccountPaymentFlow);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 != 0 ? (((UByte$$ExternalSyntheticBackport0.m(this.amountToBePaid) * 56) >>> this.dueDate.hashCode()) * 124) / this.flow.hashCode() : (((UByte$$ExternalSyntheticBackport0.m(this.amountToBePaid) * 31) + this.dueDate.hashCode()) * 31) + this.flow.hashCode();
    }

    public final XpDigitalAccountPaymentFlow getFlow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        XpDigitalAccountPaymentFlow xpDigitalAccountPaymentFlow = this.flow;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return xpDigitalAccountPaymentFlow;
        }
        throw null;
    }

    public final Date getDueDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Date date = this.dueDate;
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return date;
    }

    public final double getAmountToBePaid() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.amountToBePaid;
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r9 instanceof br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r9 = (br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (java.lang.Double.compare(r8.amountToBePaid, r9.amountToBePaid) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        r9 = br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.IsEnabledMessage + 57;
        br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.FlutterError = r9 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if ((r9 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8.dueDate, r9.dueDate) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r8.flow == r9.flow) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        r9 = br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.FlutterError;
        r1 = r9 + 87;
        br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
        r9 = r9 + 109;
        br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.IsEnabledMessage = r9 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if ((r9 % 2) != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r8 == r9) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r8 == r9) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.IsEnabledMessage
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 71
            int r1 = r1 / r3
            if (r8 != r9) goto L19
            goto L18
        L16:
            if (r8 != r9) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r9 instanceof br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill r9 = (br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill) r9
            double r4 = r8.amountToBePaid
            double r6 = r9.amountToBePaid
            int r1 = java.lang.Double.compare(r4, r6)
            r4 = 0
            if (r1 == 0) goto L38
            int r9 = br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.IsEnabledMessage
            int r9 = r9 + 57
            int r1 = r9 % 128
            br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.FlutterError = r1
            int r9 = r9 % r0
            if (r9 == 0) goto L37
            return r3
        L37:
            throw r4
        L38:
            java.util.Date r1 = r8.dueDate
            java.util.Date r5 = r9.dueDate
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r1 != 0) goto L43
            return r3
        L43:
            br.com.xpinc.mobile.commons.navigation.digitalaccount.XpDigitalAccountPaymentFlow r1 = r8.flow
            br.com.xpinc.mobile.commons.navigation.digitalaccount.XpDigitalAccountPaymentFlow r9 = r9.flow
            if (r1 == r9) goto L5d
            int r9 = br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.FlutterError
            int r1 = r9 + 87
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.IsEnabledMessage = r2
            int r1 = r1 % r0
            int r9 = r9 + 109
            int r1 = r9 % 128
            br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.IsEnabledMessage = r1
            int r9 = r9 % r0
            if (r9 != 0) goto L5c
            return r3
        L5c:
            throw r4
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.navigation.domain.model.CreditCardBill.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CreditCardBill> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CreditCardBill[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 57;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                IsEnabledMessageCompanion(i);
                throw null;
            }
            CreditCardBill[] creditCardBillArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return creditCardBillArrIsEnabledMessageCompanion;
        }

        private static CreditCardBill[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 65;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            CreditCardBill[] creditCardBillArr = new CreditCardBill[i];
            int i6 = i3 + 59;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return creditCardBillArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CreditCardBill createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessage(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            CreditCardBill creditCardBillIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return creditCardBillIsEnabledMessage;
        }

        private static CreditCardBill IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            CreditCardBill creditCardBill = new CreditCardBill(parcel.readDouble(), (Date) parcel.readSerializable(), XpDigitalAccountPaymentFlow.valueOf(parcel.readString()));
            int i2 = IsEnabledMessageCompanion + 37;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 64 / 0;
            }
            return creditCardBill;
        }
    }

    public final CreditCardBill copy(double amountToBePaid, Date dueDate, XpDigitalAccountPaymentFlow flow) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dueDate, "");
        Intrinsics.checkNotNullParameter(flow, "");
        CreditCardBill creditCardBill = new CreditCardBill(amountToBePaid, dueDate, flow);
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return creditCardBill;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XpDigitalAccountPaymentFlow component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        XpDigitalAccountPaymentFlow xpDigitalAccountPaymentFlow = this.flow;
        int i4 = i2 + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return xpDigitalAccountPaymentFlow;
    }

    public final Date component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dueDate;
        }
        throw null;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.amountToBePaid;
        int i4 = i2 + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
        return d;
    }

    public static /* synthetic */ CreditCardBill copy$default(CreditCardBill creditCardBill, double d, Date date, XpDigitalAccountPaymentFlow xpDigitalAccountPaymentFlow, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            d = creditCardBill.amountToBePaid;
            int i3 = IsEnabledMessage + 45;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 41;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                Date date2 = creditCardBill.dueDate;
                obj2.hashCode();
                throw null;
            }
            date = creditCardBill.dueDate;
        }
        if ((i & 4) != 0) {
            int i6 = FlutterError + 39;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                XpDigitalAccountPaymentFlow xpDigitalAccountPaymentFlow2 = creditCardBill.flow;
                obj2.hashCode();
                throw null;
            }
            xpDigitalAccountPaymentFlow = creditCardBill.flow;
        }
        return creditCardBill.copy(d, date, xpDigitalAccountPaymentFlow);
    }

    static {
        int i = ColorUtilsCompanion + 37;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
