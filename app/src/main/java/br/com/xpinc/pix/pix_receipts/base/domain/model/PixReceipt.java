package br.com.xpinc.pix.pix_receipts.base.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J^\u0010\u001b\u001a\u00020\u00002\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b%\u0010\u001fJ\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u0013J\u001d\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001d¢\u0006\u0004\b+\u0010,R)\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u0017R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b7\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceipt;", "Landroid/os/Parcelable;", "", "Lkotlin/Pair;", "", "data", "paymentDate", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/TransactionType;", "transactionType", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;", "purpose", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptStatus;", "status", "info", "<init>", "(Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/pix/pix_receipts/base/domain/model/TransactionType;Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptStatus;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/pix/pix_receipts/base/domain/model/TransactionType;", "component4", "()Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;", "component5", "()Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptStatus;", "component6", "copy", "(Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/pix/pix_receipts/base/domain/model/TransactionType;Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptStatus;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceipt;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getData", "Ljava/lang/String;", "getPaymentDate", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/TransactionType;", "getTransactionType", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;", "getPurpose", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptStatus;", "getStatus", "getInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixReceipt implements Parcelable {
    public static final Parcelable.Creator<PixReceipt> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private final List<Pair<String, String>> data;
    private final String info;
    private final String paymentDate;
    private final PixReceiptPurpose purpose;
    private final PixReceiptStatus status;
    private final TransactionType transactionType;

    public PixReceipt(List<Pair<String, String>> list, String str, TransactionType transactionType, PixReceiptPurpose pixReceiptPurpose, PixReceiptStatus pixReceiptStatus, String str2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(transactionType, "");
        Intrinsics.checkNotNullParameter(pixReceiptPurpose, "");
        Intrinsics.checkNotNullParameter(pixReceiptStatus, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.data = list;
        this.paymentDate = str;
        this.transactionType = transactionType;
        this.purpose = pixReceiptPurpose;
        this.status = pixReceiptStatus;
        this.info = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Iterator<Pair<String, String>> it;
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            List<Pair<String, String>> list = this.data;
            dest.writeInt(list.size());
            it = list.iterator();
            int i4 = 13 / 0;
        } else {
            List<Pair<String, String>> list2 = this.data;
            dest.writeInt(list2.size());
            it = list2.iterator();
        }
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        dest.writeString(this.paymentDate);
        dest.writeString(this.transactionType.name());
        dest.writeString(this.purpose.name());
        dest.writeString(this.status.name());
        dest.writeString(this.info);
        int i5 = FlutterError + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<Pair<String, String>> list = this.data;
        String str = this.paymentDate;
        TransactionType transactionType = this.transactionType;
        PixReceiptPurpose pixReceiptPurpose = this.purpose;
        PixReceiptStatus pixReceiptStatus = this.status;
        String str2 = this.info;
        StringBuilder sb = new StringBuilder("PixReceipt(data=");
        sb.append(list);
        sb.append(", paymentDate=");
        sb.append(str);
        sb.append(", transactionType=");
        sb.append(transactionType);
        sb.append(", purpose=");
        sb.append(pixReceiptPurpose);
        sb.append(", status=");
        sb.append(pixReceiptStatus);
        sb.append(", info=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.data.hashCode() * 31) + this.paymentDate.hashCode()) * 31) + this.transactionType.hashCode()) * 31) + this.purpose.hashCode()) * 31) + this.status.hashCode()) * 31) + this.info.hashCode();
        int i4 = FlutterError + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TransactionType getTransactionType() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.transactionType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixReceiptStatus getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        PixReceiptStatus pixReceiptStatus = this.status;
        int i4 = i3 + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return pixReceiptStatus;
        }
        obj.hashCode();
        throw null;
    }

    public final PixReceiptPurpose getPurpose() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixReceiptPurpose pixReceiptPurpose = this.purpose;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixReceiptPurpose;
    }

    public final String getPaymentDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.paymentDate;
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return str;
    }

    public final String getInfo() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.info;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<Pair<String, String>> getData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.data;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixReceipt)) {
            int i2 = ColorUtilsCompanion + 15;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixReceipt pixReceipt = (PixReceipt) other;
        if (!Intrinsics.areEqual(this.data, pixReceipt.data)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.paymentDate, pixReceipt.paymentDate)) {
            int i3 = ColorUtilsCompanion + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.transactionType != pixReceipt.transactionType) {
            int i5 = FlutterError + 61;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.purpose != pixReceipt.purpose) {
            int i7 = FlutterError + 99;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.status != pixReceipt.status) {
            return false;
        }
        if (Intrinsics.areEqual(this.info, pixReceipt.info)) {
            return true;
        }
        int i9 = ColorUtilsCompanion + 77;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return 0;
    }

    public final PixReceipt copy(List<Pair<String, String>> data, String paymentDate, TransactionType transactionType, PixReceiptPurpose purpose, PixReceiptStatus status, String info) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(data, "");
        Intrinsics.checkNotNullParameter(paymentDate, "");
        Intrinsics.checkNotNullParameter(transactionType, "");
        Intrinsics.checkNotNullParameter(purpose, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(info, "");
        PixReceipt pixReceipt = new PixReceipt(data, paymentDate, transactionType, purpose, status, info);
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixReceipt;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.info;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixReceiptStatus component5() {
        PixReceiptStatus pixReceiptStatus;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            pixReceiptStatus = this.status;
            int i4 = 43 / 0;
        } else {
            pixReceiptStatus = this.status;
        }
        int i5 = i3 + 63;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return pixReceiptStatus;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PixReceipt> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixReceipt[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 21;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            PixReceipt[] pixReceiptArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 != 0) {
                int i5 = 50 / 0;
            }
            return pixReceiptArrColorUtilsCompanion;
        }

        private static PixReceipt[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 123;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            PixReceipt[] pixReceiptArr = new PixReceipt[i];
            int i6 = i3 + 71;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return pixReceiptArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixReceipt createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PixReceipt pixReceiptFlutterError = FlutterError(parcel);
            int i4 = IsEnabledMessage + 95;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 85 / 0;
            }
            return pixReceiptFlutterError;
        }

        private static PixReceipt FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = IsEnabledMessage + 67;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 0;
            while (i5 != i2) {
                arrayList.add(parcel.readSerializable());
                i5++;
                int i6 = ColorUtils + 85;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            return new PixReceipt(arrayList, parcel.readString(), TransactionType.valueOf(parcel.readString()), PixReceiptPurpose.valueOf(parcel.readString()), PixReceiptStatus.valueOf(parcel.readString()), parcel.readString());
        }
    }

    public final PixReceiptPurpose component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PixReceiptPurpose pixReceiptPurpose = this.purpose;
        int i5 = i2 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return pixReceiptPurpose;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TransactionType component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        TransactionType transactionType = this.transactionType;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return transactionType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.paymentDate;
            int i4 = 99 / 0;
        } else {
            str = this.paymentDate;
        }
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<Pair<String, String>> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<Pair<String, String>> list = this.data;
        int i4 = i2 + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixReceipt copy$default(PixReceipt pixReceipt, List list, String str, TransactionType transactionType, PixReceiptPurpose pixReceiptPurpose, PixReceiptStatus pixReceiptStatus, String str2, int i, Object obj) {
        PixReceiptPurpose pixReceiptPurpose2;
        PixReceiptStatus pixReceiptStatus2;
        int i2 = 2 % 2;
        int i3 = FlutterError + 83;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        List list2 = (i3 % 2 == 0 || (i & 1) == 0) ? list : pixReceipt.data;
        String str3 = (i & 2) != 0 ? pixReceipt.paymentDate : str;
        TransactionType transactionType2 = (i & 4) != 0 ? pixReceipt.transactionType : transactionType;
        if ((i & 8) != 0) {
            int i5 = i4 + 23;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                PixReceiptPurpose pixReceiptPurpose3 = pixReceipt.purpose;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            pixReceiptPurpose2 = pixReceipt.purpose;
            int i6 = i4 + 3;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        } else {
            pixReceiptPurpose2 = pixReceiptPurpose;
        }
        if ((i & 16) != 0) {
            int i8 = FlutterError + 115;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            pixReceiptStatus2 = pixReceipt.status;
            if (i9 == 0) {
                int i10 = 90 / 0;
            }
        } else {
            pixReceiptStatus2 = pixReceiptStatus;
        }
        return pixReceipt.copy(list2, str3, transactionType2, pixReceiptPurpose2, pixReceiptStatus2, (i & 32) != 0 ? pixReceipt.info : str2);
    }

    static {
        int i = ColorUtils + 55;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
