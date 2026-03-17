package br.com.xpinc.finance.transference.receipt.expanded.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "receiptVO", "", "startsReceiptShared", "<init>", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;Z)V", "component1", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "component2", "()Z", "copy", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;Z)Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "getReceiptVO", "Z", "getStartsReceiptShared"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferReceiptInformation implements Parcelable {
    public static final Parcelable.Creator<TransferReceiptInformation> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ReceiptVO receiptVO;
    private final boolean startsReceiptShared;

    public TransferReceiptInformation(ReceiptVO receiptVO, boolean z) {
        Intrinsics.checkNotNullParameter(receiptVO, "");
        this.receiptVO = receiptVO;
        this.startsReceiptShared = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeParcelable(this.receiptVO, flags);
            dest.writeInt(this.startsReceiptShared ? 1 : 0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        dest.writeParcelable(this.receiptVO, flags);
        dest.writeInt(this.startsReceiptShared ? 1 : 0);
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 27 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        ReceiptVO receiptVO = this.receiptVO;
        boolean z = this.startsReceiptShared;
        StringBuilder sb = new StringBuilder("TransferReceiptInformation(receiptVO=");
        sb.append(receiptVO);
        sb.append(", startsReceiptShared=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.receiptVO.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.startsReceiptShared);
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean getStartsReceiptShared() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.startsReceiptShared;
        int i4 = i3 + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final ReceiptVO getReceiptVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ReceiptVO receiptVO = this.receiptVO;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return receiptVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TransferReceiptInformation)) {
            int i4 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        TransferReceiptInformation transferReceiptInformation = (TransferReceiptInformation) other;
        if (!Intrinsics.areEqual(this.receiptVO, transferReceiptInformation.receiptVO)) {
            int i5 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (this.startsReceiptShared == transferReceiptInformation.startsReceiptShared) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TransferReceiptInformation> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TransferReceiptInformation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 61;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            TransferReceiptInformation[] transferReceiptInformationArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 == 0) {
                int i5 = 98 / 0;
            }
            return transferReceiptInformationArrColorUtilsCompanion;
        }

        private static TransferReceiptInformation[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 79;
            int i4 = i3 % 128;
            ColorUtils = i4;
            TransferReceiptInformation[] transferReceiptInformationArr = new TransferReceiptInformation[i];
            if (i3 % 2 != 0) {
                int i5 = 38 / 0;
            }
            int i6 = i4 + 103;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 11 / 0;
            }
            return transferReceiptInformationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TransferReceiptInformation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return ColorUtilsCompanion(parcel);
            }
            ColorUtilsCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static TransferReceiptInformation ColorUtilsCompanion(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ReceiptVO receiptVO = (ReceiptVO) parcel.readParcelable(TransferReceiptInformation.class.getClassLoader());
            if (parcel.readInt() != 0) {
                int i2 = ColorUtils + 57;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                z = true;
            } else {
                z = false;
            }
            TransferReceiptInformation transferReceiptInformation = new TransferReceiptInformation(receiptVO, z);
            int i4 = ColorUtils + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return transferReceiptInformation;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public final TransferReceiptInformation copy(ReceiptVO receiptVO, boolean startsReceiptShared) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(receiptVO, "");
        TransferReceiptInformation transferReceiptInformation = new TransferReceiptInformation(receiptVO, startsReceiptShared);
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return transferReceiptInformation;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.startsReceiptShared;
        int i4 = i2 + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final ReceiptVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVO receiptVO = this.receiptVO;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return receiptVO;
    }

    public static /* synthetic */ TransferReceiptInformation copy$default(TransferReceiptInformation transferReceiptInformation, ReceiptVO receiptVO, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            receiptVO = transferReceiptInformation.receiptVO;
            int i3 = IsEnabledMessageCompanion + 1;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 73;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                z = transferReceiptInformation.startsReceiptShared;
                int i6 = 40 / 0;
            } else {
                z = transferReceiptInformation.startsReceiptShared;
            }
        }
        return transferReceiptInformation.copy(receiptVO, z);
    }

    static {
        int i = FlutterError + 19;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
