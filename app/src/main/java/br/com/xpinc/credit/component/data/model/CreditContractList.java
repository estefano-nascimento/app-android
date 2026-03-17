package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/CreditContractList;", "Landroid/os/Parcelable;", "", "Lbr/com/xpinc/credit/component/data/model/CreditContract;", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "finished", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/credit/component/data/model/CreditContractList;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getOpen", "getFinished"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreditContractList implements Parcelable {
    public static final Parcelable.Creator<CreditContractList> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final List<CreditContract> finished;
    private final List<CreditContract> open;

    public CreditContractList(List<CreditContract> list, List<CreditContract> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.open = list;
        this.finished = list2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        List<CreditContract> list = this.open;
        dest.writeInt(list.size());
        Iterator<CreditContract> it = list.iterator();
        while (it.hasNext()) {
            int i2 = FlutterError + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            it.next().writeToParcel(dest, flags);
        }
        List<CreditContract> list2 = this.finished;
        dest.writeInt(list2.size());
        Iterator<CreditContract> it2 = list2.iterator();
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 3;
        }
        while (it2.hasNext()) {
            int i6 = IsEnabledMessage + 57;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                it2.next().writeToParcel(dest, flags);
                throw null;
            }
            it2.next().writeToParcel(dest, flags);
        }
        int i7 = IsEnabledMessage + 11;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<CreditContract> list = this.open;
        List<CreditContract> list2 = this.finished;
        StringBuilder sb = new StringBuilder("CreditContractList(open=");
        sb.append(list);
        sb.append(", finished=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.open.hashCode() * 31) + this.finished.hashCode();
        int i4 = FlutterError + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<CreditContract> getOpen() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<CreditContract> list = this.open;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final List<CreditContract> getFinished() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<CreditContract> list = this.finished;
        int i4 = i2 + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CreditContractList)) {
            int i4 = FlutterError + 65;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CreditContractList creditContractList = (CreditContractList) other;
        if (Intrinsics.areEqual(this.open, creditContractList.open)) {
            if (Intrinsics.areEqual(this.finished, creditContractList.finished)) {
                return true;
            }
            int i5 = IsEnabledMessage + 33;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
        }
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CreditContractList> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CreditContractList[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 113;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                ColorUtilsCompanion(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            CreditContractList[] creditContractListArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i4 = ColorUtils + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return creditContractListArrColorUtilsCompanion;
        }

        private static CreditContractList[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 71;
            IsEnabledMessageCompanion = i4 % 128;
            CreditContractList[] creditContractListArr = new CreditContractList[i];
            if (i4 % 2 == 0) {
                int i5 = 11 / 0;
            }
            int i6 = i3 + 47;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return creditContractListArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CreditContractList createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            CreditContractList creditContractListIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = ColorUtils + 37;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 91 / 0;
            }
            return creditContractListIsEnabledMessageCompanion;
        }

        private static CreditContractList IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = ColorUtils + 93;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    arrayList.add(CreditContract.CREATOR.createFromParcel(parcel));
                    i3 += 115;
                } else {
                    arrayList.add(CreditContract.CREATOR.createFromParcel(parcel));
                    i3++;
                }
            }
            ArrayList arrayList2 = arrayList;
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            int i6 = IsEnabledMessageCompanion + 107;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            for (int i8 = 0; i8 != i5; i8++) {
                arrayList3.add(CreditContract.CREATOR.createFromParcel(parcel));
            }
            return new CreditContractList(arrayList2, arrayList3);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CreditContractList copy(List<CreditContract> open, List<CreditContract> finished) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(open, "");
        Intrinsics.checkNotNullParameter(finished, "");
        CreditContractList creditContractList = new CreditContractList(open, finished);
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
        return creditContractList;
    }

    public final List<CreditContract> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<CreditContract> list = this.finished;
        if (i3 == 0) {
            int i4 = 79 / 0;
        }
        return list;
    }

    public final List<CreditContract> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.open;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreditContractList copy$default(CreditContractList creditContractList, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 123;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 69;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                List<CreditContract> list3 = creditContractList.open;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = creditContractList.open;
        }
        if ((i & 2) != 0) {
            list2 = creditContractList.finished;
            int i7 = i4 + 33;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return creditContractList.copy(list, list2);
    }

    static {
        int i = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 5 / 0;
        }
    }
}
