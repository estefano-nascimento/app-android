package br.com.xpinc.finance.transference.scheduled_list.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\nJ\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "Landroid/os/Parcelable;", "", "total", "", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalListable;", "transactions", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTotal", "Ljava/util/List;", "getTransactions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FutureWithdrawalVO implements Parcelable {
    public static final Parcelable.Creator<FutureWithdrawalVO> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String total;
    private final List<WithdrawalListable> transactions;

    /* JADX WARN: Multi-variable type inference failed */
    public FutureWithdrawalVO(String str, List<? extends WithdrawalListable> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.total = str;
        this.transactions = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.total);
        List<WithdrawalListable> list = this.transactions;
        dest.writeInt(list.size());
        Iterator<WithdrawalListable> it = list.iterator();
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 43;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            dest.writeParcelable(it.next(), flags);
            int i6 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.total;
        List<WithdrawalListable> list = this.transactions;
        StringBuilder sb = new StringBuilder("FutureWithdrawalVO(total=");
        sb.append(str);
        sb.append(", transactions=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.total.hashCode();
        return i3 == 0 ? (iHashCode - 4) - this.transactions.hashCode() : (iHashCode * 31) + this.transactions.hashCode();
    }

    public final List<WithdrawalListable> getTransactions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<WithdrawalListable> list = this.transactions;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTotal() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.total;
            int i4 = 30 / 0;
        } else {
            str = this.total;
        }
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 69 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 91;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(other instanceof FutureWithdrawalVO)) {
            return false;
        }
        FutureWithdrawalVO futureWithdrawalVO = (FutureWithdrawalVO) other;
        if (!Intrinsics.areEqual(this.total, futureWithdrawalVO.total)) {
            return false;
        }
        if (Intrinsics.areEqual(this.transactions, futureWithdrawalVO.transactions)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion;
        int i7 = i6 + 37;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        int i9 = i6 + 121;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FutureWithdrawalVO> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FutureWithdrawalVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                ColorUtilsCompanion(i);
                throw null;
            }
            FutureWithdrawalVO[] futureWithdrawalVOArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i4 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return futureWithdrawalVOArrColorUtilsCompanion;
        }

        private static FutureWithdrawalVO[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 121;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            FutureWithdrawalVO[] futureWithdrawalVOArr = new FutureWithdrawalVO[i];
            int i6 = i3 + 51;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 44 / 0;
            }
            return futureWithdrawalVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FutureWithdrawalVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FutureWithdrawalVO futureWithdrawalVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            if (i3 == 0) {
                int i4 = 7 / 0;
            }
            return futureWithdrawalVOIsEnabledMessageCompanion;
        }

        private static FutureWithdrawalVO IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = IsEnabledMessageCompanion + 73;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add(parcel.readParcelable(FutureWithdrawalVO.class.getClassLoader()));
                i3++;
                int i6 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return new FutureWithdrawalVO(string, arrayList);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final FutureWithdrawalVO copy(String total, List<? extends WithdrawalListable> transactions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(total, "");
        Intrinsics.checkNotNullParameter(transactions, "");
        FutureWithdrawalVO futureWithdrawalVO = new FutureWithdrawalVO(total, transactions);
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return futureWithdrawalVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<WithdrawalListable> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<WithdrawalListable> list = this.transactions;
        int i4 = i3 + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.total;
        int i4 = i2 + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FutureWithdrawalVO copy$default(FutureWithdrawalVO futureWithdrawalVO, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 121;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = futureWithdrawalVO.total;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 123;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            list = futureWithdrawalVO.transactions;
            if (i6 != 0) {
                int i7 = 64 / 0;
            }
        }
        FutureWithdrawalVO futureWithdrawalVOCopy = futureWithdrawalVO.copy(str, list);
        int i8 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 45 / 0;
        }
        return futureWithdrawalVOCopy;
    }

    static {
        int i = ColorUtilsCompanion + 115;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
