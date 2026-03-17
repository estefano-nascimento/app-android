package br.com.xpinc.pix.pix_receipts.base.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/base/domain/model/ReceiptInformation;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "pixReceipt", "", "startsReceiptShared", "<init>", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;Z)V", "component1", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "component2", "()Z", "copy", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;Z)Lbr/com/xpinc/pix/pix_receipts/base/domain/model/ReceiptInformation;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "getPixReceipt", "Z", "getStartsReceiptShared"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptInformation implements Parcelable {
    public static final Parcelable.Creator<ReceiptInformation> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ReceiptVO pixReceipt;
    private final boolean startsReceiptShared;

    public ReceiptInformation(ReceiptVO receiptVO, boolean z) {
        Intrinsics.checkNotNullParameter(receiptVO, "");
        this.pixReceipt = receiptVO;
        this.startsReceiptShared = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ReceiptInformation(ReceiptVO receiptVO, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 111;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 115;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            z = false;
        }
        this(receiptVO, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeParcelable(this.pixReceipt, flags);
        dest.writeInt(this.startsReceiptShared ? 1 : 0);
        int i4 = ColorUtils + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        ReceiptVO receiptVO = this.pixReceipt;
        boolean z = this.startsReceiptShared;
        StringBuilder sb = new StringBuilder("ReceiptInformation(pixReceipt=");
        sb.append(receiptVO);
        sb.append(", startsReceiptShared=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 39 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.pixReceipt.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.startsReceiptShared);
        int i4 = ColorUtils + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean getStartsReceiptShared() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.startsReceiptShared;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final ReceiptVO getPixReceipt() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ReceiptVO receiptVO = this.pixReceipt;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 23 / 0;
        }
        return receiptVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiptInformation)) {
            int i5 = i3 + 11;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        ReceiptInformation receiptInformation = (ReceiptInformation) other;
        if (Intrinsics.areEqual(this.pixReceipt, receiptInformation.pixReceipt)) {
            return this.startsReceiptShared == receiptInformation.startsReceiptShared;
        }
        int i7 = ColorUtilsCompanion + 37;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReceiptInformation> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptInformation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 41;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                ColorUtils(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ReceiptInformation[] receiptInformationArrColorUtils = ColorUtils(i);
            int i4 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return receiptInformationArrColorUtils;
        }

        private static ReceiptInformation[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 71;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            ReceiptInformation[] receiptInformationArr = new ReceiptInformation[i];
            int i6 = i4 + 121;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return receiptInformationArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptInformation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ReceiptInformation receiptInformationColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 == 0) {
                int i4 = 41 / 0;
            }
            return receiptInformationColorUtilsCompanion;
        }

        private static ReceiptInformation ColorUtilsCompanion(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ReceiptVO receiptVO = (ReceiptVO) parcel.readParcelable(ReceiptInformation.class.getClassLoader());
            if (parcel.readInt() != 0) {
                int i4 = IsEnabledMessageCompanion + 21;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                z = true;
            } else {
                z = false;
            }
            return new ReceiptInformation(receiptVO, z);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final ReceiptInformation copy(ReceiptVO pixReceipt, boolean startsReceiptShared) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixReceipt, "");
        ReceiptInformation receiptInformation = new ReceiptInformation(pixReceipt, startsReceiptShared);
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return receiptInformation;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.startsReceiptShared;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ReceiptVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ReceiptVO receiptVO = this.pixReceipt;
        int i4 = i3 + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return receiptVO;
    }

    public static /* synthetic */ ReceiptInformation copy$default(ReceiptInformation receiptInformation, ReceiptVO receiptVO, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 99;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i4 + 15;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                ReceiptVO receiptVO2 = receiptInformation.pixReceipt;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            receiptVO = receiptInformation.pixReceipt;
        }
        if ((i & 2) != 0) {
            z = receiptInformation.startsReceiptShared;
            int i6 = i4 + 7;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return receiptInformation.copy(receiptVO, z);
    }

    static {
        int i = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 4 / 0;
        }
    }
}
