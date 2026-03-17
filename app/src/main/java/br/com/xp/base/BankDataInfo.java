package br.com.xp.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.Json;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xp/base/BankDataInfo;", "Landroid/os/Parcelable;", "", "Lbr/com/xp/base/BankData;", "bankList", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xp/base/BankDataInfo;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getBankList"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankDataInfo implements Parcelable {
    public static final Parcelable.Creator<BankDataInfo> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<BankData> bankList;

    public BankDataInfo(@Json(name = "bancos") List<BankData> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.bankList = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        List<BankData> list = this.bankList;
        dest.writeInt(list.size());
        Iterator<BankData> it = list.iterator();
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 4 % 5;
        }
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                it.next().writeToParcel(dest, flags);
                throw null;
            }
            it.next().writeToParcel(dest, flags);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        List<BankData> list = this.bankList;
        StringBuilder sb = new StringBuilder("BankDataInfo(bankList=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.bankList.hashCode();
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<BankData> getBankList() {
        List<BankData> list;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.bankList;
            int i4 = 8 / 0;
        } else {
            list = this.bankList;
        }
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BankDataInfo> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BankDataInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                newArray(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            BankDataInfo[] bankDataInfoArrNewArray = newArray(i);
            int i4 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return bankDataInfoArrNewArray;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BankDataInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 25;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            BankDataInfo[] bankDataInfoArr = new BankDataInfo[i];
            if (i3 % 2 == 0) {
                throw null;
            }
            int i5 = i4 + 51;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return bankDataInfoArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BankDataInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            BankDataInfo bankDataInfoCreateFromParcel = createFromParcel(parcel);
            int i4 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return bankDataInfoCreateFromParcel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BankDataInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            for (int i5 = 0; i5 != i2; i5++) {
                int i6 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                arrayList.add(BankData.CREATOR.createFromParcel(parcel));
            }
            return new BankDataInfo(arrayList);
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (other instanceof BankDataInfo) {
            return Intrinsics.areEqual(this.bankList, ((BankDataInfo) other).bankList);
        }
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return 0;
    }

    public final BankDataInfo copy(@Json(name = "bancos") List<BankData> bankList) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankList, "");
        BankDataInfo bankDataInfo = new BankDataInfo(bankList);
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankDataInfo;
    }

    public final List<BankData> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<BankData> list = this.bankList;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankDataInfo copy$default(BankDataInfo bankDataInfo, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = bankDataInfo.bankList;
            int i3 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        BankDataInfo bankDataInfoCopy = bankDataInfo.copy(list);
        int i5 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return bankDataInfoCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 115;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
